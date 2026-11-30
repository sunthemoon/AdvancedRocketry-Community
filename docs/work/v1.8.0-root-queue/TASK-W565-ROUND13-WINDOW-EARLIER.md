# TASK W565: move round 13's first start to 07:00 today, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w505`, on the new branch `codex/v1.8.0-w565` that Root created there from W558's commit `7c4296852`. Round 13's tools are bound to this path |
| Decision | Root decision R816 (QUEUE row W565), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W541](TASK-W541-ROUND12-WINDOW-EARLIER.md) and [TASK W538](TASK-W538-ROUND11-WINDOW-TODAY.md) applies, for round 13 instead of rounds 11 and 12 |
| Sources | [W558](records/W558.md) on your branch; [W541](records/W541.md) as the model; round 13 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w542/round-13/`, identified by `w558/delivery-inputs.json` (SHA-256 `8541ffe10d5ee2f245a59639671320152e5b3706e26a8fba1672b9d5cd24a2c9`) |
| Outputs | Round 13's changed files in place under `round-13/`, with your notes and a new full inventory in `round-13/w565/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W565.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **07:15** local time on 2026-12-01 |

## Why

Round 15 stopped at 05:05 and is sealed, so the machine is free. Round 13's window opens only at 22:00 tonight,
which would leave the machine idle for 17 hours. Its projection is 944 minutes.

## What to do

1. **Verify first.** Check every file of `round-13/` against `w558/delivery-inputs.json` before changing anything.
2. **Change only the first start:** 2026-12-01 07:00.
   - Keep the last start at 2026-12-02 22:00 (exclusive), the input deadline at 22:13 and the stop at 22:15.
   - Change it in both `tools/night_window.py` and every inline guard, above all `tools/w491_capture.require_night`,
     keeping each file's line endings.
   - The window now spans more than one day. Find every place that assumes a span of exactly one day or a single
     night, and make sure every clock minute from 07:00 on 2026-12-01 to 21:59 on 2026-12-02 is allowed and every
     minute outside is refused.
   - Update every dependent pin, date test, projection and the runbook. Change nothing else.
3. **Show** the projection of every segment from 07:00 with the runner's dry check, without Java.
4. **Check** at normal priority (no native session runs now):
   - the dry validator: exit 2, with structural PASS;
   - round 13's operator and round tests through its runners, updated only for the new dates;
   - the dry checks named in W558's record;
   - W556's command checker: zero rejections;
   - the harness tests.
5. **Inventory.** Write `w565/delivery-inputs.json` listing every file of `round-13/`, and every file that differs from
   W558's inventory with the reason.
6. **Record:**
   - the changed files;
   - the projection;
   - the commands you ran;
   - `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Make no change under `src/` or
  `scripts/`.
- Never write inside any other round folder, the other authoring folders, the planning folder or the judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
