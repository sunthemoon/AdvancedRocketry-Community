# TASK W549: give round 13 round 14's continue rule and receipt audit, and add E01, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w505`, on the new branch `codex/v1.8.0-w549` that Root created there from W545's commit `4f2eef3d5`. Round 13's tools are bound to this path |
| Decision | Root decision R792 (QUEUE row W549), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W546](TASK-W546-PHASE2-ROUND14-PREPARATION.md) applies, for round 13. Run at idle priority and open no window: W548 runs round 14's native sessions now |
| Sources | Round 13 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w542/round-13/`, identified by `w545/delivery-inputs.json` (SHA-256 `6ae0e9d47d90c740c59021adec9049e1f4f28f22cef92a113c54162ea0f1f31c`); round 14's inputs under `phase2/authoring-w546/round-14/`, identified by `w546/delivery-inputs.json` (SHA-256 `f4a33828002b17588170ed0a59d06c813c87cc95d73b70fbcb42d4c62b492e20`), above all `tools/row_continuation.py`, its changes to `tools/night_round06.py`, its tests and `w546/RECEIPT-AUDIT.md`, read and copy only; W547's package `phase2/authoring-w547/`, identified by its `delivery-inputs.json` (SHA-256 `a1295c71e033f331057dfe1ab24ab4bb9effc07486db3b8175b1c5e8e18a3700`), with its `INTEGRATION.md`; the records of W542, W544, W545, W546 and W547 (W546's and W547's on branches `codex/v1.8.0-w546` and `codex/v1.8.0-w547`) |
| Outputs | Round 13's changed and imported files in place under `round-13/`, with your notes and a new full inventory in `round-13/w549/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W549.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **22:30** local time on 2026-11-30 |

## Why

Round 13 runs the smoke, C04, I04 and A02 from 22:00 on 2026-12-01 (584 minutes of 1,440). It still has the old
rule that one stopped row ends the round, and its C04, I04 and A02 receipts have not had round 14's literal-reply
audit. W547 authored E01 as one continuous row (about 360 minutes), with every `require` tested through the real
matcher (R792).

## What to do

1. **Verify first.** Check round 13 against W545's inventory, the round-14 files you copy against W546's, and E01's
   files against W547's.
2. **Continue rule.** Port W546's `row_continuation.py`, its runner changes and its tests into round 13 unchanged
   in meaning. The runner stops by default. After spent corrections, a disposition file bound to the stopped summary
   hashes lets it resume, only with cleanup finished, no Java and the lock released. Dependent rows are blocked;
   decide and test round 13's dependencies (C04, I04, A02 and E01 are separate worlds, so state what each depends
   on). Adapt only the row names and paths.
3. **Receipt audit.** Audit every `require` and expected reply in round 13's C04, I04 and A02 inputs as W546 did:
   regular-expression syntax in a literal matcher, and singular or plural, count or order wording that differs from
   vanilla's message key or C6's source string. Fix the faulty ones with tests through the real matcher of
   `scripts/campaign_client/`, never accepting a different state. Write `w549/RECEIPT-AUDIT.md`.
4. **Import E01** exactly as W547's `INTEGRATION.md` names it, after A02, with fresh labels and its original labels as
   aliases. Its flight spans use round 13's parted video. Prove one span through the writer and checker as W545 did.
5. **Show** the order (smoke, C04, I04, A02, E01) with each segment's estimate against round 13's unchanged window,
   with the runner's dry check and without Java.
6. **Check** at idle priority:
   - the dry validator;
   - the 364 operator tests;
   - W542's, W544's, W545's and W547's tests;
   - the ported continue-rule tests;
   - your audit tests;
   - the three dry checks;
   - the 246 harness tests.
7. **Inventory and record.** Write `w549/delivery-inputs.json`, listing every changed file with its reason. In the
   record, list the port, the audit table, the E01 import, the order with its estimate, the commands you ran and
   `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts, byte bounds or gap bounds (AGENTS.md section 5). Tracked
  tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside rounds 01 to 12 or 14, the other authoring folders other than round 13, or the planning,
  analysis or judgment packages. W548 runs round 14 now: never touch its files, processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
