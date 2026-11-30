# TASK W554: give round 13 round 15's provable snapshot-refusal rule, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w505`, on the new branch `codex/v1.8.0-w554` that Root created there from W549's commit `3393cad8a`. Round 13's tools are bound to this path |
| Decision | Root decision R801 (QUEUE row W554), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W551](TASK-W551-PHASE2-ROUND15-PREPARATION.md) steps 2 and 3 applies, for round 13. Run at idle priority and open no window: W553 runs round 15's native sessions now |
| Sources | Round 13 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w542/round-13/`, identified by `w549/delivery-inputs.json` (SHA-256 `57b6f95f68892c8139286d0f7d3fcafb51d18a84e3ea122052ef459d70ee93fc`); round 15's inputs under `phase2/authoring-w551/round-15/`, identified by `w551/delivery-inputs.json` (SHA-256 `319e9bfef6ff9acc4d06128b79c6cabcfe673e5e4b129ebe3995f067bcbc63b7`), above all `tools/restart_copy.py`, `tools/row_continuation.py` and `w551/` tests, read and copy only; W549's and W551's records (on branches `codex/v1.8.0-w549` and `codex/v1.8.0-w551`) |
| Outputs | Round 13's changed files in place under `round-13/`, with your notes and a new full inventory in `round-13/w554/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W554.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **00:30** local time on 2026-12-01 |

## Why

Round 13 starts at 22:00 on 2026-12-01 with W549's port of round 14's continue rule. That rule cannot fire for a failed
session in a same-copy restart row, because `restart_copy`'s deliberate refusal is always recorded as
`Temporary cleanup: RuntimeError` (R796). Round 15 fixed this with a provable refusal event and an exact-match
exception (R799). I04, A02 and E01 in round 13 have same-copy restarts.

## What to do

1. **Verify first.** Check round 13 against W549's inventory, and every round-15 file you copy against W551's.
2. **Port W551's changes into round 13, unchanged in meaning:**
   - `restart_copy`'s `restart-snapshot-refused` event before the unchanged refusal;
   - the removal of its own refused server copy, with `restart-refused-server-copy-removed`;
   - `row_continuation`'s exact-match exception (`["Temporary cleanup: RuntimeError"]` with the matching event, the
     copy absent, no Java, the lock released);
   - its twelve tests.

   Adapt only the row names, paths and the disposition directory (`w554/row-dispositions/`). Keep W549's
   dependencies and everything else.
3. **Check** at idle priority:
   - the dry validator: exit 2, with structural PASS;
   - the 364 operator tests;
   - W549's 3,094 tests;
   - the ported twelve;
   - the three dry checks;
   - the 246 harness tests.
4. **Inventory and record.** Write `w554/delivery-inputs.json`, listing every changed file with its reason. Record
   the changed files, the tests, the commands you ran and `python -B scripts/validate_repository.py` (`Summary:` with
   `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). The exception accepts exactly the
  one proven, by-design refusal. Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside rounds 01 to 12, 14 or 15, the other authoring folders other than round 13, or the planning,
  analysis or judgment packages. W553 runs round 15 now: never touch its files, processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
