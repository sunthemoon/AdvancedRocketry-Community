# TASK W582: author G06 steps 2 and 4 with a read-only stopped-export reader, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w512`, on the new branch `codex/v1.8.0-w582` that Root created there from the shared commit named in QUEUE row W582 |
| Decision | Root decision R854 (QUEUE row W582), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W578](TASK-W578-I06-I08-COMPLETION.md) applies |
| Sources | [W581](records/W581.md) and its proposal `phase2/authoring-w581/G06-PROJECTION-PROPOSAL.md`; [W550](records/W550.md) and `phase2/authoring-w550/` (G06 rows and world); round 18's inputs under `phase2/authoring-w575/round-18/` through `w575/delivery-inputs.json` (SHA-256 `e20af8145df159a922e0d80cd3f1f653e931569fef6e5428eded63d59f5b1c05`, read only), including the stopped-mission observer in `round-18/tools/`; the G06 step texts in `records/CAMPAIGN-CHECKLISTS-G.md`; C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w582/`, with the reader, rows, scenarios, requests, tests and an `INTEGRATION.md` for a later round. Tracked: the record `docs/work/v1.8.0-root-queue/records/W582.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **06:00** local time on 2026-12-02 |

## Why

G06 steps 2 and 4 are NOT_RUN. W581 proposed one bounded, typed, read-only projection of a stopped export. Root decision
R854 scopes it as follows:

- **Only the stopped reader is in scope.** The capture of the live terminal view is not authorized: C6 is frozen, and
  the rules exclude client instrumentation, production packets, new APIs and debug actions.
- **Label the output honestly.** Call it allocated-instance and reward context, never proof of the UI selection.
- **Step 4's evidence chain:**
  1. an ordinary terminal frame before the start shows the selected option's yield and countdown;
  2. after the ordinary start and a clean stop, the reader shows the mission's allocated instance and the target body.
  The instance fields are its owner, origin, asteroid type, table version and bounded yield. A judge may weigh the
  displayed yield against the allocated instance's yield, with C6's selection lines. The record states the limit plainly.
- **Step 2's evidence chain:** the reader shows the mission's status and progress fields from the registry after the
  clean stop, joined with the terminal frames taken before the stop.
- **Gas-giant target context:** the same reader shows the gas mission's target body.

## What to do

1. **Read C6** at the lines the proposal names. Confirm the saved fields, their bounds and the schema, with files and
   lines.
2. **Write the reader** in `authoring-w582/`, never under `scripts/`. It must:
   - accept one hash-qualified completed session's clean-stop world export;
   - reuse the fixed registry path, candidate identity, clean-stop and inventory checks of round 18's stopped-mission
     observer;
   - enforce C6's bounds: 8,192 missions, 2,048 instances and 17 reward or yield entries;
   - refuse a UUID that appears twice, a wrong owner, an absent link, a wrong schema and a hash mismatch;
   - emit only the selected fields plus source hashes, never an arbitrary NBT expression;
   - open its input read only and write only its own output.
3. **Author G06 steps 2 and 4's rows** in ordinary play, in W550's world or a fresh one. Each row needs:
   - the terminal frames before and after the start;
   - the clean stop;
   - then the reader.
   Cover one asteroid resource mission and one gas-giant mission, with exact ledgers and literal `require` gates.
4. **Test the reader** with synthetic NBT fixtures built from C6's codec layout. Cover every refusal and every bound.
5. **Check** at idle priority, because a native round runs on this machine:
   - the dry validator on the new rows, including round 18's target lint;
   - round 18's operator tests against your own copy;
   - your tests;
   - W556's checker.
   Then **inventory** `authoring-w582/delivery-inputs.json`, keep the package below 100 MiB, and remove your own
   temporary copies. If a removal is refused, record it.
6. **Record:**
   - the C6 lines;
   - the reader and its refusals;
   - each row with its evidence chain and stated limit;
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
