# TASK W553: run round 15 from 22:30 on 2026-11-30 from W551's inputs

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w553` that Root created there from W551's commit `8698385a1`. Round 15's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W553-PHASE2-ROUND15-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decisions R796 and R799 (QUEUE rows W551 and W553), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W548](TASK-W548-PHASE2-ROUND14-RUN.md) applies, except where this task changes it |
| Sources | W551's record on your branch, [W546](records/W546.md), [W534](records/W534.md), [W536](records/W536.md) and round 15 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w551/round-15/`, identified by `w551/delivery-inputs.json` (SHA-256 `319e9bfef6ff9acc4d06128b79c6cabcfe673e5e4b129ebe3995f067bcbc63b7`); read W551's runbook and notes in `w551/` before starting |
| Outputs | Outside Git: the round's evidence in `round-15/`, with your notes in `round-15/w553/`, sealed at the end with `round-15/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W553.md` |
| Window | Segments start from **22:30 on 2026-11-30** and not at or after 21:45 on 2026-12-01. The input deadline is 21:58; stop everything by 22:00, when round 13 begins |

## What is different from W548

- **The package is W551's.** Its order is the smoke, then A13, B06, A12 and I09 as whole rows: 39 segments, projected
  at 1,384 minutes against 1,395. D04 is done, and D06 is out because its cause is unproved. Rerunning the dry checks
  regenerates their diagnostics, and those are the only expected differences. Change nothing before the first
  segment.
- **Round 14 is sealed.** Never touch it. Before any Java, check that no Java runs and that the heavy-JVM lock is
  absent, checking every minute for up to 30 minutes, then stop and report.
- **The amended continue rule (R796).** The procedure is TASK W548's, with dispositions written to
  `w551/row-dispositions/`. When a row in a same-copy restart chain fails, `restart_copy` now records
  `restart-snapshot-refused`. The runner accepts the single resulting cleanup error `Temporary cleanup: RuntimeError`
  only with that event, the refused server copy removed, no Java and the lock released. Apply R713's cap first, with
  any `require` test using the real matcher. Write a disposition only when the row's corrections are spent or no
  correction is proved. Then resume at the next queue position, and let the runner decide.
- **Known findings.** A13 step 4 stays incomplete, and B06 steps 6 and 8 stay FAIL. Do not judge frames, and do not run
  W536's comparator; Root runs it.

## What to do

1. **Before Java:**
   - Verify every file of `round-15/` against `w551/delivery-inputs.json`.
   - Check the JAR hash and the fixture seals with the runbook's preflight, check that free space is above 10 GB on C
     and on D, and check the machine as above.
   - Run W551's prescribed checks: the dry validator (exit 2, structural PASS), the 695 tests W551 lists, the three
     dry checks and the 246 harness tests. W551 got exactly these results.
2. **Run the smoke** alone. If it is before 22:30, wait and run the same command once more. Then wait for Root's
   qualification, checking every five minutes for up to 90 minutes, or end the round with `QUALIFICATION_ABSENT`.
3. **Run the rest** from A13 with a new tag, applying the stopped-row procedure, one retry per pre-join timeout and
   recording each focus refusal's holder.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 15. Record every disposition, every
   accepted refusal and every blocked row.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- Do not edit rounds 01 to 14, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
