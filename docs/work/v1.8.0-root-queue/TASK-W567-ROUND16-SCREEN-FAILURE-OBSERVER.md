# TASK W567: record the click target when a screen fails to open, for round 16, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w567` that Root created there from W561's commit `cdb21f2a5`. Round 16's tools are bound to this path |
| Decision | Root decision R819 (QUEUE row W567), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | W566's record (`records/W566.md` at commit `c7f741098` on branch `codex/v1.8.0-w566`, which you can read with `git show`) and its package `phase2/analysis-w566/` (read only); [W561](records/W561.md); round 16 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w561/round-16/`, identified by `w561/delivery-inputs.json`, whose SHA-256 is in QUEUE row W561; how earlier rounds capture native F3 frames (the `w529` readings) |
| Outputs | Round 16's changed files in place under `round-16/`, with your notes, tests and a new full inventory in `round-16/w567/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W567.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **09:30** local time on 2026-12-01 |

## Why

W566 compared 161 requests that teleport next to a rocket, right-click it and wait for its screen: 158 opened the
screen and 3 did not. Neither cause could be proved, because no failure kept what the click actually targeted.
Minecraft's F3 screen shows the targeted block and the targeted entity. Round 16 runs B06, whose step 7 failed this
way in round 15.

## What to do

1. **Verify first.** Check every file of `round-16/` against `w561/delivery-inputs.json` before changing anything.
2. **Add an observer** to round 16's operator. It runs only after a request fails with the precondition
   `a screen is not open`, before the existing failure screenshot. Without moving the player or the camera:
   - open F3, wait one settle, take a native F2 frame that shows F3's targeted block and targeted entity lines, then
     close F3;
   - read back, with read-only `data get` commands, the player's position, rotation and vehicle, and the nearest
     rocket's identity, position and any extent data that C6 stores. Name the C6 files and lines for each field.
   - Write all of it to the failure receipt.
3. **Keep everything else.** The observer never retries the request, never changes its result and never hides the
   original failure.
   - If the observer itself fails, record that and raise the original failure.
   - Keep every guard, assertion, attempt count, timeout and screenshot bound. Keep the observer within the existing
     failure path's time.
4. **Test** at idle priority, with tests that fail without the change:
   - the observer runs only on that precondition failure;
   - its order;
   - it sends only read-only commands, and W556's checker rejects none;
   - an observer failure keeps the original failure;
   - a success path is unchanged.
   Also run the dry validator (exit 2, structural PASS), round 16's operator and round tests through its runners, its
   dry checks and the harness tests.
5. **Inventory.** Write `w567/delivery-inputs.json` listing every file of `round-16/`, and every file that differs from
   W561's inventory with the reason. Recompute the projection only if the observer changes it.
6. **Record:**
   - the change and its source lines;
   - an example receipt from your tests;
   - the commands you ran;
   - `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Run Python at idle priority, because a native round may run during your task.
- Never write inside any other round folder, the other authoring folders, the planning, analysis or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
