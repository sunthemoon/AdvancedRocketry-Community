# TASK W573: classify round 13's failures and analyse clicks after a teleport, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w514`, on the new branch `codex/v1.8.0-w573` that Root created there from the shared branch |
| Decision | Root decision R833 (QUEUE row W573), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | [W543](records/W543.md) and sealed round 13 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w542/round-13/`; [W553](records/W553.md) and sealed round 15 under `phase2/authoring-w551/round-15/`; [W566](records/W566.md) and its package `phase2/analysis-w566/`; earlier sealed rounds under `phase2/`; [W527](records/W527.md) on JEI's nested screens; C6's source under `src/` (read only). Verify every file you use against its round's `SHA256SUMS.txt` |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/analysis-w573/`, sealed with its own `SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W573.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **12:30** local time on 2026-12-01 |

## Why

Round 13 stopped three rows within minutes, and round 15 stopped three more. Most of the stops came when a click right
after a teleport opened no screen or touched nothing. W566 compared 161 rocket requests and could not prove a cause.
Root's score (R832) counts two round 13 readback failures as FAIL until they are classified. It keeps the earlier
result for steps whose action never completed.

## What to do

1. **Classify A02 step 9 and E01 step 3.** The round 13 scorer reported `Field comparison failed: same` and `Reply does not
   contain the declared field`. Read each step's oracle in round 13's row descriptors, the receipts it compared and C6's
   source.
   - Say whether the oracle compared a completed readback that contradicts the expectation, which makes it a product
     FAIL candidate with C6 lines.
   - Otherwise say whether it is an artifact of the stopped session, such as a reading from a session that never ran
     or a reply the request never received.
2. **Clicks after a teleport.** Across every sealed round, list every request that teleports the player and then clicks
   a block or entity, and record whether its screen or action succeeded. This covers crafting tables, machines, loaders,
   rockets and pickaxe pickups, beyond W566's rocket census.
   - For each request, give the time from the teleport command to the click and any "moved too quickly" warning in the
     server log near it.
   - Add the player's position and rotation before and after, where a readback or F3 frame shows them, and any chunk
     or entity loading near it.
   - Say whether the failures differ from the successes in any of these, and state a cause as proven, likely or unknown,
     with the evidence lines.
3. **I04's second ESC.** Request `i04-w542-s1-s04-w486-direct-fluid-electrolyzing-input` expects a screen still open after
   its second ESC. Using round 09's and W527's evidence on how one ESC closes JEI's nested screen, say whether that
   expectation is wrong. If it is, write the corrected operations for a later round in `analysis-w573/`. Keep every
   other operation and guard.
4. **Propose, do not apply.**
   - If a cause is proven or likely, propose the smallest harness readiness check that would make such clicks
     deterministic, with its bound and its tests. One example is waiting until a readback shows the teleported position
     before clicking.
   - It must never retry an action, raise a timeout or hide a failure. A C6 defect is a finding, never something to
     work around.
5. **Record:**
   - each classification with its evidence;
   - the click table's summary and the cause;
   - I04's corrected operations;
   - the proposal;
   - the commands you ran;
   - `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Read only, except your outputs. Never write inside a round folder, an authoring folder or another analysis or judgment
  package. Start no game, server, Gradle task or JVM, open no window and capture no screen.
- Never close, change or block a program you did not start. A native round runs on this machine now, so run Python at
  idle priority and keep each command short.
- Run Python only as `python -B <script file>`. Never pipe a heredoc into `python -`, and leave no process running when
  you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
