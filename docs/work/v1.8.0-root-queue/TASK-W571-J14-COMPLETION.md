# TASK W571: complete J14 steps 1 to 8 with ordinary production, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w571` that Root created there from the shared commit named in QUEUE row W571 |
| Decision | Root decision R827 (QUEUE row W571), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W563](TASK-W563-A02-STATION-STEPS.md) applies: literal `require` gates tested through the real matcher, W556's command checker rejecting nothing, idle priority, no window and no JVM |
| Sources | [W550](records/W550.md) (gaps 3 to 5) and its package `phase2/authoring-w550/`; [W563](records/W563.md) and `phase2/authoring-w563/` as the model for ordinary crafting with exact ledgers; round 17's inputs under `phase2/authoring-w569/round-17/` through `w569/delivery-inputs.json` (SHA-256 `0d377bf55c6f6edeb776c81566c4b23a6e7867b8013b1e1df460dc0cf8299f0a`, read only), which carry every current harness fix; the J14 step texts in the `records/CAMPAIGN-CHECKLISTS-*.md` file that holds J14; C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w571/`, with rows, scenarios, requests, tests and an `INTEGRATION.md` for a later round. Tracked: the record `docs/work/v1.8.0-root-queue/records/W571.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **12:00** local time on 2026-12-01 |

## Why

J14 steps 1 to 8 stay NOT_RUN. The K16 fixture lacks the guarded jetpack, two low-pressure tanks, two visors and
hydrogen input that step 1 needs, and steps 2 to 7 depend on step 1 (W550 gap 3). Step 8 also lacks independent
left and right camera views, the loose-tank layout and the actual Earthbright visor swap (W550 gap 5). Steps 9 and 10
need two real clients and stay NOT_COVERED.

## What to do

1. **Read C6** for each missing item: its recipe or machine, the hydrogen source, how the jetpack and tanks are filled,
   and the protection statuses the HUD shows. Give files and lines.
2. **Author step 1's production** as ordinary play in a K16 copy or a fresh world, justified with source lines:
   - every crafting or machine transaction with exact before-and-after ledgers, like W563's eleven;
   - vanilla supplies only as explicit scene preparation;
   - never a debug command, NBT edit or granted mod item.
   Cover the statuses W550 lists as unauthored: BREATHABLE_VOLUME, VOLUME_PENDING, no snapshot or authorization, and
   maximum capacity. Use C6's own readbacks, never the atmosphere command, as the status evidence.
3. **Author steps 2 to 8** on that production:
   - the initial ASSEMBLED and ridden state, and the exceptional FAILED_RECOVERABLE and DISASSEMBLED states, only
     where C6 reaches them in ordinary play;
   - step 8's independent left and right camera views, the loose-tank layout and the Earthbright visor swap.
   Never force a damaged rocket or invent a state C6 cannot reach; record an unreachable state as a finding.
4. **Check** at idle priority, because round 13 runs on this machine:
   - the dry validator on the new rows;
   - round 17's operator tests against your own copy;
   - your tests;
   - W556's checker.
   Then **inventory** `authoring-w571/delivery-inputs.json` and keep the package below 100 MiB. Remove your own
   temporary copies before you finish. If a removal is refused, record it, as W569 did.
5. **Record:**
   - the setting and its justification;
   - each transaction and readback with its source lines;
   - any finding;
   - the estimate;
   - the commands you ran;
   - `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Open no window and capture no
  screen. Make no change under `src/`, `scripts/campaign_client/` or `scripts/campaign_observe/`.
- Never write inside any round folder, the other authoring folders, the planning, analysis or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
