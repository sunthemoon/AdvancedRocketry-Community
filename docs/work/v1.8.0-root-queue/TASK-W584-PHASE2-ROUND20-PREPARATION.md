# TASK W584: prepare round 20 from round 18's sealed inputs, without starting the game

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w584` that Root created there from the shared commit named in QUEUE row W584. Bind round 20's tools to this path |
| Decision | Root decision R866 (QUEUE row W584), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W575](TASK-W575-PHASE2-ROUND18-PREPARATION.md) applies, except where this task changes it. Run at idle priority and open no window: round 19 runs on this machine during your task |
| Sources | Round 18, sealed under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w575/round-18/` by `SHA256SUMS.txt` (SHA-256 `90c361e9de6eb299da347f67c806c34c70b46c3d338cb11827e077ec9394a664`). Use only the members `w575/delivery-inputs.json` lists, verified against that seal; `w577/r857-correction.json` and `w577/r859-correction.json` record the members that differ. Never use its session folders. Also: `phase2/analysis-w583/` (sealed, `a64848460b57e9bde704beedafa13e0f4812f5bae671d1782fd6e643ebad8876`) with its `corrected/` requests; `phase2/authoring-w581/` and `phase2/authoring-w582/`, each through its inventory and `INTEGRATION.md`; round 17's sealed evidence under `phase2/authoring-w569/round-17/` (read only) for what A12 and I09 left unstarted; the records of [W575](records/W575.md), [W570](records/W570.md), [W581](records/W581.md), [W582](records/W582.md), W577 (branch `codex/v1.8.0-w577`) and W583 (branch `codex/v1.8.0-w583`) |
| Outputs | Outside Git: round 20 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w584/round-20/`, with your notes in `round-20/w584/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W584.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **14:00** local time on 2026-12-02 |

## Why

Round 18 ran only its smoke: J19, first in its order, needs genuine A/B-pair inputs that do not exist (F-W577-02), and
that pre-session refusal ended the round (R863). Round 17 stopped A12 and I09 on two causes that W583 proved lie in
the request inputs (R865). W581 and W582 authored I07's lighting and G06's remaining steps. Round 20 runs all of that
after round 19.

## What to do

1. **Build round 20 from round 18's sealed inputs**, as W575 built round 18.
   - Use fresh labels and keep the originals as aliases.
   - Rebind the gates to `round-20/baseline-qualification.json` with its own smoke proof, and bind the tools to this
     worktree.
   - Keep every fix round 18 carries: W562's smoke flags, W567's observer, the target readbacks with their lint, the
     F-W570-01 console path and the multi-day window method, each with its tests.
2. **Rows**, each as a whole row:
   - round 18's A13, B06, I04, A02 and E01, with W583's eleven corrected I04 requests in place of their originals;
   - A12's sessions that round 17 stopped or left unstarted (`s47`, `s50` to `s53` and `s56`), with W583's corrected
     boards and every in-round prerequisite they need;
   - I09's `s80` to `s86`, with W583's corrected inputs and every in-round prerequisite they need;
   - G06 as W582's `INTEGRATION.md` composes it, with W581's G06 step 5 expiry sessions;
   - I07 steps 8 and 9 as W581's `INTEGRATION.md` names them.
   Every click after a teleport in the new rows must pass round 18's target lint. Add any missing target readback the
   same way W575 did. Leave J19 out.
3. **Admission:** no session in the order may need a genuine pair (`requires_real_pair`, or a label that
   `pair_integration.required` accepts). Prove it with a check in your tests. If any row needs one, leave it out and
   say so.
4. **Window:** first start 2026-12-02 12:00; last start 2026-12-09 00:00, exclusive; input deadline 00:13; stop 00:15.
   Every minute inside is allowed, in every guard and cutoff, keeping each file's line endings. Before any Java, the
   run waits for round 19's seal, `round-19/SHA256SUMS.txt`.
5. **Order:** the smoke, then A13, B06, I04, A02, E01, G06, I07, A12 and I09. Show the estimate against the window with
   the runner's dry check, without Java. If it does not fit, say so and propose a split; never shorten a row.
6. **Runbook:** write `round-20/w584/OPERATOR-RUNBOOK.md` with the exact entry commands, tags, selectors, the stopped-row
   procedure and the checks a run worker repeats, in the style of `round-17/w569/OPERATOR-RUNBOOK.md`.
7. **Check** at idle priority:
   - the dry validator, with the command check and the target lint: zero rejections;
   - the 364 operator tests;
   - round 18's suites as W575 and W577 ran them;
   - W581's, W582's and W583's tests;
   - your tests;
   - the three dry checks;
   - the 246 harness tests.
8. **Inventory and record.**
   - Write `w584/delivery-inputs.json` listing every file, and every changed file with its reason. Keep the package
     below 100 MiB, and remove your own temporary copies before you finish. If a removal is refused, try a plain
     `python -B` script once, then record it.
   - In the record, cover the imports, the corrections, the admission check, the order with its estimate and the
     commands you ran.
   - Also give the `Summary:` line of `python -B scripts/validate_repository.py`, which must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside any other round folder, the other authoring folders, the planning, analysis or judgment packages.
  Never touch round 19, its worker's processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
