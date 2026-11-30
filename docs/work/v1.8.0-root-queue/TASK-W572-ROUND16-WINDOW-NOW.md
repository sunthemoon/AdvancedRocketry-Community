# TASK W572: move round 16's first start to 08:45 today, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w572` that Root created there from W568's commit `8339b74a8`. Round 16's tools are bound to this path |
| Decision | Root decision R828 (QUEUE row W572), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W568](TASK-W568-ROUND16-WINDOW-EARLIER.md) applies, with the times below |
| Sources | [W568](records/W568.md) as the exact model; round 16 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w561/round-16/`, identified by `w568/delivery-inputs.json` (SHA-256 `d6443c8e746697fa463f2b707322b7afdc870f181b5c05d902001df7f5c5420f`) |
| Outputs | Round 16's changed files in place under `round-16/`, with your notes and a new full inventory in `round-16/w572/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W572.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **08:40** local time on 2026-12-01 |

## Why

Round 13 stopped three rows within minutes and was sealed at about 07:56, so the machine is free now instead of at
22:00. Round 16 carries W567's screen-failure observer, which is the fastest way to learn why clicks after a teleport
sometimes open no screen.

## What to do

1. **Verify first.** Check every file of `round-16/` against `w568/delivery-inputs.json` before changing anything.
2. **Change only the first start:** 2026-12-01 08:45.
   - Keep the last start at 2026-12-03 14:30 (exclusive), the input deadline at 14:43 and the stop at 14:45.
   - Change exactly what W568 changed for its first start, in the same files and tests, and nothing else.
   - Keep W567's observer byte for byte.
   - Make sure every clock minute from 08:45 on 2026-12-01 to 14:29 on 2026-12-03 is allowed and every minute outside
     is refused.
3. **Show** the projection from 08:45 with the runner's dry check, without Java.
4. **Check** at normal priority, because no native session runs now: the checks W568 lists, updated only for the new
   date, including W567's 18 observer tests, `w567/run_rollover.py` and W556's command checker (zero rejections).
5. **Inventory.** Write `w572/delivery-inputs.json` listing every file of `round-16/`, and every file that differs from
   W568's inventory with the reason. Remove your own temporary copies before you finish; if a removal is refused,
   record it.
6. **Record:**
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
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
