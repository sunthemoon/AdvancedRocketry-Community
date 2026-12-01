# TASK W579: prepare round 19 with J14, I06 and I08, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w579` that Root created there from the shared commit named in QUEUE row W579. Bind round 19's tools to this path |
| Decision | Root decision R848 (QUEUE row W579), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W575](TASK-W575-PHASE2-ROUND18-PREPARATION.md) applies, except where this task changes it. Run at idle priority and open no window: round 17 runs on this machine during your task |
| Sources | Round 18's inputs under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w575/round-18/`, only through `w575/delivery-inputs.json` (SHA-256 `e20af8145df159a922e0d80cd3f1f653e931569fef6e5428eded63d59f5b1c05`), never its session folders; the packages `phase2/authoring-w571/` (J14) and `phase2/authoring-w578/` (I06 and I08), each through its inventory and `INTEGRATION.md`; the records of [W571](records/W571.md), [W575](records/W575.md) and W578 (on branch `codex/v1.8.0-w578`) |
| Outputs | Outside Git: round 19 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w579/round-19/`, with your notes in `round-19/w579/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W579.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **23:00** local time on 2026-12-01 |

## Why

Round 18 runs from about 08:30 on 2026-12-02 until about 11:45 on 2026-12-03. W571 authored J14, and W578 authored I06
step 2 and I08 steps 1 to 3 (R834, R847). Round 19 follows round 18 with those three rows.

## What to do

1. **Build round 19 from round 18's inputs**, as W575 built round 18.
   - Use fresh labels and keep the originals as aliases.
   - Rebind the gates to `round-19/baseline-qualification.json` with its own smoke proof, and bind the tools to this
     worktree.
   - Keep every fix round 18 carries: W562's smoke flags, W567's observer, the target readbacks with their lint, and
     the multi-day window method, each with its tests.
2. **Import the rows** exactly as the two `INTEGRATION.md` files name them:
   - W571's J14, with its disclosed settings in fresh named copies only;
   - W578's I06 and I08, with their disclosed settings likewise.
   Every click after a teleport in the imported rows must pass round 18's target lint. Add any missing target readback
   the same way W575 did.
3. **Window:** first start 2026-12-03 10:00; last start 2026-12-05 10:00, exclusive; input deadline 10:13; stop 10:15.
   Every minute inside is allowed, in every guard and cutoff, keeping each file's line endings. Before any Java, the
   run waits for round 18's seal.
4. **Order:** the smoke, then J14, I06 and I08, each as a whole row. Show the estimate against the window with the
   runner's dry check, without Java. If the estimate does not fit, say so and propose a split; never shorten a row.
5. **Check** at idle priority:
   - the dry validator, with the command check and the target lint: zero rejections;
   - the 364 operator tests;
   - round 18's suites as W575 ran them;
   - W571's and W578's tests;
   - your tests;
   - the three dry checks;
   - the 246 harness tests.
6. **Inventory and record.**
   - Write `w579/delivery-inputs.json` listing every file, and every changed file with its reason. Keep the package
     below 100 MiB, and remove your own temporary copies before you finish; if a removal is refused, record it.
   - In the record, cover the imports, the settings, the order with its estimate and the commands you ran.
   - Also give the `Summary:` line of `python -B scripts/validate_repository.py`, which must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside any other round folder, the other authoring folders, the planning, analysis or judgment packages.
  Never touch round 17, round 18 or their workers' processes, or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
