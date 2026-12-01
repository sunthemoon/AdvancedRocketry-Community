# TASK W578: complete I06 step 2 and I08 steps 1 to 3, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w578` that Root created there from the shared commit named in QUEUE row W578 |
| Decision | Root decision R846 (QUEUE row W578), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W571](TASK-W571-J14-COMPLETION.md) applies: ordinary play with exact ledgers, literal `require` gates tested through the real matcher, W556's checker rejecting nothing, no debug command, NBT edit or granted mod item, idle priority, no window and no JVM |
| Sources | [W552](records/W552.md) and its package `phase2/authoring-w552/`; [W571](records/W571.md) and `phase2/authoring-w571/` for the visor variants and ordinary production; round 18's inputs under `phase2/authoring-w575/round-18/` through `w575/delivery-inputs.json` (SHA-256 `e20af8145df159a922e0d80cd3f1f653e931569fef6e5428eded63d59f5b1c05`, read only), which carry every current harness fix, including the target readbacks and their lint; the I06 and I08 step texts in `records/CAMPAIGN-CHECKLISTS-I.md`; C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w578/`, with rows, scenarios, requests, tests and an `INTEGRATION.md` for a later round. Tracked: the record `docs/work/v1.8.0-root-queue/records/W578.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **19:30** local time on 2026-12-01 |

## Why

W552 left I06 step 2 and I08 steps 1 to 3 NOT_RUN. I06 step 2 still needs intended-context inputs for:
- the space elevator capsule's ordinary pending ride;
- visor variants;
- active laser, accretion-disc and tether effects;
- custom planetary and station sky contexts;
- long recipe and status states.

I08's presentation matrix is incomplete. I06 step 3 needs a human listener and stays NOT_COVERED. I08 step 5 keeps its
FAIL.

## What to do

1. **Read C6** for each missing context: how ordinary play reaches it, and which resource it draws. Give files and
   lines.
2. **Author I06 step 2's contexts** in a K16 copy or a fresh world, justified with source lines. Reuse W571's ordinary
   production for the visors. Record any context C6 cannot reach in ordinary play as a finding, never a forced state.
3. **Author I08 steps 1 to 3's matrix** as the step texts require: every language, scale and screen cell, each with
   its readbacks.
4. **Check** at idle priority, because a native round runs on this machine:
   - the dry validator on the new rows, including round 18's target lint;
   - round 18's operator tests against your own copy;
   - your tests;
   - W556's checker.
   Then **inventory** `authoring-w578/delivery-inputs.json`, keep the package below 100 MiB, and remove your own
   temporary copies before you finish. If a removal is refused, record it.
5. **Record:**
   - each context with its source lines;
   - the matrix;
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
