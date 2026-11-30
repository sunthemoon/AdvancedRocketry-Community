# TASK W566: find why two clicks in round 15 opened no screen, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w566` that Root created there from the shared branch |
| Decision | Root decision R817 (QUEUE row W566), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | W553's record (QUEUE row W553 names its commit) and round 15 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w551/round-15/`, sealed by its `SHA256SUMS.txt` (read only); C6's source under `src/` (read only); round 13's A02 and E01 inputs under `phase2/authoring-w542/round-13/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/analysis-w566/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W566.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **09:30** local time on 2026-12-01 |

## Why

Two requests in round 15 failed the same precondition, `require_screen(open=true)` reporting `a screen is not open`
after a right-click. W553 left both causes unproved:
- **A12:** request `a12-w551-s47-board` in session `a12-w551-s47` (the 512-block flight segment). It teleports the
  player three blocks from the rocket facing it, right-clicks the screen centre with hotbar slot 9 selected, and waits
  five seconds for a screen. The same request shape boarded the 64-block rocket in an earlier session. The failure
  frame is `a12-w551-s47/evidence/screenshots/a12-w551-s47-board-failure-0-failure.png`.
- **B06:** request `b06-w553-s0-s07-outbound-leave` in session `b06-w553-s0`, after the Moon landing.

A later round can rerun A12's six remaining segments, B06 step 7 and all of I09 only with a proven cause.

## What to do

1. **Verify** every round 15 file you use against its seal.
2. **For each failure,** compare the failed request with every successful request of the same shape in round 15 and
   earlier sealed rounds. Use the request and result lines, the cursor diagnostics, the input markers, the client and
   server logs and the native frames.
3. **Read C6** for what the click should hit and open: the rocket entity's interaction and bounding box, how an
   assembled rocket's size changes it, and the screen that the B06 click should open. Give files and lines.
4. **State the cause** in one of three forms:
   - proven, with the evidence lines;
   - likely, with what would prove it;
   - unknown, with what was ruled out.
   Say whether the cause is in the request inputs or in C6. A defect in C6 is a finding, never something to work around.
5. **If the cause is in the inputs,** write a corrected request for a later round in `analysis-w566/`. Keep every
   guard, assertion, attempt count and timeout, justify each changed value with source lines and check it with W556's
   command checker.
   - Check round 13's A02 and E01 requests for the same request shape, and list every one that would meet the same
     cause. Do not change round 13.
6. **Record:**
   - each cause with its evidence;
   - each corrected request;
   - the round 13 requests at risk;
   - the commands you ran;
   - `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Run Python at idle priority, because a native round may run during your task.
- Never write inside any round folder, the authoring folders, the planning folder or the judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
