# TASK W568: move round 16's first start to 22:00 today, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w568` that Root created there from W567's commit `e11c89abc`. Round 16's tools are bound to this path |
| Decision | Root decision R822 (QUEUE row W568), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W565](TASK-W565-ROUND13-WINDOW-EARLIER.md) applies, for round 16 instead of round 13 |
| Sources | W567's record on your branch; W565's record (`records/W565.md` at commit `b1eed0980` on branch `codex/v1.8.0-w565`, which you can read with `git show`) as the model; round 16 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w561/round-16/`, identified by `w567/delivery-inputs.json` (SHA-256 `66a0995f5eb3df8ed9543014c66ac1dfc00bee709a63c2fddc36277b4073b263`) |
| Outputs | Round 16's changed files in place under `round-16/`, with your notes and a new full inventory in `round-16/w568/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W568.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **08:45** local time on 2026-12-01 |

## Why

Round 13 now starts at 07:00 today and is projected to end at about 22:44, so round 16 can follow tonight instead of at
14:30 tomorrow. Its run waits for round 13's seal before any Java. Its projection is 714 minutes.

## What to do

1. **Verify first.** Check every file of `round-16/` against `w567/delivery-inputs.json` before changing anything.
2. **Change only the first start:** 2026-12-01 22:00.
   - Keep the last start at 2026-12-03 14:30 (exclusive), the input deadline at 14:43 and the stop at 14:45.
   - Do it as W565 did for round 13: `tools/night_window.py`, every inline guard and every daily cutoff (W565 found one
     in `tools/chain.py`), keeping each file's line endings.
   - Make sure every clock minute from 22:00 on 2026-12-01 to 14:29 on 2026-12-03 is allowed and every minute
     outside is refused.
   - Update every dependent pin, date test, projection and the runbook. Change nothing else, and keep W567's observer
     byte for byte.
3. **Round 13's capture file.** W567 found that the raw W558 source test reads round 13's live
   `tools/w491_capture.py`, which W565 changed with a recorded reason. Use W567's `w567/run_rollover.py` for that check,
   as W567 did, and say so in the runbook. Never write inside round 13.
4. **Show** the projection of every segment from 22:00 with the runner's dry check, without Java.
5. **Check** at idle priority, because round 13 runs on this machine during your task:
   - the dry validator: exit 2, with structural PASS;
   - the checks W567 lists, updated only for the new dates;
   - W567's 18 observer tests;
   - W556's command checker: zero rejections;
   - the harness tests.
6. **Inventory.** Write `w568/delivery-inputs.json` listing every file of `round-16/`, and every file that differs from
   W567's inventory with the reason.
7. **Record:**
   - the changed files;
   - the projection;
   - the commands you ran;
   - `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside any other round folder, the other authoring folders, the planning, analysis or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start, and never touch round 13's session.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
