# TASK W541: move round 12's first start to 18:30 today, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w541` that Root created there from W539's commit `7e7ee917d`. Round 12's tools are bound to this path |
| Decision | Root decision R782 (QUEUE row W541), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W538](TASK-W538-ROUND11-WINDOW-TODAY.md) applies, for round 12 instead of round 11 |
| Sources | W539's record on your branch; [W538](records/W538.md) as the model; round 12 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w539/round-12/`, identified by `w539/delivery-inputs.json` (SHA-256 `3c28ba3eb736e2d41b5d72eaeda9c21a9de8f11ca7222cb0474d695bdcdb3cd7`), and W539's scripts in `round-12/w539/` |
| Outputs | Round 12's changed files in place under `round-12/`, with your notes and a new full inventory in `round-12/w541/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W541.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **18:05** local time on 2026-11-30 |

## Why

Round 11 stopped at 17:00 (F-W535-01) and is sealed, so the machine is free. Round 12's projection is 1,533
minutes, but its window from 21:30 to 21:30 holds only 1,440. Starting at 18:30 instead gives 1,620 minutes.

## What to do

1. **Verify first.** Check every file of `round-12/` against `w539/delivery-inputs.json` before changing anything.
2. **Change only the first start:** 2026-11-30 18:30. Keep the last start at 2026-12-01 21:30 (exclusive), the input
   deadline at 21:43 and the stop at 21:45. Change it in both `tools/night_window.py` and the inline guard in
   `tools/w491_capture.require_night`, keeping CRLF. Make sure every clock minute from 18:30 on 2026-11-30 to 21:29
   on 2026-12-01 is allowed and every minute outside is refused. W539 may have treated the span as exactly one day,
   so check how it did that. Update every dependent pin, date test, projection and the runbook. Change nothing else.
3. **Show** the projection of all 41 segments from 18:30 with the runner's dry check, without Java.
4. **Check** at normal priority (no native session runs now):
   - the dry validator: exit 2, with structural PASS;
   - W539's operator, W534, W536 and round-12 tests through its runners, updated only for the new dates;
   - the three dry checks;
   - the 246 harness tests.
5. **Inventory.** Write `w541/delivery-inputs.json` listing every file of `round-12/`, and every file that differs from
   W539's inventory with the reason.
6. **Record:**
   - the changed files;
   - the projection;
   - the commands you ran;
   - `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Make no change under `src/` or
  `scripts/`.
- Never write inside rounds 01 to 11, the other authoring folders, the planning folder or the judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
