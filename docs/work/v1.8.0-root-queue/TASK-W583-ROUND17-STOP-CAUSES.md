# TASK W583: find the causes of round 17's two screen stops, without starting the game

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w512`, on the new branch `codex/v1.8.0-w583` that Root created there from the shared commit named in QUEUE row W583 |
| Decision | Root decision R862 (QUEUE row W583), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | [W570](records/W570.md) and round 17 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w569/round-17/`, sealed by its `SHA256SUMS.txt` (read only); [W566](records/W566.md) with `phase2/analysis-w566/`; [W573](records/W573.md) with `phase2/analysis-w573/`; [W567](records/W567.md) for the observer; round 15 under `phase2/authoring-w551/round-15/` (read only); round 18's and round 19's inputs under `phase2/authoring-w575/round-18/` and `phase2/authoring-w579/round-19/` (read only); C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/analysis-w583/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W583.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **08:00** local time on 2026-12-02 |

## Why

Round 17 stopped two rows on the same precondition, `require_screen(open=true)` reporting `a screen is not open`:

- **A12:** request `a12-w569-s47-board` in session `a12-w569-s47`, the 512-block boarding click. Round 15 failed the
  identical request (`a12-w551-s47-board`), and W566 left that cause UNKNOWN for lack of a picked-target or rocket
  readback. Round 17 now has W567's observer receipt, with a native F3 frame, three player readbacks and four rocket
  readbacks (identity, position, bounds and seat extent). A failure that repeats on identical inputs points to a
  deterministic cause.
- **I09:** request `i09-w569-s80-input-0` in session `i09-w569-s80`, a JEI recipe-view input. After its second Escape
  the screen guard failed. W573 proved a second-Escape authoring error in I04, and I09's sessions `s63` to `s79` passed.

A later round can rerun A12's remaining sessions and I09's last six only with a proven cause. Round 18 is running now,
and its A02 and E01 board requests may share A12's cause.

## What to do

1. **Verify** every round 17 and round 15 file you use against its seal.
2. **A12:** from the observer receipt, its F3 frame and readbacks, and C6's rocket interaction, bounding-box and seat
   code, decide where the player stood and looked relative to the rocket's pick box at the failure. Compare with every
   successful board request of the same shape, including round 15's and round 17's 64-block boardings. Give files and
   lines.
3. **I09:** compare the failed input, step by step, with the same-shape inputs that passed in `s63` to `s79` and with
   W573's I04 finding. Use the request and result lines, the input markers and the frames.
4. **State each cause** in one of three forms:
   - proven, with the evidence lines;
   - likely, with what would prove it;
   - unknown, with what was ruled out.
   Say whether the cause is in the request inputs or in C6. A defect in C6 is a finding, never something to work around.
5. **If a cause is in the inputs,** write a corrected request for a later round in `analysis-w583/`. Keep every guard,
   assertion, attempt count and timeout. Justify each changed value with source lines and check it with W556's command
   checker. Then list every request in round 18's and round 19's inputs that would meet the same cause, with its
   session and how soon round 18 reaches it. Do not change round 18 or round 19.
6. **Record:**
   - each cause with its evidence;
   - each corrected request;
   - the round 18 and round 19 requests at risk;
   - the commands you ran;
   - `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Run Python at idle priority, because round 18 runs on this machine during your task.
- Never write inside any round folder, the authoring folders, the planning folder or the judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start, and never touch round 18 or its worker's processes.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
