# TASK W574: move round 17's first start to 20:00 today, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w574` that Root created there from W569's commit `c9be6ab36`. Round 17's tools are bound to this path |
| Decision | Root decision R835 (QUEUE row W574), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W572](TASK-W572-ROUND16-WINDOW-NOW.md) applies, for round 17 instead of round 16 |
| Sources | [W569](records/W569.md) and QUEUE row W569, which names Root's regenerated inventory; W572's record (`records/W572.md` at commit `2d4b37192` on branch `codex/v1.8.0-w572`, which you can read with `git show`) as the model; round 17 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w569/round-17/`, identified by `w569/delivery-inputs.json` (SHA-256 `0d377bf55c6f6edeb776c81566c4b23a6e7867b8013b1e1df460dc0cf8299f0a`) |
| Outputs | Round 17's changed files in place under `round-17/`, with your notes and a new full inventory in `round-17/w574/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W574.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **10:30** local time on 2026-12-01 |

## Why

Round 16 started at 08:45 and is projected to end at about 20:39. Round 17 opens only at 09:00 tomorrow, which would
leave the machine idle overnight. Its run waits for round 16's seal before any Java.

## What to do

1. **Verify first.** Check every file of `round-17/` against `w569/delivery-inputs.json` before changing anything.
2. **Change only the first start:** 2026-12-01 20:00.
   - Keep the last start at 2026-12-04 09:00 (exclusive), the input deadline at 09:13 and the stop at 09:15.
   - Change it in every guard and cutoff W569 set, keeping each file's line endings.
   - Keep W569's I09 dependency, the predecessor-seal wait and W567's observer byte for byte.
   - Make sure every clock minute from 20:00 on 2026-12-01 to 08:59 on 2026-12-04 is allowed and every minute outside
     is refused.
3. **Show** the projection from 20:00 with the runner's dry check, without Java.
4. **Check** at idle priority, because round 16 runs on this machine: the checks W569 lists, updated only for the new
   date, including its 77 tests, W567's observer tests and W556's command checker (zero rejections).
5. **Inventory.** Write `w574/delivery-inputs.json` listing every file of `round-17/`, and every file that differs from
   W569's regenerated inventory with the reason. Keep the package below 100 MiB, and remove your own temporary copies
   before you finish. If a removal is refused, record it.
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
  Never touch round 16 or W562's processes.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
