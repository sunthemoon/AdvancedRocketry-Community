"""Posted click ordering through fake Win32 calls; no native DLL or game needed."""
import unittest
from unittest.mock import Mock, patch

from scripts.campaign_client.input import Input
from scripts.campaign_client.windows import Windows


MOVE, LEFT_DOWN, LEFT_UP, RIGHT_DOWN, RIGHT_UP = 0x200, 0x201, 0x202, 0x204, 0x205
TARGET = (423, 495)
CENTRE = (640, 360)


class ClickRig:
    """Consume messages like normal-mode GLFW: buttons use the last move, not lParam."""

    def __init__(self, mode="launch", fail_guard=None, fail_post=None, fail_hold=False):
        self.now = 100.0
        self.events, self.buttons, self.waits = [], [], []
        self.position, self.guards = CENTRE, 0
        self.fail_guard, self.fail_post, self.fail_hold = fail_guard, fail_post, fail_hold
        self.backend = Windows.__new__(Windows)
        self.backend.u = Mock()
        self.backend.require = self.require
        self.backend.u.GetClientRect.side_effect = self.rect
        self.backend.u.PostMessageW.side_effect = self.post
        self.backend.focus = Mock(side_effect=self.focus)
        self.driver = Input(self.backend, 456, self.verify, 0.05, self.sleep, mode)

    @staticmethod
    def require(result):
        if not result:
            raise OSError("PostMessage failed")
        return result

    def rect(self, handle, pointer):
        self.events.append(("point", handle))
        pointer._obj.right, pointer._obj.bottom = 1280, 720
        return 1

    def focus(self, handle):
        self.events.append(("focus", handle))
        self.position = CENTRE

    def verify(self):
        self.guards += 1
        self.events.append(("verify", self.guards))
        # Model a real/synthesized move while the guard is running, including attach mode.
        self.position = CENTRE
        if self.guards == self.fail_guard:
            raise ValueError("Target verification failed")

    def sleep(self, seconds):
        self.events.append(("sleep", seconds))
        self.waits.append(seconds)
        self.now += seconds
        self.position = CENTRE
        if seconds == 0.08 and self.fail_hold:
            raise TimeoutError("Session deadline")

    def post(self, handle, message, word, point):
        self.events.append(("post", handle, message, word, point))
        if message == self.fail_post:
            return 0
        if message == MOVE:
            self.position = (point & 0xFFFF, (point >> 16) & 0xFFFF)
        else:
            self.buttons.append((message, self.position, self.now))
        return 1

    def click(self, **extra):
        with patch("scripts.campaign_client.input.time.monotonic", side_effect=lambda: self.now):
            return self.driver.perform(dict(op="click", x=TARGET[0], y=TARGET[1], **extra))


