# TASK W535: run round 11's first block on 2026-12-01 from W533's inputs

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w503`, on the new branch `codex/v1.8.0-w535` that Root creates there from W533's commit `0a1101807`. Round 11's tools are bound to this path; do not rebind them |
| Branch note | This branch predates this task. Read it at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W535-PHASE2-ROUND11-RUN.md`. In your record, link only to files that exist on this branch, and name this task as a code span |
| Decision | Root decisions R773 and R775 (QUEUE rows W533 and W535), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W488](TASK-W488-PHASE2-ROUND6-NIGHT1.md) applies, except where this task changes it |
| Sources | [W533](records/W533.md), [W532](records/W532.md), [W527](records/W527.md), [W529](records/W529.md) and round 11 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w533/round-11/`, identified by `w533/delivery-inputs.json` (SHA-256 `9f5f876aa8872360791e76bbb25ccfb010f86efe68c00dfde603b7a3d2a1c01b`); read `w533/OPERATOR-RUNBOOK.md`, `w533/ROUND11-PLAN.md` and `w533/CHANGED-FILES.md` before starting |
| Outputs | Outside Git: the round's evidence in `round-11/`, with your notes in `round-11/w535/`, sealed at the end with `round-11/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W535.md` |
| Window | Segments start from **09:00 on 2026-12-01** and not after 07:30 on 2026-12-02. The input deadline is 07:43; stop everything by 07:45 |

## What is different from W530

- **The package is W533's.** Root verified round 11's tools against W533's inventory and checked both window
  guards. Rerunning the dry checks regenerates their diagnostics (`queue-dry-check.json`,
  `tools/night-round06-dry-check.json`, `tools/night-runner-dry-check.json` and the dry validator's own outputs);
  those are the only expected differences. Change nothing before the first segment.
- **Round 10 may still be sealing when you start.** W530 runs round 10 on this machine until 07:45 and then seals it.
  Before any Java, wait until no Java runs and `D:/GitHub/ARCE-Task-Evidence/locks/heavy-jvm` is absent. Check every
  minute for up to 90 minutes, then stop and report if either is still held. Never touch round 10, W530's files or
  its processes.
- **The order (R773).** The baseline smoke, Vanilla then empty Forge; A14 as a whole row; C04 as a whole row; I04 as
  a whole row, with its four cells and same-copy restarts. Four segments, projected at 248 minutes. Segments not
  reached by 07:30 on 2026-12-02 stay NOT_RUN. Do not reorder, skip or shorten segments.
- **The smoke and Root's qualification.** Every segment after the smoke is a capture whose gate reads
  `round-11/baseline-qualification.json`. Run the smoke alone first with the runner's row selector. Root reviews its
  native evidence and writes that file only if it qualifies; never create, copy or edit it. Check for it every five
  minutes for up to 90 minutes after the smoke ends, then run the rest from A14 with a new tag. If it has not appeared
  by then, leave every later segment NOT_RUN with the reason `QUALIFICATION_ABSENT` and end the round; that is not an
  operator fault.
- **Known limits.** A14's sound steps stay NOT_COVERED, because they need a human listener. C04 step 1 stays FAIL.
  C07 is not in this round.
- **Operator corrections are capped (R713).** One fresh whole-row rerun per distinct operator fault, each with its own
  test, and at most two operator corrections per logical row in this round. W533's rebinding is not yet verified
  live. A failure of a rebound input is not by itself a new operator fault; read the inputs before you decide.
- **Connection timeouts.** A pre-join timeout (KI-V180-CONNECT-01) gets one fresh retry per row. A repeated timeout
  leaves the row NOT_RUN, and three consecutive pre-join timeouts stop the round. Keep the passive observer output for
  every attempt.

## What to do

1. **Before Java:**
   - Verify every file of `round-11/` against `w533/delivery-inputs.json` with a script of your own, at idle priority
     while round 10 still runs. Only the regenerated diagnostics above may differ. If anything else differs, stop and
     report.
   - Check the JAR hash and the fixture seals with the runbook's preflight. Check that free space is above 10 GB on C
     and on D, then wait for the machine as above.
   - From this worktree, run:
     - the dry validator: exit 2, with structural PASS;
     - the 364 operator tests through W533's `w533/run_historical.py`;
     - W533's 12 round-11 tests;
     - the three dry checks, each exiting 0;
     - the harness tests `python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q` (227 tests).

     W533 got exactly these results. A different result is a stop-and-report before Java.
2. **Run the smoke** with the runbook's entry command, a new tag and the smoke's row selector. If the entry refuses
   only because it is still before 09:00, wait until 09:00 and run the same command once more; that is not an operator
   fault. Then wait for Root's qualification as above.
3. **Run the rest** from A14 with a new tag. When the runner stops before 07:30, apply TASK W488 step 3 with R713's
   cap above.
4. **Score each step on its own** (R690). Label captured visual-oracle steps P_PENDING, keep partial inputs NOT_RUN
   as `PARTIAL_INPUT_ONLY`, and do not judge frames yourself.
5. **Collect and record** everything TASK W488 step 5 lists, with each segment's minutes against W533's estimate and
   the observer output of every connection.
6. **Seal round 11.** When no further segment will start, clean up as the runbook says and seal round 11 with
   `round-11/SHA256SUMS.txt`, covering every file under `round-11/`. Say in the record when you sealed.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- Do not edit rounds 01 to 10, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
