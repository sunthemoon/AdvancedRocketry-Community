"""Foreground retries and input ordering with fake DLLs and time; no desktop access."""
import ctypes as C
import unittest
from unittest.mock import Mock, patch

from scripts.campaign_client.input import Input
from scripts.campaign_client.windows import Windows


class FakeClock:
    def __init__(self):
        self.now = 100.0
        self.waits = []
        self.on_sleep = lambda: None

    def __call__(self):
        return self.now

    def sleep(self, seconds):
        self.waits.append(seconds)
        self.now += seconds
        self.on_sleep()


def fake_windows(front=999, grants=(False,)):
    """Repeat the last grant result so a persistent refusal needs no real wait."""
    kernel, user, clock = Mock(), Mock(), FakeClock()
    state = {"front": front, "grants": list(grants)}

    def set_foreground(handle):
        grant = state["grants"].pop(0) if len(state["grants"]) > 1 else state["grants"][0]
        if grant:
            state["front"] = handle
        return int(grant)

    def owner(handle, pointer):
        if pointer is not None:
            pointer._obj.value = 987
        return 77

    def title(handle, buffer, length):
        buffer.value = ("Holder window " + "x" * 100)[:length - 1]
        return len(buffer.value)

    def class_name(handle, buffer, length):
        buffer.value = "HolderWindowClass"
        return len(buffer.value)

    def executable(handle, flags, buffer, size):
        buffer.value = r"C:\Tools\holder.exe"
        size._obj.value = len(buffer.value)
        return 1

    user.GetForegroundWindow.side_effect = lambda: state["front"]
    user.SetForegroundWindow.side_effect = set_foreground
    user.GetWindowThreadProcessId.side_effect = owner
    user.GetClassNameW.side_effect = class_name
    user.GetWindowTextW.side_effect = title
    user.AttachThreadInput.return_value = 1
    kernel.GetCurrentThreadId.return_value = 11
    kernel.OpenProcess.return_value = 1234
    kernel.QueryFullProcessImageNameW.side_effect = executable
    with patch.object(C, "WinDLL", side_effect=[kernel, user], create=True), \
            patch.object(C, "WINFUNCTYPE", C.CFUNCTYPE, create=True):
        adapter = Windows(clock=clock, sleep=clock.sleep)
    adapter.fake_state = state
    # Ignore constructor bindings/DPI setup when checking the focus-only calls.
    kernel.reset_mock()
    user.reset_mock()
    return adapter


