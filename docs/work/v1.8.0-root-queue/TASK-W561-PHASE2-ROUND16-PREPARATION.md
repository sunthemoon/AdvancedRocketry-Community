# TASK W561: prepare round 16 with J19 and the corrected A13 and B06, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w561` that Root created there from the shared commit named in QUEUE row W561. Bind round 16's tools to this path |
| Decision | Root decision R810 (QUEUE row W561), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W551](TASK-W551-PHASE2-ROUND15-PREPARATION.md) applies, except where this task changes it. Run at idle priority and open no window: W553 runs round 15 now |
| Sources | Round 15's inputs under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w551/round-15/`, only through `w551/delivery-inputs.json` (SHA-256 `319e9bfef6ff9acc4d06128b79c6cabcfe673e5e4b129ebe3995f067bcbc63b7`), never its session folders; round 13's inputs under `phase2/authoring-w542/round-13/` through `w558/delivery-inputs.json` (SHA-256 `8541ffe10d5ee2f245a59639671320152e5b3706e26a8fba1672b9d5cd24a2c9`) for W557's command check and W558's rollover correction; W556's package `phase2/authoring-w556/` (corrected A13 and B06) and W560's package `phase2/authoring-w560/` (J19), each through its `delivery-inputs.json` and `INTEGRATION.md`; the records of W551, [W556](records/W556.md), W557, W558 and W560 (W560's on branch `codex/v1.8.0-w560`) |
| Outputs | Outside Git: round 16 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w561/round-16/`, with your notes in `round-16/w561/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W561.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **06:30** local time on 2026-12-01 |

## Why

Round 13 runs from 22:00 on 2026-12-01 until about 14:00 on 2026-12-02. Round 16 follows it, with J19 complete
(W560) and the corrected A13 and B06 (W556). It must carry every fix found this week (R810):
- round 15's continue rule with the provable snapshot-refusal exception;
- W557's offline command check in the dry checks;
- W558's midnight-rollover identity correction.

## What to do

1. **Verify first.** Check every file you copy against its inventory.
2. **Build round 16** from round 15's inputs, as W551 built round 15:
   - Fresh labels with the original labels kept as aliases.
   - Gates rebound to `round-16/baseline-qualification.json` with its own smoke proof. Never create that file.
   - The tools bound to this worktree.
3. **Carry the fixes.** Port W557's command check into round 16's dry checks and W558's rollover correction into
   `w491_capture.py`, each with its tests. Keep round 15's continue rule and refusal exception, with dispositions in
   `w561/row-dispositions/`.
4. **Import the rows** exactly as their `INTEGRATION.md` files name them:
   - W556's corrected A13 and B06, replacing round 15's.
   - W560's J19, with F-W560-UNLOAD's source-finding leaf excluded from native requests. Root's disposition R810:
     J19 step 3 is judged on its four reachable pauses, and the sustained UNLOADED case is recorded as unreachable on
     C6.
5. **Window:** first start 2026-12-02 14:30; last start 2026-12-03 14:30, exclusive; deadline 14:43; stop 14:45. Every
   minute inside it is allowed. Set it in both guards, keeping CRLF.
6. **Order:** the smoke, then J19, A13 and B06, each as a whole row. Show the estimate against the window with the
   runner's dry check, without Java.
7. **Check** at idle priority:
   - the dry validator, with the command check: zero rejected commands;
   - the 364 operator tests;
   - round 15's, W556's, W557's, W558's and W560's tests;
   - the three dry checks;
   - the 246 harness tests.
8. **Inventory and record.** Write `w561/delivery-inputs.json`, listing every changed file with its reason. Record
   the imports, the ported fixes, the order with its estimate, the commands you ran and `python -B
   scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside rounds 01 to 15, the other authoring folders, the planning, analysis or judgment packages. Never
  touch W553's files, processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
