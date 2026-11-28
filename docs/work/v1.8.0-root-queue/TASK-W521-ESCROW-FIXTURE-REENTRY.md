# TASK W521: stop three settlement fixtures from requesting a ledger write inside the writer's tick

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w517`, branch `codex/v1.8.0-w517` at `bc63ec9d6`, which holds the unmerged fixes of W493, W504, W507, W517 and W519. Add your commit on top; do not rewrite history |
| Branch note | This branch predates this task and [W520](records/W520.md). Read the task and `records/W520.md` at their absolute paths under `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/`. In your record, link only to files that exist on this branch, and name this task and W520's record as code spans |
| Decision | Root decision R754 (QUEUE row W521), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | `records/W520.md` sections 1, 2 and 6; `RocketSettlementIdleGameTests`, `EscrowOperatorGameTests` and `RocketSettlementNormalizationGameTests` under `src/main/java/io/github/sunthemoon/advancedrocketrycommunity/resourceescrow/`; `EscrowLedgerWriter` and `EscrowCoordinator` there, read only; W520's demonstration in `D:/GitHub/ARCE-Task-Evidence/root-queue/W520/work/demo/` (read only) |
| Outputs | One commit with the fixture change; the record `docs/work/v1.8.0-root-queue/records/W521.md` |
| Time | Deliver by **13:00** local time. Hold the heavy-JVM lock for Gradle as WORKER-RULES says and release it by **21:00**, because tonight's client run takes the machine from 23:30 |

## Why

Hosted run 46192966330 crashed a GameTest shard with `Stale or foreign writer callback`. W520 traced it to the three
fixtures' L1 completion callbacks, which call `coordinator.persistTransitions()` while the ledger writer is still
inside the tick that delivers L1. When L1 is acknowledged ten or more ticks late, that request passes the
coordinator's cadence and the writer captures it twice (R753). No ordinary C6 server reaches this, so the fix belongs
to the fixtures. The writer's own handling is a separate, later change before any admission switch, and is not part of
this task.

## What to do

1. In each of the three fixtures, remove only the `coordinator.persistTransitions()` call from the L1 completion
   callback (C6 lines 465, 70 and 43, as W520 lists them). Keep `applySource` and `transition` where they are, and
   keep every later step, assertion, wait and timeout unchanged.
2. Before you change anything, confirm from the source for each fixture that a later test tick, or the runtime's own
   `persistTransitions` in `EscrowRuntime.tick` outside any callback, still persists the pending transition before
   the step that needs it, so the test still proves what it proved. If that does not hold for a fixture, do not change
   it; report why.
3. Search the other GameTests and fixtures for any other completion callback that calls a coordinator method that
   requests a ledger write (`persistTransitions`, `autosave`, `commitPreparations`, `beginSettlement`,
   `settlementWriteExact`, `retire`, `retireNative`). Change nothing else; list each one you find, with file and line,
   for Root.
4. Do not change `EscrowLedgerWriter`, `EscrowCoordinator`, `EscrowRuntime` or any other product class.

## Tests and checks

- Under the heavy-JVM lock: `gradlew.bat --offline clean build`, then `runData` followed by `git diff --exit-code`,
  then `runGameTestServer` and `python -B scripts/check_gametest_log.py build/gametest/logs/latest.log`. Report each
  result.
- Under the same lock, run the three fixtures' batches three more times on their own, if the GameTest runner allows a
  batch filter as the hosted shards do, and report each run.
- `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No save schema, network format, permission, service logic or ADR change.
- Do not start a Minecraft client. Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish. Remove any export or copy you make before you finish.
- Commit on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
