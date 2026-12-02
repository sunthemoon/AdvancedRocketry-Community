# TASK W587: find the causes of round 20's A13 and B06 stops, without starting the game

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w512`, on the new branch `codex/v1.8.0-w587` that Root created there from the shared commit named in QUEUE row W587 |
| Decision | Root decision R874 (QUEUE row W587), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | Round 20 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w584/round-20/`, still running: read only the finished session folders `a13-w584-s0/` and `b06-w584-s0/`, the row dispositions and the inputs that W584's inventory `w584/delivery-inputs.json` lists, and record the SHA-256 of every file you read; [W583](records/W583.md) with `phase2/analysis-w583/` as the method to follow; [W566](records/W566.md) with `phase2/analysis-w566/` (its B06 analysis); the sealed rounds 13 (`phase2/authoring-w542/round-13/`) and 15 (`phase2/authoring-w551/round-15/`), read only and verified against their seals, for the earlier A13 and B06 stops; C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/analysis-w587/`, sealed with its own `SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W587.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **11:00** local time on 2026-12-02 |

## Why

Round 20 stopped two rows that also stopped in earlier rounds:

- **A13:** request `a13-w584-s0-s03-electrolyser-once` failed its readback: `data get block 40 150 34
  arce_machine.inventory.Items[{Slot:2b}].Count` never reported `data: 1b` in three attempts. W585 found no operator
  correction and named it F-W585-01.
- **B06:** request `b06-w584-s0-s07-outbound-leave` failed `require_screen(open=true)` with `a screen is not open`,
  after the Moon landing. W566 left round 15's identical stop unexplained. Round 20 now has W567's observer receipt for
  it.

A later round can rerun A13 and B06 only with a proven cause.

## What to do

1. **Verify** every sealed file you use against its seal, and hash every round 20 file you read.
2. **A13:** from the request, its results, the server and client logs, the frames and C6's electrolyser, power and
   inventory code, decide why slot 2 held no output when the readback ran: for example input, power, processing time,
   slot index or recipe. Compare with every passing electrolyser request of the same shape in earlier rounds.
3. **B06:** from the observer receipt, its frame and readbacks, the input markers and C6's code for the screen the
   click should open, decide where the player stood, what it held and what it targeted. Compare with every passing
   request of the same shape, as W583 did for A12.
4. **State each cause** in one of three forms:
   - proven, with the evidence lines;
   - likely, with what would prove it;
   - unknown, with what was ruled out.
   Say whether the cause is in the request inputs or in C6. A defect in C6 is a finding, never something to work around.
5. **If a cause is in the inputs,** write a corrected request for a later round in `analysis-w587/`. Keep every guard,
   assertion, attempt count and timeout. Justify each changed value with source lines and check it with W556's command
   checker. List every request in round 20's and round 21's inputs that would meet the same cause. Do not change
   either round.
6. **Record:**
   - each cause with its evidence;
   - each corrected request;
   - the requests at risk;
   - the commands you ran;
   - `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Run Python at idle priority, because round 20 runs on this machine during your task.
- Never write inside any round folder, the authoring folders, the planning folder or the judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start, and never touch round 20 or its worker's processes.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.

## R875 addition: E01

Round 20 also stopped E01 in its first session: request `e01-w584-s0-s04-craft-machine_casing-2` failed its
inventory precondition (the silicon wafer in slot 9, the basic circuit in slot 10 and the items after them were not
all present). Round 13's E01 stop had a different cause (W573: the crafting table was never placed). Find this cause
in the same three forms, with corrected requests if it lies in the inputs. A02's and G06's first-session stops failed
W575's target readbacks; Root gives those to a separate task, so leave them out. Your deadline moves to **13:00**.
