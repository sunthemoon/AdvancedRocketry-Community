# TASK W515: prepare round 09's second night and attribute round 08's open failures, without starting the game

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w512`, on the new branch `codex/v1.8.0-w515` that Root created there from W513's commit `0aa99a37e`, so that the tracked harness stays the one W512 and W513 verified. Round 09's tools are bound to this path; do not rebind them |
| Branch note | This branch predates this task and W508's record. Read them at their absolute paths under `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/`. In your record, link only to files that exist on this branch, and name this task and W508's record as code spans |
| Decision | Root decision R746 (QUEUE row W515), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in TASK W489 applies, above all R690's per-step scoring and the ban on starting any client, server or other JVM |
| Sources | `records/W508.md` and the sealed round 08 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w500/round-08/`, above all `w508/FINDINGS.md`, `w508/attempt-results.json`, `w508/per-step-results.json`, `w508/revised-inputs.json` and `w508/row-timings.json`; [W513](records/W513.md) and round 09 under `phase2/authoring-w512/round-09/`, with `w512/OPERATOR-RUNBOOK.md`, `w513/FINDINGS.md`, `r742/changes.json` and `r742/restored.json`; [W512](records/W512.md); QUEUE rows W508 (R744), W512 (R740) and W513 (R742, R743); C6's source under `src/` (read only) |
| Outputs | Outside Git: round 09 in place, with your notes in `round-09/w515/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W515.md` |
| Time | Deliver by **12:00** local time. Round 09's second night starts at 23:30 on 2026-11-29 from your files |

## Why

Round 08 ran on the night of 2026-11-28 and is sealed. Its baseline smoke failed a scene check, so no capture can be
qualified from it, and four other rows failed or stopped early. Round 09's first night (W513) ran J18 and I04's two
cells; A14 and J19's second cell met pre-join connection timeouts, and no retry could run without fresh labels. Root
restored R742's eleven tool files, so round 09's window is again 2026-11-29 23:30 to 2026-11-30 07:30.

## What to do, in this order

1. **Verify first.** Before you change anything:
   - check `round-08/SHA256SUMS.txt` (SHA-256 `c272b7b83ed3cdc1d3da101c610b1ba38d8b50e83e7f2d79d562757276f4bca0`) and
     every round-08 member you read or copy from;
   - check every file of `authoring-w512/` against W512's inventory `round-09/w512/delivery-inputs.json` (SHA-256
     `651b700652d966d228b0e994e4fec62a10f1accada105eeac48b36c8f53158b2`). The only expected differences are the
     regenerated dry-check diagnostics; list any other;
   - check `round-09/w513/night-SHA256SUMS.txt` (SHA-256
     `344243b6b8d223d558d96ebfb7caccaded074265cf9882abb0d0f72c020e1353`). Its only expected differences are the eleven
     files `r742/restored.json` names, plus `r742/restored.json` itself as a new file.

   Save the three results in `w515/`. Never write inside rounds 01 to 08 or W513's night evidence.
2. **The baseline smoke.** Round 08's Vanilla smoke failed `execute if block 0 3 0 minecraft:grass_block` three
   times (`baseline-w500-vanilla-1-20-1/results.jsonl:4`), and its Forge smoke did not start. Find why from the smoke's
   world, its scene and the logs, write the cause in `w515/ATTRIBUTION.md`, and fix the scene in round 09's inputs with
   a test, keeping every other check of the smoke. Round 08 is sealed, so the qualification moves to round 09: add the
   smoke, Vanilla and Forge, as round 09's first segment, and rebind every capture gate from
   `authoring-w500/round-08/baseline-qualification.json` to `round-09/baseline-qualification.json`, hash-binding round
   09's own smoke proof, both profile and cleanup summaries and every listed native evidence file in the same way.
   Gates must still refuse while that file is absent. Never create it: only Root writes it, after reviewing the smoke.
3. **Attribute the open failures.** For each, read C6's source (read only) and the evidence, and write the
   attribution in `w515/ATTRIBUTION.md` with source lines and evidence paths. An operator fault gets a fix in round
   09's inputs, with a test. A product finding leaves the request unchanged and the row out of round 09's carry-over.
   - **I07 hull 0.** The north-facing railgun at `(1200,101,1200)` was not established in either attempt, after
     W508's eye-anchor correction (`i07-w491-hull-0-w508op1/results.jsonl:18`). Find what C6 requires to place it
     there and why the scene's placement fails.
   - **I06's last selected cell.** The station altitude controller at `(6,128,8)` in Space never reported its
     sentinel (`i06-w486-s2/results.jsonl:71`). Find what C6 requires for that placement in Space.
   - **C07 cell 4.** `arce_precision_resources.items[5].id` was absent where `advanced_circuit` was expected
     (`c07-r6-s4/results.jsonl:36`). Find what C6 writes in those slots after the earlier steps and whether the
     expectation or the scene is wrong.
   - **A14 and J19's second cell (round 09).** Both timed out before joining after the server answered commands
     (KI-V180-CONNECT-01). Confirm from the logs that nothing in the scene caused it.
4. **Fresh-label retries (R743).** Allocate fresh labels for A14's isolated lift-off and for J19 as a whole row, since
   J19's step 1 needs all six cells and no criterion is spliced across attempts. Keep every original file and label;
   add the fresh aliases. Where a historical preparation assertion compares labels or request IDs, let it compare
   through an explicitly enumerated alias list, as W509 did; do not delete, loosen or skip any assertion.
5. **Carry-over.** Fill `round-09/carry-over.json` through its one ordered input, each entry with its sessions, its
   estimate and its restart parent, in this order: I07, whole row with fresh labels, only if step 3 fixes hull 0;
   I06, whole row, only if step 3 finds an operator cause; C07, whole row, only if step 3 fixes cell 4. A row left out
   says why.
6. **Order.** The night's order is: the smoke; the carry-over; A14's retry; J19's retry; then round 09's frame-time
   segments in W512's order. Show it with each segment's estimate against 23:30 to 07:30 with the runner's dry check,
   without Java. Segments not reached by 07:30 stay NOT_RUN; do not reorder, skip or shorten segments to fit.
7. **Keep it runnable.** From this worktree, run and record: the dry validator; the operator tests; the three dry
   checks; the harness tests `python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q`.
8. **Inventory.** Write `w515/delivery-inputs.json` with every file of `authoring-w512/`, its size and SHA-256, the
   checks of step 1 and every changed file against W512's inventory.
9. **Record:** the attributions; every changed file; the order with its estimate; the commands; the result of
   `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Make no change under `src/`
  (frozen at C6, R600) or `scripts/campaign_client/`.
- Never write inside rounds 01 to 08, `authoring-w500/`, `authoring-w509/`, the judgment packages, or W513's night
  evidence in round 09; change only round 09's inputs and write your notes in `round-09/w515/`.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
