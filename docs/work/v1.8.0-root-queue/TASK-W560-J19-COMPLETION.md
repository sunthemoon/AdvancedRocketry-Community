# TASK W560: complete J19's steps 3, 6 and 10 on W555's package, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w560` that Root created there from the shared commit named in QUEUE row W560 |
| Decision | Root decision R809 (QUEUE row W560), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W559](TASK-W559-I07-MODEL-AUTHORING.md) applies: literal `require` gates tested through the real matcher, W556's command checker rejecting nothing, idle priority, no window and no JVM |
| Sources | W555's package `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w555/`, identified by its `delivery-inputs.json`, and [W555](records/W555.md) (above all its uncompleted scope and findings); W556's checker (`phase2/authoring-w556/`); the step texts in [CAMPAIGN-CHECKLISTS-J](records/CAMPAIGN-CHECKLISTS-J.md) (J19); C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w560/`, a complete J19 package (W555's inputs copied and verified, with the gaps closed) and an `INTEGRATION.md`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W560.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **05:30** local time on 2026-12-01 |

## Why

W555 authored J19's continuous row except steps 3, 6 and 10, and their dependent sessions are blocked (R804):
- **Step 3:** the observatory's separate pause cases, above all the unloaded required cell.
- **Step 6:** the processor row as the checklist has it.
- **Step 10:** the station case and its changed-system pause.

Several later rounds will need a J19 package that runs whole.

## What to do

1. **Verify** W555's package against its inventory and copy it into `authoring-w560/`.
2. **Close the three gaps.** For each, read W555's finding, then C6's source for the ordinary way to reach the state
   and the readback that proves it, with files and lines. Author it on the same continuous chain or a pinned saved copy
   as the row requires, and unblock the dependent sessions. If a state cannot be reached by ordinary means in C6, say so
   with the source lines as a finding. Never force a state with NBT, a debug command or a test hook, and never claim a
   gap as a C6 limit without that proof.
3. **Check** at idle priority:
   - the dry validator on the row: no unfinished J19 step unless it is a proved finding;
   - round 11's operator tests against your own copy;
   - W555's and your tests;
   - W556's command checker, which must reject nothing.

   Then **inventory** (`authoring-w560/delivery-inputs.json`).
4. **Record** each gap's resolution or finding with its source lines, the estimate, the commands you ran and `python
   -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Open no window and capture no
  screen. Make no change under `src/`, `scripts/campaign_client/` or `scripts/campaign_observe/`.
- Never write inside any round folder, the other authoring folders, the planning, analysis or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
