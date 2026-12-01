# TASK W585: run round 20 from 05:30 on 2026-12-02 from W584's inputs

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w585` that Root creates there from W584's commit `5a98b412b`. Round 20's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W585-PHASE2-ROUND20-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decision R870 (QUEUE row W585), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W570](TASK-W570-PHASE2-ROUND17-RUN.md) applies, except where this task changes it |
| Sources | W584's record on your branch; W583's record (shared branch, `docs/work/v1.8.0-root-queue/records/W583.md`); round 20 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w584/round-20/`, identified by `w584/delivery-inputs.json` (SHA-256 `fee8b6ca41fad2519667749a67949def4eb0c21a0bb13c5f3980160f9b8b013f`, 10,226 members). Read the runbook `round-20/w584/OPERATOR-RUNBOOK.md` before starting |
| Outputs | Outside Git: the round's evidence in `round-20/`, with your notes in `round-20/w585/`, sealed at the end with `round-20/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W585.md` |
| Window | Segments start from **05:30 on 2026-12-02** (R870; W584 prepared 12:00) and not at or after 00:00 on 2026-12-09. The input deadline is 00:13 on 2026-12-09; stop everything by 00:15 |

## What is different from W570

- **The package is W584's.** The order is the smoke, then A13, B06, I04, A02, E01, G06, I07, A12 and I09, each as a
  whole row, conservatively 2,913 minutes. It carries W583's 21 corrected requests, the target readbacks with their
  lint, W567's observer, the F-W570-01 console path and W562's smoke flags.
- **Predecessors.** Rounds 18, 19 and 19b are sealed; none of them will run again. Before any Java, check that no Java
  runs, the heavy-JVM lock is absent and both `phase2/authoring-w579/round-19/SHA256SUMS.txt` and
  `phase2/authoring-w580/round-19b/SHA256SUMS.txt` exist. Never touch another round.
- **Admission.** Root's static check of `round09-plan.json` found all 92 selected sessions present and
  `execution_ready`, every estimate within its bound, and no session that needs a genuine pair. If an entry still
  refuses before any session, stop and report. Never change an admission guard, flag or plan to get past it.
- **No seal without a native session (R870).** If the round stops before any native session runs, do not seal it.
  Leave it unsealed and report, so that Root can correct it and the folder can still run.

## What to do

1. **Before Java:**
   - Verify every file of `round-20/` against `w584/delivery-inputs.json`.
   - Check the JAR hash and the fixture seals, free space above 10 GB on C and on D, and the machine as above.
   - Run W584's prescribed checks, as its record lists them. W584 got exactly these results. If you need a temporary
     copy, make it under `round-20/w585/tmp/`, remove it before sealing and never seal it.
   - **Then move the first start to 05:30 (R870).** Root's search of round 20 for the old start found exactly these
     live places. Change only them:
     - `tools/night_window.py` line 3: `FIRST` to `datetime(2026, 12, 2, 5, 30)`. `LAST`, `INPUT_DEADLINE` and `STOP`
       stay;
     - `w563/tools/night_window.py` line 3: the same;
     - `tools/run_rows.py` line 80: the synthetic admitted dry-check instant, to `FIRST` plus five minutes;
     - `tools/run-order.json`: the first start in its policy text;
     - `w584/OPERATOR-RUNBOOK.md` line 47: the first start;
     - then regenerate the dry-check diagnostics and W584's admission record with their own commands. The window
       becomes 9,750 minutes instead of 9,360.
     Before editing, search `round-20/` outside `history/` and `imports/` for the old start in every form
     (`2026, 12, 2, 12`, `2026,12,2, 12`, `2026-12-02T12:00`, `2026-12-02 12:00`) and for `9360`. If a live tool or
     test hit is missing from this list, apply the same rule to it: every copy of `FIRST` and every count derived
     from the window, nothing else. Keep each file's line endings. Keep the originals under
     `round-20/w585/r870-originals/` and record every before and after SHA-256 in `round-20/w585/r870-correction.json`.
     Then rerun W584's prescribed checks. They must all pass. If any fails, stop before Java without sealing and
     report.
2. **Run the smoke** alone. If it is before 05:30 on 2026-12-02, wait and run the same command once more. Then wait
   for Root's qualification, checking every five minutes for up to 90 minutes, or end the round with
   `QUALIFICATION_ABSENT`.
3. **Run the rest** with a new tag as the runbook says, applying the stopped-row procedure, one retry per pre-join
   timeout and recording each focus refusal's holder.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 20. Record every disposition,
   accepted refusal, blocked row, observer receipt, failed target readback and session that reached the limit.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- While your round runs, sleep at most 30 minutes at a time, so that a stopped row is handled within half an hour.
- If a removal of your own temporary copy is refused, try a plain `python -B` script once. If that is refused too,
  record the target with its file count and bytes, and stop before sealing; Root removes it and resumes you.
- Do not edit any other round folder, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
