# TASK W580: run round 19 from 04:00 on 2026-12-02 from W579's inputs

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w580` that Root creates there from W579's commit `23a6d6dc2`. Round 19's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W580-PHASE2-ROUND19-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decisions R848, R850, R851, R857 and R864 (QUEUE rows W579 and W580), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W577](TASK-W577-PHASE2-ROUND18-RUN.md) applies, except where this task changes it |
| Sources | W579's record on your branch, [W571](records/W571.md), [W578](records/W578.md) and round 19 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w579/round-19/`, identified by the compressed full inventory `w579b/delivery-inputs.json.gz` (SHA-256 `ac1e0a7ad6a6319e6f6d448ff73d374312021d683ef4097f4a0b1a89ab31f5b7`), which `w579b/inventory.py verify` checks; read W579's record and the READMEs in `w579/` and `w579b/` before starting. W579 wrote no runbook, as F-W577-01 found for W575. For the procedure, read round 17's runbook `phase2/authoring-w569/round-17/w569/OPERATOR-RUNBOOK.md` (read only) and adapt only the round paths, labels and window. Where it differs from W579's record or this task, W579's record and this task win |
| Outputs | Outside Git: the round's evidence in `round-19/`, with your notes in `round-19/w580/`, sealed at the end with `round-19/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W580.md` |
| Window | Segments start from **04:00 on 2026-12-02** (R864; W579 prepared 10:00 on 2026-12-03) and not at or after 10:00 on 2026-12-06. The input deadline is 10:13 on 2026-12-06; stop everything by 10:15 |

## What is different from W577

- **The package is W579's.** The order is the smoke, then J14, I06 and I08, each as a whole row, conservatively
  projected at 3,147 minutes. It carries every fix of round 18, including the target readbacks and their lint.
- **Settings.** J14's, I06's and I08's disclosed settings apply only in their fresh named copies (R834, R847). Never
  change a setting anywhere else.
- **Session limit.** `j14-w579-s0` and `j14-w579-s17` have nominal estimates of 39 and 85 minutes and conservative
  forecasts above the unchanged 6,600-second session limit (R850, R851). If a session reaches the limit, it stops like
  any other failure under R713. Never raise the limit or shorten a session.
- **Round 18 is sealed.** W577 sealed round 18 at 03:10 on 2026-12-02 (manifest SHA-256 `90c361e9...`) after J19
  failed admission for want of genuine A/B-pair inputs (F-W577-02). None of your rows needs a pair. Before any Java,
  still check that no Java runs, the heavy-JVM lock is absent and `round-18/SHA256SUMS.txt` exists. Check every minute
  for up to 180 minutes, then stop and report. Never touch round 18.

## What to do

1. **Before Java:**
   - Verify every file of `round-19/` with `w579b/inventory.py verify`.
   - Check the JAR hash and the fixture seals, free space above 10 GB on C and on D, and the machine as above.
   - Run W579's prescribed checks, as its record lists them after the window extension. W579 got exactly these
     results. If you need a temporary copy, make it under `round-19/w580/tmp/`, remove it before sealing and never
     seal it.
   - **Then apply F-W570-01's fix (R857).** In `round-19/tools/w491_capture.py` line 93, the midnight fallback
     reads `run / 'client-ArceTester1-console.log'`, but each session writes that console under `evidence/`.
     Round 17 stopped A12 on it at 00:02 on 2026-12-02. Change only that path to
     `run / 'evidence/client-ArceTester1-console.log'`, keeping the file's CRLF line endings. Keep the original as
     `round-19/w580/r857-originals/w491_capture.py` and record both SHA-256 values in
     `round-19/w580/r857-correction.json`. Round 17's corrected copy is `round-17/tools/w491_capture.py`. Then
     rerun W579's harness tests. This is Root's correction before the round, not one of any row's R713 corrections.
   - **Then move the first start to 04:00 on 2026-12-02 (R864).** As W577 did for round 18 under R859, change only:
     - `tools/night_window.py`: `FIRST` only, to `datetime(2026, 12, 2, 4, 0)`. `LAST`, `INPUT_DEADLINE` and `STOP`
       stay;
     - `tools/run_rows.py`: its synthetic admitted dry-check example only (line 80), to `FIRST` plus five minutes;
     - `w579b/tests/test_w579.py` (line 70) and `w579b/window_contract.py` (line 12): the `FIRST` value only, keeping
       every test and the `LAST` value;
     - `w579b/README.md`: the first start only;
     - then regenerate the dry-check diagnostics with their own commands.
     Leave the superseded copies under `w579/` and `w579b/before/` unchanged. Keep each file's line endings. Keep the
     originals under `round-19/w580/r864-originals/` and record every before and after SHA-256 in
     `round-19/w580/r864-correction.json`. Then rerun W579's prescribed checks. This is Root's correction before the
     round, not one of any row's R713 corrections.
