# TASK W595: run round 22 from W593's inputs

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w595` that Root creates there from the shared commit named in QUEUE row W595. It contains W590's client fix. Round 22's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W595-PHASE2-ROUND22-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decision R896 (QUEUE row W595), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W585](TASK-W585-PHASE2-ROUND20-RUN.md) applies, except its first-start change and where this task changes it |
| Sources | W593's record (`docs/work/v1.8.0-root-queue/records/W593.md` on branch `codex/v1.8.0-w593`, commit `0c0c046f7`); round 22 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w593/round-22/`, identified by `w593/delivery-inputs.json` (SHA-256 `dbd103d6be822a50d9ecb70fd8b09e472ddef4372723c5de1d242ff9b9f4b7fc`). Read the runbook `round-22/w593/OPERATOR-RUNBOOK.md` before starting |
| Outputs | Outside Git: the round's evidence in `round-22/`, with your notes in `round-22/w595/`, sealed at the end with `round-22/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W595.md` |
| Window | As prepared: segments start from 12:00 on 2026-12-02 and not at or after 00:00 on 2026-12-14. Do not change the window |

## What is different from W585

- **The package.** The order is the smoke; A13, B06, I04, A02, E01, G06 and I07; I09's twelve A12 baseline
  prerequisites; I09; then A12's eight flight sessions. It carries W587's, W588's and W589's corrections and runs with
  W590's client (256 harness tests).
- **Predecessor.** Round 21 is sealed (`phase2/authoring-w586/round-21/SHA256SUMS.txt`). Before any Java, check that
  no Java runs, the heavy-JVM lock is absent and that seal exists. Never touch another round.
- **No input changes.** Root's checks found every selected session admitted, no genuine pair, and all three dependency
  inventories byte-identical to their pins. Change no input before Java.
- **Standing stopped-row authority (R891 from the start).** At every stop, apply the stopped-row procedure yourself:
  one retry per pre-join timeout, a correction only where the procedure already allows it, otherwise the row's final
  disposition, then continue with the next row without waiting for Root. This replaces any wait for Root review in the
  runbook. Root may later send corrections for stops of the shape that round 21 hit (a `w481-loaded` guard for a
  dimension the player has left); until then, dispose those like any other stop.
- **No seal without a native session.** If the round stops before any native session runs, leave it unsealed and
  report.

## What to do

1. **Before Java:** verify every file of `round-22/` against `w593/delivery-inputs.json`; check the JAR hash, the
   fixture seals, free space above 10 GB on C and on D, and the machine as above; run W593's prescribed checks and the
   256 harness tests. If any check fails, stop before Java without sealing and report.
2. **Run the smoke** alone. Then wait for Root's qualification, checking every five minutes for up to 90 minutes, or
   end the round with `QUALIFICATION_ABSENT`.
3. **Run the rest** with a new tag as the runbook says.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 22. Record every disposition,
   accepted refusal, observer receipt, failed target readback and session that reached the limit.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- While your round runs, sleep at most 30 minutes at a time.
- If a removal of your own temporary copy is refused, try a plain `python -B` script once. If that is refused too,
  record the target with its file count and bytes, and stop before sealing; Root removes it and resumes you.
- Do not edit any other round folder, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