class ClickPositionTests(unittest.TestCase):
    def assert_positioned_buttons(self, rig, right=False):
        down, up = (RIGHT_DOWN, RIGHT_UP) if right else (LEFT_DOWN, LEFT_UP)
        self.assertEqual([(down, TARGET), (up, TARGET)], [(m, p) for m, p, _ in rig.buttons])
        packed = TARGET[1] << 16 | TARGET[0]
        for message, word in ((down, 0), (up, 2 if right else 1)):
            index = next(i for i, e in enumerate(rig.events) if e[:3] == ("post", 456, message))
            self.assertEqual(("post", 456, MOVE, word, packed), rig.events[index - 1])

    def test_both_buttons_refresh_position_after_every_guard_in_both_modes(self):
        for mode in ("launch", "attach"):
            for right in (False, True):
                with self.subTest(mode=mode, right=right):
                    rig = ClickRig(mode)
                    self.assertEqual({"op": "click", "client_size": (1280, 720)}, rig.click(right=right))
                    self.assert_positioned_buttons(rig, right)
                    self.assertEqual(3, rig.guards)
                    self.assertEqual(3 if mode == "launch" else 0, rig.backend.focus.call_count)
                    self.assertEqual(5, rig.backend.u.PostMessageW.call_count)
                    # No real cursor positioning, capture, system input or other native call was added.
                    self.assertEqual({"GetClientRect", "PostMessageW"},
                                     {c[0] for c in rig.backend.u.mock_calls})

    def test_exact_order_preserves_all_three_guards_hold_and_settle(self):
        rig = ClickRig()
        rig.click()
        packed = TARGET[1] << 16 | TARGET[0]
        expected = [("focus", 456), ("verify", 1), ("point", 456),
                    ("post", 456, MOVE, 0, packed), ("sleep", 0.05),
                    ("focus", 456), ("verify", 2), ("post", 456, MOVE, 0, packed),
                    ("post", 456, LEFT_DOWN, 1, packed), ("sleep", 0.08),
                    ("focus", 456), ("verify", 3), ("post", 456, MOVE, 1, packed),
                    ("post", 456, LEFT_UP, 0, packed), ("sleep", 0.2), ("point", 456)]
        self.assertEqual(expected, rig.events)
        self.assertAlmostEqual(0.08, rig.buttons[1][2] - rig.buttons[0][2])

    def test_release_keeps_minimum_pacing_when_hold_is_short(self):
        rig = ClickRig()
        rig.click(hold=0.01, settle=0.7)
        self.assert_positioned_buttons(rig)
        self.assertAlmostEqual(0.05, rig.buttons[1][2] - rig.buttons[0][2])
        self.assertAlmostEqual(0.04, rig.waits[-2])
        self.assertEqual(0.7, rig.waits[-1])

    def test_negative_control_old_order_clicks_centre_despite_correct_button_lparam(self):
        rig = ClickRig()
        driver = rig.driver
        with patch("scripts.campaign_client.input.time.monotonic", side_effect=lambda: rig.now):
            # The pre-fix click sequence, including its three original guards.
            driver.guard()
            point = rig.backend.point(456, *TARGET)
            rig.backend.post(456, MOVE, 0, point)
            driver.guard()
            rig.backend.post(456, LEFT_DOWN, 1, point)
            try:
                driver.sleep(0.08)
            finally:
                driver.guard()
                rig.backend.post(456, LEFT_UP, 0, point)
        self.assertEqual([(LEFT_DOWN, CENTRE), (LEFT_UP, CENTRE)],
                         [(m, p) for m, p, _ in rig.buttons])
        with self.assertRaises(AssertionError):
            self.assert_positioned_buttons(rig)

    def test_guard_failure_never_posts_its_move_or_button(self):
        for guard, messages in ((1, []), (2, [MOVE]), (3, [MOVE, MOVE, LEFT_DOWN])):
            for mode in ("launch", "attach"):
                with self.subTest(guard=guard, mode=mode):
                    rig = ClickRig(mode, fail_guard=guard)
                    with self.assertRaisesRegex(ValueError, "verification"):
                        rig.click()
                    self.assertEqual(messages, [c.args[1] for c in rig.backend.u.PostMessageW.call_args_list])

    def test_refused_focus_sends_no_move_or_button(self):
        rig = ClickRig()
        rig.backend.focus.side_effect = ValueError("Focus refused")
        with self.assertRaisesRegex(ValueError, "Focus refused"):
            rig.click()
        rig.backend.u.PostMessageW.assert_not_called()
        self.assertEqual(0, rig.guards)

    def test_failed_refresh_never_posts_the_following_button(self):
        for failure, expected in ((2, [MOVE, MOVE]), (4, [MOVE, MOVE, LEFT_DOWN, MOVE])):
            with self.subTest(failure=failure):
                rig = ClickRig()
                original = rig.backend.u.PostMessageW.side_effect
                calls = []

                def post(*args):
                    calls.append(args)
                    return 0 if len(calls) == failure else original(*args)

                rig.backend.u.PostMessageW.side_effect = post
                with self.assertRaisesRegex(OSError, "PostMessage failed"):
                    rig.click()
                self.assertEqual(expected, [c[1] for c in calls])

    def test_hold_deadline_still_refreshes_and_releases_then_propagates(self):
        rig = ClickRig(fail_hold=True)
        with self.assertRaisesRegex(TimeoutError, "Session deadline"):
            rig.click()
        self.assert_positioned_buttons(rig)
        self.assertEqual(3, rig.guards)
        self.assertNotIn(0.2, rig.waits)

    def test_outside_point_is_refused_before_any_post(self):
        rig = ClickRig()
        with self.assertRaisesRegex(ValueError, "outside"):
            rig.driver.perform(dict(op="click", x=1280, y=0))
        rig.backend.u.PostMessageW.assert_not_called()

    def test_move_and_scroll_keep_their_original_single_post(self):
        for op, message, word in (("move", MOVE, 0), ("scroll", 0x20A, 120 << 16)):
            with self.subTest(op=op):
                rig = ClickRig()
                rig.backend.u.ClientToScreen.return_value = 1
                rig.driver.perform(dict(op=op, x=TARGET[0], y=TARGET[1], notches=1))
                rig.backend.u.PostMessageW.assert_called_once_with(
                    456, message, word, TARGET[1] << 16 | TARGET[0])
                self.assertEqual(1, rig.guards)


if __name__ == "__main__":
    unittest.main()
