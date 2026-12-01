# TASK W580: run round 19 from 10:00 on 2026-12-03 from W579's inputs

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w580` that Root creates there from W579's commit `23a6d6dc2`. Round 19's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W580-PHASE2-ROUND19-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decisions R848, R850 and R851 (QUEUE rows W579 and W580), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W577](TASK-W577-PHASE2-ROUND18-RUN.md) applies, except where this task changes it |
| Sources | W579's record on your branch, [W571](records/W571.md), [W578](records/W578.md) and round 19 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w579/round-19/`, identified by the compressed full inventory `w579b/delivery-inputs.json.gz` (SHA-256 `ac1e0a7ad6a6319e6f6d448ff73d374312021d683ef4097f4a0b1a89ab31f5b7`), which `w579b/inventory.py verify` checks; read the runbook and the notes in `w579/` and `w579b/` before starting |
| Outputs | Outside Git: the round's evidence in `round-19/`, with your notes in `round-19/w580/`, sealed at the end with `round-19/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W580.md` |
| Window | Segments start from **10:00 on 2026-12-03** and not at or after 10:00 on 2026-12-06. The input deadline is 10:13 on 2026-12-06; stop everything by 10:15 |

## What is different from W577

- **The package is W579's.** The order is the smoke, then J14, I06 and I08, each as a whole row, conservatively
  projected at 3,147 minutes. It carries every fix of round 18, including the target readbacks and their lint.
- **Settings.** J14's, I06's and I08's disclosed settings apply only in their fresh named copies (R834, R847). Never
  change a setting anywhere else.
- **Session limit.** `j14-w579-s0` and `j14-w579-s17` have nominal estimates of 39 and 85 minutes and conservative
  forecasts above the unchanged 6,600-second session limit (R850, R851). If a session reaches the limit, it stops like
  any other failure under R713. Never raise the limit or shorten a session.
- **Round 18 runs before you.** W577 runs round 18 on this machine until about 12:00 on 2026-12-03 and then seals it.
  Before any Java, wait until no Java runs, the heavy-JVM lock is absent and `round-18/SHA256SUMS.txt` exists. Check
  every minute for up to 180 minutes, then stop and report. Never touch round 18 or W577's processes.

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
2. **Run the smoke** alone. If it is before 10:00 on 2026-12-03, wait and run the same command once more. Then wait for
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
