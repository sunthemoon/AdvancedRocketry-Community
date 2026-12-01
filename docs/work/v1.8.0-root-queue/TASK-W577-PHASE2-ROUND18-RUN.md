# TASK W577: run round 18 from 02:00 on 2026-12-02 from W575's inputs

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w577` that Root creates there from W575's commit `8bd4f5b8f`. Round 18's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W577-PHASE2-ROUND18-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decisions R839, R844, R845, R857 and R859 (QUEUE rows W575 and W577), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W570](TASK-W570-PHASE2-ROUND17-RUN.md) applies, except where this task changes it |
| Sources | W575's record on your branch, [W573](records/W573.md), [W566](records/W566.md), [W567](records/W567.md) and round 18 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w575/round-18/`, identified by `w575/delivery-inputs.json` as Root regenerated it after removing W575's temporary copies (SHA-256 `e20af8145df159a922e0d80cd3f1f653e931569fef6e5428eded63d59f5b1c05`, 9,412 files); read W575's record and the notes in `w575/` before starting. W575 wrote no runbook (F-W577-01, R860). For the procedure, read round 17's runbook `phase2/authoring-w569/round-17/w569/OPERATOR-RUNBOOK.md` (read only) and adapt only the round paths, labels and window. Where it differs from W575's record or this task, W575's record and this task win |
| Outputs | Outside Git: the round's evidence in `round-18/`, with your notes in `round-18/w577/`, sealed at the end with `round-18/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W577.md` |
| Window | Segments start from **02:00 on 2026-12-02** (R859; W575 prepared 07:00) and not at or after 07:00 on 2026-12-04. The input deadline is 07:13 on 2026-12-04; stop everything by 07:15 |

## What is different from W570

- **The package is W575's.** The order is the smoke, then J19, A13, B06, I04, A02 and E01, each as a whole row,
  projected at 1,722 minutes. It carries W562's corrected smoke flags, W567's observer and W573's corrections.
- **Targets before clicks (R844).** Before each click after a teleport, a read-only readback proves the target exists and
  two readbacks record position and rotation. A failed target readback sends no click and fails that request like any
  other failure under R713. Never change a pose, hand, wait or guard to get past it.
- **A02's loader hold** is 7.55 seconds, computed from C6's own break time. F-W573-01 stays a finding; never add a mining
  tag or change C6.
- **Round 17 is sealed.** W570 sealed round 17 at 01:32 on 2026-12-02 (manifest SHA-256 `b4b85308...`). Before any
  Java, still check that no Java runs, the heavy-JVM lock is absent and `round-17/SHA256SUMS.txt` exists. Check every
  minute for up to 180 minutes, then stop and report. Never touch round 17.

## What to do

1. **Before Java:**
   - Verify every file of `round-18/` against `w575/delivery-inputs.json`.
   - Check the JAR hash and the fixture seals, free space above 10 GB on C and on D, and the machine as above.
   - Run W575's prescribed checks: the dry validator with the command check and the target lint (zero rejections), the
     suites W575 lists including its 82 tests, W562's contract tests and W567's observer tests, the three dry checks
     and the 246 harness tests. W575 got exactly these results. If you need a temporary copy, make it under
     `round-18/w577/tmp/`, remove it before sealing and never seal it.
   - **Then apply F-W570-01's fix (R857).** In `round-18/tools/w491_capture.py` line 93, the midnight fallback
     reads `run / 'client-ArceTester1-console.log'`, but each session writes that console under `evidence/`.
     Round 17 stopped A12 on it at 00:02 on 2026-12-02. Change only that path to
     `run / 'evidence/client-ArceTester1-console.log'`, keeping the file's CRLF line endings. Keep the original as
     `round-18/w577/r857-originals/w491_capture.py` and record both SHA-256 values in
     `round-18/w577/r857-correction.json`. Round 17's corrected copy is `round-17/tools/w491_capture.py`. Then
     rerun the 246 harness tests. This is Root's correction before the round, not one of any row's R713 corrections.
   - **Then move the first start to 02:00 (R859).** Mirror [W574](records/W574.md)'s first-start change in round
     18's counterparts, and change nothing else:
     - `tools/night_window.py`: `FIRST` only, to `datetime(2026, 12, 2, 2, 0)`. `LAST`, `INPUT_DEADLINE` and `STOP`
       stay;
     - `tools/run_rows.py`: its synthetic admitted dry-check example only (line 80), to `FIRST` plus five minutes;
     - `tools/run-order.json`: the documented first start only;
     - `w575/tests/test_w575.py`: the `FIRST` assertion only (line 214), keeping every test;
     - then regenerate the dry-check diagnostics with their own commands.
     Keep each file's line endings. Keep the originals under `round-18/w577/r859-originals/` and record every before
     and after SHA-256 in `round-18/w577/r859-correction.json`. Then rerun W575's prescribed checks. This is Root's
     correction before the round, not one of any row's R713 corrections.
2. **Run the smoke** alone. If it is before 02:00 on 2026-12-02, wait and run the same command once more. Then wait for
   Root's qualification, checking every five minutes for up to 90 minutes, or end the round with
   `QUALIFICATION_ABSENT`.
3. **Run the rest** with a new tag, applying the stopped-row procedure, one retry per pre-join timeout and recording
   each focus refusal's holder.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 18. Record every disposition, accepted
   refusal, blocked row, observer receipt and failed target readback.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- If a removal of your own temporary copy is refused, try a plain `python -B` script once. If that is refused too,
  record the target with its file count and bytes, and stop before sealing; Root removes it and resumes you (R860).
- While your round runs, sleep at most 30 minutes at a time, so that a stopped row is handled within half an hour (R856).
- Do not edit any other round folder, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
