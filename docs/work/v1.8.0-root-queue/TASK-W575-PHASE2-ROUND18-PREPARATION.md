# TASK W575: prepare round 18 with round 16's and round 13's rows and W573's corrections, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w575` that Root created there from the shared commit named in QUEUE row W575. Bind round 18's tools to this path |
| Decision | Root decision R839 (QUEUE row W575), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W569](TASK-W569-PHASE2-ROUND17-PREPARATION.md) applies, except where this task changes it. Run at idle priority and open no window: round 17 runs on this machine during your task |
| Sources | Sealed round 16 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w561/round-16/`, which carries W567's observer, the multi-day window method and W562's corrected smoke flags; sealed round 13 under `phase2/authoring-w542/round-13/` for I04's, A02's and E01's rows. Verify everything you read against each round's `SHA256SUMS.txt` and copy inputs only, never session folders. Also use the packages `phase2/analysis-w573/` (corrections and proposals) and `phase2/authoring-w563/` (A02 steps 20 and 21), each through its inventory or seal. Records: [W543](records/W543.md), W562 (on branch `codex/v1.8.0-w562`), [W563](records/W563.md), [W567](records/W567.md), [W569](records/W569.md) and W573 (on branch `codex/v1.8.0-w573`) |
| Outputs | Outside Git: round 18 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w575/round-18/`, with your notes in `round-18/w575/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W575.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **17:00** local time on 2026-12-01 |

## Why

Round 16's J19, A13 and B06 never ran, because Root could not qualify its smoke in time. Round 13 stopped I04, A02 and E01
early, and W573 traced each stop to round 13's own inputs (R838). Round 18 runs all six rows after round 17.

## What to do

1. **Build round 18 from round 16's inputs**, as W569 built round 17: fresh labels with the originals as aliases, gates
   rebound to `round-18/baseline-qualification.json` with its own smoke proof, and tools bound to this worktree. Keep
   every fix round 16 carries, including W562's corrected smoke flags with its four contract tests and W567's observer.
2. **Import round 13's I04, A02 and E01 rows** with their packages, W557's command fixes and W558's rollover correction,
   exactly as round 13 used them. Then apply W573's corrections, each with a test that fails without it:
   - **I04:** operation 29 of `i04-w542-s1-s04-w486-direct-fluid-electrolyzing-input` expects no open screen.
   - **A02:** remove the staging teleport before step 9's restart readback.
   - **A02:** add W563's steps 20 and 21 as its `INTEGRATION.md` says.
   - **E01:** place the crafting table, as A02 does. Match the Earth line in E01's three known-bodies requests, so the
     harness's first-match rule cannot return another system.
3. **A02's loader pickup.** C6's fuel loader is not pickaxe-mineable (finding candidate F-W573-01). Compute C6's actual
   break time for the loader with the authored tool from C6's block properties and vanilla's formula, with source lines.
   Set the hold to that time and keep the loader-absence readback unchanged. Record that this follows C6's present
   behavior and does not fix or hide the finding.
4. **Targets before clicks (W573's proposal).** Before every click that follows a teleport, add one read-only readback
   proving that the target block or entity exists at the clicked place.
   - Add a lint rule to the dry checks that rejects such a click without its readback.
   - The click is still sent once. Keep every guard, attempt count and timeout.
   - Add a position and rotation readback before those clicks, as diagnostics only.
5. **Window:** first start 2026-12-02 07:00; last start 2026-12-04 07:00, exclusive; input deadline 07:13; stop 07:15.
   Every minute inside is allowed, in every guard and cutoff, keeping each file's line endings. Before any Java, the
   run waits for round 17's seal.
6. **Order:** the smoke, then J19, A13, B06, I04, A02 and E01, each as a whole row. Show the estimate against the window
   with the runner's dry check, without Java.
7. **Check** at idle priority:
   - the dry validator, with the command check and the new lint rule: zero rejections;
   - the 364 operator tests;
   - round 16's and round 13's suites as their last workers ran them;
   - W562's contract tests and W567's observer tests;
   - your tests;
   - the three dry checks;
   - the 246 harness tests.
8. **Inventory and record.**
   - Write `w575/delivery-inputs.json` listing every file, and every changed file with its reason. Keep the package
     below 100 MiB, and remove your own temporary copies before you finish; if a removal is refused, record it.
   - In the record, cover the imports, each correction with its test, the loader hold with its source lines, the lint
     rule, and the order with its estimate.
   - Also give the commands you ran and the `Summary:` line of `python -B scripts/validate_repository.py`, which must
     show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside any other round folder, the other authoring folders, the planning, analysis or judgment packages.
  Never touch round 17 or its worker's processes, or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
