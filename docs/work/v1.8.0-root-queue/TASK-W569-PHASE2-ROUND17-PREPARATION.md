# TASK W569: prepare round 17 with A12 and I09, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w569` that Root created there from the shared commit named in QUEUE row W569. Bind round 17's tools to this path |
| Decision | Root decision R824 (QUEUE row W569), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W561](TASK-W561-PHASE2-ROUND16-PREPARATION.md) applies, except where this task changes it. Run at idle priority and open no window: W543 runs round 13 now |
| Sources | Round 16's inputs under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w561/round-16/`, only through `w568/delivery-inputs.json` (SHA-256 `d6443c8e746697fa463f2b707322b7afdc870f181b5c05d902001df7f5c5420f`), never its session folders; sealed round 15 under `phase2/authoring-w551/round-15/` (verify what you read against its `SHA256SUMS.txt`); the records of [W553](records/W553.md), [W561](records/W561.md), [W565](records/W565.md), [W566](records/W566.md), [W567](records/W567.md) and W568 (on branch `codex/v1.8.0-w568`) |
| Outputs | Outside Git: round 17 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w569/round-17/`, with your notes in `round-17/w569/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W569.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **10:30** local time on 2026-12-01 |

## Why

Round 16 runs from about 22:00 tonight until about 10:00 on 2026-12-02. In round 15, A12's 512-block flight segment
failed its boarding screen, so six A12 segments did not run. W551's continuation rule then blocked all 22 of I09's
segments, as a precaution, because I09's large scenes need A12's paired baselines. Round 17 follows round 16 with A12
and I09 as whole rows.

## What to do

1. **Verify first.** Check every file you copy against its inventory or seal.
2. **Build round 17 from round 16's inputs**, as W561 built round 16:
   - Use fresh labels and keep the original labels as aliases.
   - Rebind the gates to `round-17/baseline-qualification.json` with its own smoke proof. Never create that file.
   - Bind the tools to this worktree.
   - Keep every fix round 16 carries: the continue rule and refusal exception (dispositions in `w569/row-dispositions/`),
     W557's command check, W558's rollover correction, W565's multi-day window method and W567's screen-failure
     observer, each with its tests.
3. **Carry W553's A12 corrections.** Bring in the four restored post scenarios from sealed round 15, with their source
   hashes and attribution. Fix the packaging gap W553 left open: the restored old-label post scenarios lack flat-request
   index files. Keep every action and expectation.
4. **Make I09's dependency exact.** Read I09's and A12's row inputs and find which A12 sessions produce what I09's
   large scenes need.
   - Replace the blanket block with that exact list, justified with file lines. Add tests: I09 is blocked when one of
     those sessions stops, and runs when an unrelated A12 session stops.
   - If I09 truly needs all of A12, keep the block and say why.
   - Choose an order that lets I09 run as soon as its true prerequisites have passed, keeping every segment and every
     whole row.
5. **Window:** first start 2026-12-02 09:00; last start 2026-12-04 09:00, exclusive; input deadline 09:13; stop 09:15.
   Every minute inside is allowed, in every guard and cutoff, keeping each file's line endings. The run will wait for
   round 16's seal before any Java.
6. **Show** the order and its estimate against the window with the runner's dry check, without Java.
7. **Check** at idle priority:
   - the dry validator, with the command check: zero rejected commands;
   - the 364 operator tests;
   - round 16's suites, as W568 ran them;
   - W567's observer tests;
   - your tests;
   - the three dry checks;
   - the 246 harness tests.
8. **Inventory and record.** Write `w569/delivery-inputs.json` listing every file, and every changed file with its
   reason.
   - In the record, cover the imports, the A12 corrections, I09's dependency with its evidence, and the order with its
     estimate.
   - Also give the commands you ran and the `Summary:` line of `python -B scripts/validate_repository.py`, which must
     show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside any other round folder (round 16 is read only), the other authoring folders, the planning,
  analysis or judgment packages. Never touch W543's files or processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