class FocusWaitTests(unittest.TestCase):
    def assert_holder(self, record, attempt):
        self.assertEqual({"monotonic", "attempt", "handle", "pid", "executable", "class_name", "title"},
                         set(record))
        self.assertEqual(attempt, record["attempt"])
        self.assertEqual(999, record["handle"])
        self.assertEqual(987, record["pid"])
        self.assertEqual("holder.exe", record["executable"])
        self.assertEqual("HolderWindowClass", record["class_name"])
        self.assertEqual("Holder window " + "x" * 66, record["title"])

    def test_three_refused_attempts_leave_three_holder_records_then_retry_succeeds(self):
        adapter = fake_windows(grants=(False, False, False, True))
        adapter.focus(456)
        self.assertEqual([0.5], adapter._clock.waits)
        self.assertEqual(100.5, adapter._clock())
        self.assertEqual(4, adapter.u.SetForegroundWindow.call_count)
        self.assertEqual(3, len(adapter.focus_refusals))
        for record, attempt in zip(adapter.focus_refusals, ("direct", "shared-input", "alt")):
            self.assert_holder(record, attempt)
            self.assertEqual(100.0, record["monotonic"])
        self.assertEqual([(11, 77, True), (11, 77, False)],
                         [call.args for call in adapter.u.AttachThreadInput.call_args_list])
        self.assertEqual([(0x12, 0, 0, 0), (0x12, 0, 2, 0)],
                         [call.args for call in adapter.u.keybd_event.call_args_list])
        self.assertEqual([(0x1000, False, 987)] * 3,
                         [call.args for call in adapter.k.OpenProcess.call_args_list])
        self.assertEqual([(1234,)] * 3, [call.args for call in adapter.k.CloseHandle.call_args_list])
        self.assertEqual({"OpenProcess", "QueryFullProcessImageNameW", "CloseHandle", "GetCurrentThreadId"},
                         {call[0] for call in adapter.k.mock_calls})
        self.assertEqual({"GetForegroundWindow", "SetForegroundWindow", "GetWindowThreadProcessId",
                          "GetClassNameW", "GetWindowTextW", "AttachThreadInput", "keybd_event"},
                         {call[0] for call in adapter.u.mock_calls})

    def test_permanent_refusal_exhausts_only_focus_bound_and_names_last_holder(self):
        adapter = fake_windows()
        with self.assertRaises(ValueError) as raised:
            adapter.focus(456)
        self.assertEqual(130.0, adapter._clock())
        self.assertEqual([0.5] * 60, adapter._clock.waits)
        self.assertEqual(180, adapter.u.SetForegroundWindow.call_count)
        self.assertEqual(180, len(adapter.focus_refusals))
        self.assertEqual(["direct", "shared-input", "alt"] * 60,
                         [record["attempt"] for record in adapter.focus_refusals])
        self.assertEqual([100.0 + index * 0.5 for index in range(60) for _ in range(3)],
                         [record["monotonic"] for record in adapter.focus_refusals])
        self.assert_holder(adapter.focus_refusals[-1], "alt")
        self.assertEqual("Windows refused to bring the client window to the front; "
                         f"last foreground holder: {adapter.focus_refusals[-1]!r}", str(raised.exception))
        self.assertEqual((0x12, 0, 2, 0), adapter.u.keybd_event.call_args_list[-1].args)
        self.assertEqual((11, 77, False), adapter.u.AttachThreadInput.call_args_list[-1].args)

    def test_already_foreground_uses_no_other_mechanism_or_metadata_read(self):
        adapter = fake_windows(front=456, grants=())
        adapter.focus(456)
        self.assertEqual(["GetForegroundWindow"], [call[0] for call in adapter.u.mock_calls])
        self.assertEqual([], adapter.k.mock_calls)
        self.assertEqual([], adapter.focus_refusals)
        self.assertEqual([], adapter._clock.waits)

    def test_focus_restored_during_wait_returns_without_another_attempt(self):
        adapter = fake_windows()
        adapter._clock.on_sleep = lambda: adapter.fake_state.update(front=456)
        adapter.focus(456)
        self.assertEqual(3, adapter.u.SetForegroundWindow.call_count)
        self.assertEqual(3, len(adapter.focus_refusals))
        self.assertEqual([0.5], adapter._clock.waits)

    def test_repeated_sequences_keep_direct_queue_alt_order(self):
        adapter = fake_windows(grants=(False,) * 8 + (True,))
        adapter.focus(456)
        self.assertEqual(9, adapter.u.SetForegroundWindow.call_count)
        self.assertEqual([0.5, 0.5], adapter._clock.waits)
        self.assertEqual(["direct", "shared-input", "alt"] * 2 + ["direct", "shared-input"],
                         [record["attempt"] for record in adapter.focus_refusals])
        self.assertEqual([(11, 77, True), (11, 77, False)] * 3,
                         [call.args for call in adapter.u.AttachThreadInput.call_args_list])
        self.assertEqual([(0x12, 0, 0, 0), (0x12, 0, 2, 0)] * 3,
                         [call.args for call in adapter.u.keybd_event.call_args_list])

    def test_history_stays_bounded_across_focus_calls(self):
        adapter = fake_windows()
        for _ in range(2):
            with self.assertRaises(ValueError):
                adapter.focus(456)
        self.assertEqual(180, len(adapter.focus_refusals))
        self.assertEqual(130.0, adapter.focus_refusals[0]["monotonic"])
        self.assertEqual(159.5, adapter.focus_refusals[-1]["monotonic"])

    def test_unreadable_executable_does_not_abort_retries_or_leak_handles(self):
        for denied in ("open", "query"):
            with self.subTest(denied=denied):
                adapter = fake_windows(grants=(False, True))
                if denied == "open":
                    adapter.k.OpenProcess.return_value = None
                else:
                    adapter.k.QueryFullProcessImageNameW.side_effect = None
                    adapter.k.QueryFullProcessImageNameW.return_value = 0
                adapter.focus(456)
                record = adapter.focus_refusals[0]
                self.assertEqual((999, 987, None), (record["handle"], record["pid"], record["executable"]))
                self.assertEqual("HolderWindowClass", record["class_name"])
                self.assertEqual(0 if denied == "open" else 1, adapter.k.CloseHandle.call_count)

    def test_missing_foreground_is_recorded_without_querying_pid_zero(self):
        adapter = fake_windows(front=None, grants=(False, True))
        adapter.focus(456)
        self.assertEqual({"monotonic": 100.0, "attempt": "direct", "handle": 0, "pid": 0,
                          "executable": None, "class_name": "", "title": ""}, adapter.focus_refusals[0])
        adapter.u.GetWindowThreadProcessId.assert_not_called()
        adapter.u.GetWindowTextW.assert_not_called()
        adapter.k.OpenProcess.assert_not_called()
        adapter.u.AttachThreadInput.assert_not_called()

    def test_native_time_is_included_and_last_wait_cannot_overshoot_bound(self):
        adapter = fake_windows()
        original = adapter.u.SetForegroundWindow.side_effect

        def delayed(handle):
            adapter._clock.now += 0.1
            return original(handle)

        adapter.u.SetForegroundWindow.side_effect = delayed
        with self.assertRaisesRegex(ValueError, "holder.exe"):
            adapter.focus(456)
        self.assertAlmostEqual(130.0, adapter._clock())
        self.assertTrue(all(0 < wait <= 0.5 for wait in adapter._clock.waits))
        self.assertLess(adapter._clock.waits[-1], 0.5)

    def test_no_later_attempt_starts_when_native_call_reaches_deadline(self):
        adapter = fake_windows()

        def delayed(handle):
            adapter._clock.now += 30.0
            return 0

        adapter.u.SetForegroundWindow.side_effect = delayed
        with self.assertRaisesRegex(ValueError, "holder.exe"):
            adapter.focus(456)
        self.assertEqual(130.0, adapter._clock())
        adapter.u.SetForegroundWindow.assert_called_once_with(456)
        adapter.u.AttachThreadInput.assert_not_called()
        adapter.u.keybd_event.assert_not_called()
        self.assertEqual([], adapter._clock.waits)

    def test_deadline_before_first_attempt_still_reports_current_holder(self):
        adapter = fake_windows()
        adapter._clock = Mock(side_effect=(100.0, 130.0, 130.0))
        with self.assertRaisesRegex(ValueError, "holder.exe"):
            adapter.focus(456)
        adapter.u.SetForegroundWindow.assert_not_called()

    def test_actual_foreground_not_native_return_value_decides_success(self):
        adapter = fake_windows(grants=(True,))

        def refused_but_front(handle):
            adapter.fake_state["front"] = handle
            return 0

        adapter.u.SetForegroundWindow.side_effect = refused_but_front
        adapter.focus(456)
        self.assertEqual([], adapter.focus_refusals)
        adapter.u.AttachThreadInput.assert_not_called()

    def test_success_return_without_foreground_still_retries(self):
        adapter = fake_windows()
        adapter.u.SetForegroundWindow.side_effect = lambda handle: 1
        with self.assertRaisesRegex(ValueError, "holder.exe"):
            adapter.focus(456)
        self.assertEqual(130.0, adapter._clock())

    def test_unattached_queue_is_not_detached(self):
        adapter = fake_windows(grants=(False, True))
        adapter.u.AttachThreadInput.return_value = 0
        adapter.focus(456)
        adapter.u.AttachThreadInput.assert_called_once_with(11, 77, True)

    def test_holder_can_change_while_waiting_and_final_error_names_the_last_one(self):
        adapter = fake_windows()
        adapter._clock.on_sleep = lambda: adapter.fake_state.update(front=888)
        with self.assertRaises(ValueError) as raised:
            adapter.focus(456)
        self.assertEqual([999] * 3, [record["handle"] for record in adapter.focus_refusals[:3]])
        self.assertEqual([888] * 177, [record["handle"] for record in adapter.focus_refusals[3:]])
        self.assertIn("'handle': 888", str(raised.exception))

    def test_focus_restored_during_metadata_read_needs_no_other_mechanism(self):
        adapter = fake_windows()
        original = adapter.k.QueryFullProcessImageNameW.side_effect

        def query(*args):
            adapter.fake_state["front"] = 456
            return original(*args)

        adapter.k.QueryFullProcessImageNameW.side_effect = query
        adapter.focus(456)
        adapter.u.SetForegroundWindow.assert_called_once_with(456)
        adapter.u.AttachThreadInput.assert_not_called()
        adapter.u.keybd_event.assert_not_called()
        self.assertEqual(1, len(adapter.focus_refusals))

    def test_native_exception_still_detaches_queue_or_releases_alt(self):
        for grants, mechanism in (((0, OSError("native failure")), "queue"),
                                  ((0, 0, OSError("native failure")), "alt")):
            with self.subTest(mechanism=mechanism):
                adapter = fake_windows()
                adapter.u.SetForegroundWindow.side_effect = grants
                with self.assertRaisesRegex(OSError, "native failure"):
                    adapter.focus(456)
                self.assertEqual((11, 77, False), adapter.u.AttachThreadInput.call_args_list[-1].args)
                if mechanism == "alt":
                    self.assertEqual((0x12, 0, 2, 0), adapter.u.keybd_event.call_args_list[-1].args)
                else:
                    adapter.u.keybd_event.assert_not_called()