2. **Run the smoke** alone. If it is before 04:00 on 2026-12-02, wait and run the same command once more. Then wait for
   Root's qualification, checking every five minutes for up to 90 minutes, or end the round with
   `QUALIFICATION_ABSENT`.
3. **Run the rest** with a new tag, applying the stopped-row procedure, one retry per pre-join timeout and recording
   each focus refusal's holder.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 19. Record every disposition, accepted
   refusal, blocked row, observer receipt, failed target readback and session that reached the limit.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- While your round runs, sleep at most 30 minutes at a time, so that a stopped row is handled within half an hour (R856).
- Do not edit any other round folder, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.

## R867 follow-up: round 19b

You stopped round 19 before Java on three gaps in R864's scope (F-W580-01 to F-W580-03) and sealed it. Root accepts
your record. Round 19 stays sealed; never change it. Build and run **round 19b** instead:

1. **Build** `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w580/round-19b/` from round 19's
   sealed inputs: only the members `w579b/delivery-inputs.json.gz` lists, verified against `round-19/SHA256SUMS.txt`,
   with the R857 and R864 bytes your correction records name. Never copy a session folder or your notes. Rebind the
   gates to `round-19b/baseline-qualification.json` with its own smoke proof and every round path to `round-19b/`,
   as W579 rebound round 18 to round 19. Keep the tools bound to `D:/GitHub/arce-v180-w510`. Write your notes in
   `round-19b/w580/`.
2. **Complete R864's scope (R867)**, changing nothing else:
   - F-W580-01: in `w579b/tests/test_w579.py`, update only the pinned `owned_client` source to the R857 source; the
     console path is its only changed constant;
   - F-W580-02: in `w579b/window_contract.py`, derive every minute count from the actual interval, 6,120 minutes from
     04:00 on 2026-12-02 to 10:00 on 2026-12-06, keeping every assertion;
   - F-W580-03: in `w563/tools/night_window.py`, set `FIRST` to `datetime(2026, 12, 2, 4, 0)`, as in the main copy.
   Keep each file's line endings. Keep the originals under `round-19b/w580/r867-originals/` and record every before
   and after SHA-256 in `round-19b/w580/r867-correction.json`.
3. **Admission:** check that no session in the order needs a genuine pair, and that round 18's seal still satisfies
   the predecessor check. Also confirm that no Java runs and the heavy-JVM lock is absent.
4. **Check, then run** exactly as the sections above say for round 19: every prescribed check with zero failures,
   the smoke, Root's qualification of `round-19b/baseline-qualification.json`, then J14, I06 and I08. Seal
   `round-19b/SHA256SUMS.txt` at the end.
5. **Size:** keep the copied inputs below 100 MiB. Native evidence may take the round folder above it; record the
   total and the manifest's SHA-256. Round folders are external evidence (AGENTS.md section 9).
6. **Record:** append the round 19b work to your record and commit it on your branch.
