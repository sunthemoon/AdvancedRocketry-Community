# TASK W540: run round 12 from 21:30 on 2026-11-30 from W539's inputs

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w540` that Root created there from W539's commit `7e7ee917d`, which contains W537's focus wait. Round 12's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W540-PHASE2-ROUND12-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decisions R779 and R780 (QUEUE rows W539 and W540), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W535](TASK-W535-PHASE2-ROUND11-RUN.md) applies, except where this task changes it |
| Sources | W539's record on your branch, [W534](records/W534.md), [W536](records/W536.md), [W530](records/W530.md), [W537](records/W537.md) and round 12 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w539/round-12/`, identified by `w539/delivery-inputs.json` (SHA-256 `3c28ba3eb736e2d41b5d72eaeda9c21a9de8f11ca7222cb0474d695bdcdb3cd7`); read `w539/OPERATOR-RUNBOOK.md` and `w539/CHANGED-FILES.md` before starting |
| Outputs | Outside Git: the round's evidence in `round-12/`, with your notes in `round-12/w540/`, sealed at the end with `round-12/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W540.md` |
| Window | Segments start from **21:30 on 2026-11-30** and not at or after 21:30 on 2026-12-01. The input deadline is 21:43; stop everything by 21:45 |

## What is different from W535

- **The package is W539's.** Root checked its window, its worktree binding and its inventory. Rerunning the dry
  checks regenerates their diagnostics, and those are the only expected differences. Change nothing before the first
  segment.
- **Round 11 runs before you.** W535 runs round 11 on this machine until about 20:40 and then seals it. Before any
  Java, wait until no Java runs and `D:/GitHub/ARCE-Task-Evidence/locks/heavy-jvm` is absent. Check every minute for
  up to 120 minutes, then stop and report. Never touch round 11, W535's files or its processes.
- **The order (R779).** The order has 41 segments, projected at 1,533 minutes against a 1,440-minute window:
  - the baseline smoke, Vanilla then empty Forge;
  - D04, D06, A13 and B06, each as a whole row;
  - A12 as a whole row from its first segment, with its paired baselines;
  - I09 as a whole row with its paired baselines.

  Segments not reached before 21:30 on 2026-12-01 stay NOT_RUN. Do not reorder, skip or shorten segments.
- **Known findings.** A13 step 4 stays incomplete: C6 has no vent screen and no workstation reason text. B06 steps 6
  and 8 stay FAIL. Do not judge frames yourself. Do not run W534's comparator for D04 or W536's comparator for B06;
  Root runs both on the results.

## What to do

1. **Before Java:**
   - Verify every file of `round-12/` against `w539/delivery-inputs.json` with a script of your own. Only the
     regenerated diagnostics may differ. If anything else differs, stop and report.
   - Check the JAR hash and the fixture seals with the runbook's preflight, check that free space is above 10 GB on C
     and on D, then wait for the machine as above.
   - From this worktree, run:
     - the dry validator: exit 2, with structural PASS;
     - the 364 operator tests, W534's 15, W536's 20 and the round's 15 tests, through W539's runners;
     - the three dry checks, each exiting 0;
     - the 246 harness tests.

     W539 got exactly these results. A different result is a stop-and-report before Java.
2. **Run the smoke** alone with the runbook's entry command, a new tag and the smoke's row selector. If it is before
   21:30, wait and run the same command once more. Then wait for Root's qualification, checking every five minutes
   for up to 90 minutes. If `round-12/baseline-qualification.json` has not appeared by then, leave every later
   segment NOT_RUN with the reason `QUALIFICATION_ABSENT` and end the round.
3. **Run the rest** from D04 with a new tag. When the runner stops before 21:30 on 2026-12-01, apply TASK W488 step 3
   with R713's cap of two operator corrections per logical row in this round. A pre-join timeout gets one fresh
   retry per row. A focus refusal now names its holder after W537's 30-second wait; record that holder and treat a
   repeated refusal as an environment fault, not an operator correction.
4. **Score each step on its own** (R690). Label captured visual-oracle steps P_PENDING, and keep partial inputs NOT_RUN
   as `PARTIAL_INPUT_ONLY`.
5. **Collect and record** everything TASK W488 step 5 lists, with each segment's minutes against W539's estimate and
   the observer output of every connection.
6. **Seal round 12.** When no further segment will start, clean up as the runbook says and seal round 12 with
   `round-12/SHA256SUMS.txt`, covering every file under `round-12/`. Say in the record when you sealed.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- Do not edit rounds 01 to 11, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
