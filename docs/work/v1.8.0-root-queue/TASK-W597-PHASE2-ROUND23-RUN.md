# TASK W597: run round 23 from W596's inputs

Root: Claude. Date: 2026-12-03. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w597` that Root creates there from the shared commit named in QUEUE row W597. It contains W590's client fix. Round 23's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W597-PHASE2-ROUND23-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decision R901 (QUEUE row W597), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W595](TASK-W595-PHASE2-ROUND22-RUN.md) applies, except where this task changes it |
| Sources | The record of [W596](records/W596.md); round 23 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w596/round-23/`, identified by `w596/delivery-inputs.json` (SHA-256 `f3784122c17094e75e4ffa47100d4ce94198637367a560039e204c68e1908cca`). Read the runbook `round-23/w596/OPERATOR-RUNBOOK.md` before starting |
| Outputs | Outside Git: the round's evidence in `round-23/`, with your notes in `round-23/w597/`, sealed at the end with `round-23/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W597.md` |
| Window | As prepared: segments start from 12:00 on 2026-12-02 and not at or after 00:00 on 2026-12-16. Do not change the window |

## What is different from W595

- **The package.** The order is the smoke, then J14, I06 and I08, each as a whole row, conservatively 3,147 minutes,
  with W594's corrections to the generated loaded-chunk checks and to I06's support check.
- **Predecessor.** Round 22 is sealed (`phase2/authoring-w593/round-22/SHA256SUMS.txt`). Before any Java, check that
  no Java runs, the heavy-JVM lock is absent and that seal exists. Never touch another round.
- **No input changes.** Root's checks found every selected session admitted, no genuine pair, and the dependency
  inventories as round 21 ran them. Change no input before Java.
- **Standing stopped-row authority from the start**, exactly as TASK W595 gives it: dispose each stop yourself and
  continue without waiting for Root.

## What to do

1. **Before Java:** verify every file of `round-23/` against `w596/delivery-inputs.json`; check the JAR hash, the
   fixture seals, free space above 10 GB on C and on D, and the machine as above; run W596's prescribed checks and the
   256 harness tests. If any check fails, stop before Java without sealing and report.
2. **Run the smoke** alone. Then wait for Root's qualification, checking every five minutes for up to 90 minutes, or
   end the round with `QUALIFICATION_ABSENT`.
3. **Run the rest** with a new tag as the runbook says.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 23.

## Rules

- Everything in TASK W595's rules applies: no test deleted or assertion loosened, no change under `src/`,
  `scripts/campaign_client/` or `scripts/campaign_observe/`, no qualification file, sleeps of at most 30 minutes, no
  seal without a native session, the refused-removal rule, Python only as `python -B`, and no push.
- The last line of your answer is the path of the record.

## R904 follow-up

You stopped before Java because the prescribed diagnostic tools regenerated `w575/target-lint.json` before you had
preserved its delivered bytes. That file is a diagnostic report the checks regenerate, not a gameplay input. Its
delivered identity is recorded in W596's inventory (SHA-256
`9d5c9ccd4fda34a0d9f98061f050a47a4d7f5cfaf7848538893f4b8aa0e980ef`), and no sealed round holds those exact bytes.
Root decides:

1. Record in `round-23/w597/r904-correction.json` the delivered hash from W596's inventory, the regenerated hash, the
   reason (regenerated diagnostic report, original bytes not preserved by the run worker) and this decision. Keep the
   regenerated report. Change nothing else.
2. Rerun your input recheck with that record as the accepted explanation for this one file. If any other delivered
   member differs without preserved original bytes, stop before Java without sealing and report.
3. Then run the smoke, wait for Root's qualification and run the rest exactly as the sections above say.
