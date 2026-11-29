# TASK W529: add W528's memory, cache and marker records to round 10, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w512`, on the new branch `codex/v1.8.0-w529` that Root created there from W527's commit `b869b8825`. The tracked harness is the one W516 ran |
| Decision | Root decision R767 (QUEUE row W529), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in TASK W527 applies, above all R690's per-step scoring, R713's cap and the ban on starting any client, server or other JVM |
| Sources | [W527](records/W527.md) and [W528](records/W528.md); round 10 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w527/round-10/` with W527's inventory `w527/delivery-inputs.json` (SHA-256 `08fce4645542da94a12a15bbf77646d04cb56808774b329794b10b99cab1fad1`); W528's `phase2/analysis-r09-frametime/` (`METHOD.md`, `round10-needs.json`, `proposals.json`), sealed by its `SHA256SUMS.txt` (SHA-256 `60b82bb1b70639a1853b763f82c6eb041cecf067cf5cf615f311abd5bb2ae945`); the tracked helpers in `scripts/campaign_observe/` (read and call only); C6's source under `src/` (read only) |
| Outputs | Outside Git: round 10 in place, with your notes in `round-10/w529/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W529.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **09:30** local time on 2026-11-30. Round 10's window opens at 11:00 |

## Why

W528 found that five frame-time steps (A12 steps 1 to 3, E06 step 18 and I09 step 2) cannot pass from captures alone:
no session records client memory or cache state, first-display stalls cannot be tied to an operation precisely,
the rocket seats are neither shown nor read back, and H06 step 4 needs its five effects running together. Round 10
reruns A12 and I09 from W527's inputs; without these records the reruns would leave the same steps pending. Root
accepted W528's needs N1 to N4, N7 and N8 (R765, R767). N5, N6, N9 and N10 are already in round 10 or not needed for
the steps; N11 is declined; N12 needs the owner's second GPU.

## What to do, in this order

1. **Verify first.** Check every file of `round-10/` against W527's inventory. The only expected differences are
   regenerated dry-check diagnostics; list any other. Check W528's package against its `SHA256SUMS.txt`. Save both
   results in `w529/`.
2. **Client memory (N1).** In every baseline and candidate session of round 10, record outside the timed frames,
   once before the warm-up and once after the capture ends: one F3 frame (heap used and allocated, renderer, vsync
   state) and the owned client process's memory, read by the round's tools from the process the harness started,
   bound by PID and creation time.
3. **Cache observer and release (N2, N3).** At the same moments, and around each F3+T reload and the one dimension
   change W528 names, record instance counts of the classes that hold C6's client caches (name them from C6's
   source, for example the rocket renderer's cached rockets and the OBJ model cache) from a class histogram of the
   owned client JVM, through `scripts/campaign_observe/jdk.py` or the JDK tool it wraps. Bind every call to the
   owned PID and creation time, bound its time and output, and never touch any other Java process. If a reading
   needs a product change, stop and say so: `src/` is frozen at C6.
4. **Time base and markers (N4).** Record an absolute time for PresentMon's time zero (from its documented
   output options, or the harness clock at the first data row), a named marker at each first-display teleport, and
   an input-time marker for each JEI action, so a frame can be tied to an operation better than the present 1.1
   seconds.
5. **Seats and a clear first frame (N7).** Add a seat-count readback for each displayed rocket and one or two frames
   from viewpoints that show the seats, and clear the chat overlay before the first-display screenshot.
6. **H06's effects scene (N8).** Author one segment in which the laser, black-hole generator, gravity controller,
   elevator and railgun run at the same time in view, each started through its ordinary screen, with native frames
   during the effects, a complete capture and two paired baselines at that viewpoint. If an effect cannot be started
   by ordinary operation, record that as a finding and leave the effect out; never change the product. Append the
   segment after I09's last segment.
7. **Keep every existing check.** Do not remove, reorder or shorten any segment W527 authored, and keep every
   assertion, timeout, cap, window and gate as W527 left them. New readings must not run inside a timed frame span;
   say for each how far it stays from the span's start and end.
8. **Order and estimate.** Show the new order with each segment's estimate against the window with the runner's dry
   check, without Java.
9. **Keep it runnable.** From this worktree, run and record: the dry validator; the operator tests; the three dry
   checks; the harness tests `python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q`; and a test
   for each new reading that fails on W527's inputs and passes on yours.
10. **Inventory.** Write `w529/delivery-inputs.json` with every file of `round-10/`, its size and SHA-256, and every
    file that differs from W527's inventory with the reason.
11. **Record:** what each need now records and where; every changed file; the order with its estimate; the commands;
    the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`. Write paths
    outside Git as code spans, not links.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Make no change under
  `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`.
- Never write inside rounds 01 to 09, W528's package, the other authoring folders or the judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
