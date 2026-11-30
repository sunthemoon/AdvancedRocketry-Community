# TASK W545: add W544's A02 row to round 13, without starting the game and at idle priority

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w505`, on the new branch `codex/v1.8.0-w545` that Root created there from W542's commit `0a60578c0`. Round 13's tools are bound to this path |
| Decision | Root decision R786 (QUEUE row W545), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W539](TASK-W539-PHASE2-ROUND12-PREPARATION.md) applies, for round 13 instead of round 12. Run at idle priority and open no window, because round 12's native sessions run now |
| Sources | W542's record on your branch and round 13 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w542/round-13/`, identified by `w542/delivery-inputs.json` (SHA-256 `734e57d824e05e65c750737a4f3732cf078aef4c7280a765af894b88626990b3`); W544's package `phase2/authoring-w544/`, identified by its `delivery-inputs.json` (SHA-256 `fa9a803ec0607a2a8402bb2d2d5edad2ee67be111f92030263ccba9ec53fdd39`), with its `INTEGRATION.md`; W544's record `docs/work/v1.8.0-root-queue/records/W544.md` on branch `codex/v1.8.0-w544` |
| Outputs | Round 13's changed and imported files in place under `round-13/`, with your notes and a new full inventory in `round-13/w545/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W545.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **22:30** local time on 2026-11-30 |

## Why

Round 13 runs the smoke, C04 and I04 in 224 minutes of a 1,440-minute window. W544 authored A02's core flow as one
continuous row (about 360 minutes). Root accepted it with steps 20 and 21 incomplete (R786): C6 creates a station
only from a deployment kit and allows one owned station, and the K16 fixture already gives the player two.

## What to do

1. **Verify first.** Check every file of `round-13/` against W542's inventory and every imported file against W544's.
2. **Import A02** exactly as W544's `INTEGRATION.md` names it, after I04 in the order, with fresh labels and its
   original labels as aliases:
   - Keep steps 20 and 21 NOT_RUN. Their partial requests may run as W544 placed them, but they are never scored as
     the creation or travel oracle.
   - A02's four 90-second flight spans must record through round 13's parted video (W542's `video_parts`) and its
     checker. Prove it with a test that runs one of A02's span definitions through the synthetic writer past the
     45 MiB bound.
3. **Show** the new order (smoke, C04, I04, A02) with each segment's estimate against round 13's window
   (2026-12-01 22:00 to 2026-12-02 22:00), using the runner's dry check and without Java.
4. **Check** at idle priority:
   - the dry validator: exit 2, with structural PASS;
   - the 364 operator tests;
   - W542's 16 new and 32 regression tests;
   - W544's 39 tests;
   - your own tests;
   - the three dry checks;
   - the 246 harness tests.
5. **Inventory.** Write `w545/delivery-inputs.json` listing every file of `round-13/`, and every file that differs from
   W542's inventory with the reason.
6. **Record:**
   - the imported and changed files;
   - the order with its estimate;
   - the commands you ran;
   - `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts, byte bounds or gap bounds (AGENTS.md section 5). Tracked
  tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside rounds 01 to 12, the other authoring folders other than round 13, or the planning, analysis or
  judgment packages. W540 runs round 12 now: never touch its files, processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
