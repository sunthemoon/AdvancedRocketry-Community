# TASK W538: move round 11's window to start today, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w503`, on the new branch `codex/v1.8.0-w538` that Root created there from W533's commit `0a1101807`. Round 11's tools are bound to this path |
| Decision | Root decision R777 (QUEUE row W538), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W533](TASK-W533-PHASE2-ROUND11-FIRST-BLOCK.md) applies, except that this task changes only the window |
| Sources | [W533](records/W533.md); round 11 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w533/round-11/`, identified by `w533/delivery-inputs.json` (SHA-256 `9f5f876aa8872360791e76bbb25ccfb010f86efe68c00dfde603b7a3d2a1c01b`), and W533's own scripts in `round-11/w533/` (for example `update_pins.py`) |
| Outputs | Round 11's changed files in place under `round-11/`, with your notes and a new full inventory in `round-11/w538/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W538.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **16:00** local time on 2026-11-30 |

## Why

Round 10 stopped at 13:55, so the machine is free now. Round 11 was set to start at 09:00 on 2026-12-01. Its first
block takes about 248 minutes, so it can run this evening instead.

## What to do

1. **Verify first.** Check every file of `round-11/` against `w533/delivery-inputs.json` before changing anything.
   Only W533's own regenerated diagnostics may differ.
2. **Change the window:** first start 2026-11-30 16:30, last start 2026-12-01 07:30, input deadline 07:43, stop
   07:45. Change it in both `tools/night_window.py` and the inline guard and comment in
   `tools/w491_capture.require_night`, keeping the files' CRLF line ends. Make sure the daily last-start rule in
   `require_night` allows starts from 16:30 to 07:30 and refuses outside them. Update every pinned hash, date
   assertion and test that depends on these files, including W533's 12 round-11 tests, the runner's projection and
   the operator runbook's dates. Change nothing else: no row, order, session, label, request, gate, oracle or
   timeout.
3. **Show** the projected start and end of each of the four segments from 16:30, with the runner's dry check and
   without Java.
4. **Check** at normal priority (no native session runs now):
   - the dry validator: exit 2, with structural PASS;
   - the 364 operator tests through `w533/run_historical.py`;
   - W533's 12 round-11 tests, updated only for the new dates;
   - the three dry checks, each exiting 0;
   - the harness tests `python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q`.
5. **Inventory.** Write `w538/delivery-inputs.json` listing every file of `round-11/` with its size and SHA-256. List
   every file that differs from W533's inventory, with the reason.
6. **Record:**
   - the changed files;
   - the projection;
   - the commands you ran;
   - the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Make no change under `src/` or
  `scripts/`.
- Never write inside rounds 01 to 10, the other authoring folders, the planning folder or the judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
