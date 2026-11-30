# TASK W570: run round 17 from 09:00 on 2026-12-02 from W569's inputs

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w570` that Root creates there from W569's commit `c9be6ab36`. Round 17's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W570-PHASE2-ROUND17-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decisions R824 and R826 (QUEUE rows W569 and W570), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W562](TASK-W562-PHASE2-ROUND16-RUN.md) applies, except where this task changes it |
| Sources | W569's record on your branch, [W553](records/W553.md), [W566](records/W566.md), [W567](records/W567.md) and round 17 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w569/round-17/`, identified by `w569/delivery-inputs.json` as Root regenerated it after removing W569's temporary copy (SHA-256 `0d377bf55c6f6edeb776c81566c4b23a6e7867b8013b1e1df460dc0cf8299f0a`, 8,274 files); read `w569/OPERATOR-RUNBOOK.md`, `w569/I09-DEPENDENCY.md` and `w569/PROJECTION.md` before starting |
| Outputs | Outside Git: the round's evidence in `round-17/`, with your notes in `round-17/w570/`, sealed at the end with `round-17/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W570.md` |
| Window | Segments start from **09:00 on 2026-12-02** and not at or after 09:00 on 2026-12-04. The input deadline is 09:13 on 2026-12-04; stop everything by 09:15 |

## What is different from W562

- **The package is W569's.** The order is projected at 1,114 minutes:
  - the smoke;
  - A12's four prerequisite segments for I09;
  - all 22 I09 segments, including the 15 JEI sessions;
  - A12's other ten segments.

  It carries round 16's fixes, including W567's screen-failure observer, with dispositions in `w569/row-dispositions/`.
- **I09's exact dependency (R826).** I09 is blocked only when one of the twelve A12 sessions in `w569/I09-DEPENDENCY.md`
  stops or is unclean. Any other A12 stop leaves I09 to run. Never change that list.
- **Round 16 runs before you.** W562 runs round 16 on this machine until about 10:00 on 2026-12-02 and then seals it.
  Before any Java, wait until no Java runs, the heavy-JVM lock is absent and `round-16/SHA256SUMS.txt` exists. Check
  every minute for up to 180 minutes, then stop and report. Never touch round 16 or W562's processes.
- **A12's 512-block boarding.** It failed in round 15 with no proved cause (W566). If a rocket screen fails to open,
  keep the observer's receipt and follow the stopped-row procedure. Never change a pose, hand, wait or guard.

## What to do

1. **Before Java:**
   - Verify every file of `round-17/` against `w569/delivery-inputs.json`.
   - Check the JAR hash and the fixture seals, free space above 10 GB on C and on D, and the machine as above.
   - Run W569's prescribed checks: the dry validator (exit 2, structural PASS, zero rejected commands), the suites
     W569 lists including its 77 tests and W567's observer tests, the three dry checks and the 246 harness tests.
     W569 got exactly these results. Its inherited round 16 assertions ran on a disposable copy of round 16; if you
     need that copy again, make it under `round-17/w570/tmp/`, remove it yourself before sealing, and never seal it.
2. **Run the smoke** alone. If it is before 09:00 on 2026-12-02, wait and run the same command once more. Then wait
   for Root's qualification, checking every five minutes for up to 90 minutes, or end the round with
   `QUALIFICATION_ABSENT`.
3. **Run the rest** with a new tag, applying the stopped-row procedure, one retry per pre-join timeout and recording
   each focus refusal's holder.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 17. Record every disposition, accepted
   refusal, blocked row and observer receipt.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- Do not edit any other round folder, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