class FocusInputTests(unittest.TestCase):
    def test_each_utf16_unit_keeps_focus_verify_post_order_in_launch_and_attach(self):
        for mode in ("launch", "attach"):
            with self.subTest(mode=mode):
                backend, verify, calls = Mock(), Mock(), Mock()
                calls.attach_mock(backend, "backend")
                calls.attach_mock(verify, "verify")
                driver = Input(backend, 456, verify, 0, lambda _: None, mode)
                driver.perform({"op": "text", "text": "a\u4e2d\U0001f680"})
                expected = []
                for unit in (97, 0x4E2D, 0xD83D, 0xDE80):
                    if mode == "launch":
                        expected.append(("backend.focus", (456,)))
                    expected.extend((("verify", ()), ("backend.post", (456, 0x102, unit, 1))))
                expected.append(("backend.size", (456,)))
                self.assertEqual(expected, [(call[0], call.args) for call in calls.mock_calls])
                self.assertEqual(4, verify.call_count)
                self.assertEqual(4 if mode == "launch" else 0, backend.focus.call_count)

    def test_input_resumes_only_after_focus_retry_and_rechecks_each_character(self):
        adapter = fake_windows(grants=(False, False, False, True) * 2)
        events = []

        def post(*args):
            events.append(("post", adapter._clock(), args))
            adapter.fake_state["front"] = 999
            return 1

        adapter.u.PostMessageW.side_effect = post
        adapter.size = lambda handle: (1280, 720)
        driver = Input(adapter, 456, lambda: events.append(("verify", adapter._clock())),
                       0, lambda _: None, "launch")
        driver.perform({"op": "text", "text": "ab"})
        self.assertEqual([("verify", 100.5), ("post", 100.5, (456, 0x102, 97, 1)),
                          ("verify", 101.0), ("post", 101.0, (456, 0x102, 98, 1))], events)
        self.assertEqual(6, len(adapter.focus_refusals))


if __name__ == "__main__":
    unittest.main()
