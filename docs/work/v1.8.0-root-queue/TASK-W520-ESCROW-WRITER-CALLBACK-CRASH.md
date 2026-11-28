# TASK W520: diagnose the escrow writer crash in run 46192966330

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w520`, branch `codex/v1.8.0-w520` from the shared branch |
| Decision | Root decision R752 (QUEUE row W520), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | `src/main/java/io/github/sunthemoon/advancedrocketrycommunity/resourceescrow/` (in particular `EscrowLedgerWriter`, `EscrowCoordinator`, `ResourceEscrowSavedData` and `EscrowRuntime`) and the GameTests and fixtures that drive or replace them, read only; `src/main` on the shared branch equals C6, `c8fa16e16`; [W107C](records/W107C.md) for the stale-callback guard and `EscrowLedgerWriterStaleCallbackTest`; [W467](records/W467.md) and its survey for earlier hosted failures; [W468](records/W468.md) for the form of a diagnosis |
| Inputs (read only) | Run 46192966330 (branch `codex/v1.8.0-w517`, head `b44030148`, whose changes are client screen code and tests only), attempt 1, shard 2: during batch `rocket_settlement_idle:1` the GameTest server crashed in the server tick with `IllegalArgumentException: Stale or foreign writer callback` from `EscrowTags.require`, called at `EscrowLedgerWriter.java:210`, about 2.4 minutes into the shard. Root saved the job log and the shard artifact in `D:/GitHub/ARCE-Task-Evidence/root-queue/W520/ci-46192966330/`. The other three shards passed. C6's passing shard artifacts are at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/hosted-shards-44770334930/`. Root reran the failed jobs; Root adds that result to QUEUE row W520. Open ZIPs read only with `python -I` |
| Outputs | Tracked: only the record `docs/work/v1.8.0-root-queue/records/W520.md` |
| Lock | Read only by default. If a local reproduction is needed, run only the shard's batches up to and including `rocket_settlement_idle` with the heavy-JVM lock per WORKER-RULES, at most three repetitions, no console window, and record each. Release the lock by **21:00**, because tonight's client run takes the machine from 23:30 |
| Time | Deliver by **14:00** |

## Why

The crash ended the whole GameTest server, and it came from C6's server code, not from the branch's client change.
If a player's server can reach it, a stale ledger write completion would crash a live server. Root needs to know which
it is before the candidate decision (R716).

## What to do

1. From the source, explain when `EscrowLedgerWriter.tick` can poll a completion whose generation or digest differs
   from the captured snapshot: what replaces `captured`, resets the writer or leaves an earlier completion queued
   (abandonment, drain, a second writer for the same file, a saved-data reload, a test fixture that swaps the
   runtime or the saved data while an IO task runs).
2. From the failed shard's log and `gametest.log`, compared with C6's passing shard: the batch order and neighbours,
   which tests ran before `rocket_settlement_idle` and what they do to the escrow runtime or saved data, autosaves,
   writer generations and completions in the window, and timing.
3. Search W467's survey and the failed job logs it lists for earlier occurrences of this message or this stack.
4. Classify the cause as TEST (a fixture or test leaves a writer or completion behind, or replaces state while an IO
   task runs, and no player path does this), PRODUCT (a player or server path can reach it: say how, what a player
   would meet, and how likely it is) or UNKNOWN, with the evidence. For PRODUCT, propose known-issue text and a
   minimal fix with the test that would show it; for TEST, describe the fixture fix. Also say whether a guard that
   throws in the server tick is the right response here, or whether it should refuse the completion and log.
5. **Record** the findings, commands and anything left open, and run `python -B scripts/validate_repository.py`; its
   `Summary:` line must show `0 failed`.

## Rules

- No change under `src/` (frozen at C6, R600), to tests, scripts or other records. Do not call the crash fixed or
  harmless without evidence.
- Do not start a Minecraft client. Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -I <script file>` for the ZIPs. Never pipe a heredoc into
  `python -`, and leave no process running when you finish.
- Complete sentences. Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
