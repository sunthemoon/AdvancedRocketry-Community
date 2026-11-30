# TASK W535: run round 11's first block from 16:30 on 2026-11-30 from W533's and W538's inputs

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w503`, on the new branch `codex/v1.8.0-w535b` that Root creates there from W538's commit `191843c62` with W537's commit `1091759c1` merged in, so that `scripts/campaign_client/` has W537's focus wait. Round 11's tools are bound to this path; do not rebind them |
| Branch note | This branch predates this task. Read it at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W535-PHASE2-ROUND11-RUN.md`. In your record, link only to files that exist on this branch, and name this task as a code span |
| Decision | Root decisions R773, R775, R777 and R778 (QUEUE rows W533, W535, W537 and W538), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W488](TASK-W488-PHASE2-ROUND6-NIGHT1.md) applies, except where this task changes it |
| Sources | [W533](records/W533.md), [W532](records/W532.md), [W527](records/W527.md), [W529](records/W529.md), W537's and W538's records on your branch, and round 11 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w533/round-11/`, identified by `w538/delivery-inputs.json` (SHA-256 `855cbb9a08576fbba89638296f398faecd0500a5b442edea502e0a4768216c09`); read `w533/OPERATOR-RUNBOOK.md`, `w533/ROUND11-PLAN.md`, `w533/CHANGED-FILES.md` and `w538/CHANGED-FILES.md` before starting |
| Outputs | Outside Git: the round's evidence in `round-11/`, with your notes in `round-11/w535/`, sealed at the end with `round-11/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W535.md` |
| Window | Segments start from **16:30 on 2026-11-30** and not after 07:30 on 2026-12-01. The input deadline is 07:43; stop everything by 07:45 |

## What is different from W530

- **The package is W533's with W538's window.** Root verified round 11's tools against W533's inventory, then checked
  W538's window (16:30 on 2026-11-30 to 07:30 on 2026-12-01) and its new inventory. Rerunning the dry checks
  regenerates their diagnostics (`queue-dry-check.json`, `tools/night-round06-dry-check.json`,
  `tools/night-runner-dry-check.json` and the dry validator's own outputs); those are the only expected differences.
  Change nothing before the first segment.
- **Round 10 is sealed.** It stopped at 13:55 on 2026-11-30 when Windows refused to bring a client window to the
  front (F-W530-01). Never touch round 10. Before any Java, check that no Java runs and that
  `D:/GitHub/ARCE-Task-Evidence/locks/heavy-jvm` is absent. If either is held, check every minute for up to 30
  minutes, then stop and report.
- **The focus wait (W537).** When Windows refuses the foreground, the harness now retries every 0.5 seconds for up
  to 30 seconds and then fails with the window that held the foreground in the error. If a request still fails this
  way, record that holder. Treat a repeated refusal by the same holder as an environment fault: it is not an
  operator correction, and you must not retry it unchanged. Never close, change or block the holder's program.
- **The order (R773).** The baseline smoke, Vanilla then empty Forge; A14 as a whole row; C04 as a whole row; I04 as
  a whole row, with its four cells and same-copy restarts. Four segments, projected at 248 minutes, from 16:30 to
  about 20:38. Segments not reached by 07:30 on 2026-12-01 stay NOT_RUN. Do not reorder, skip or shorten segments.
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
   - Verify every file of `round-11/` against `w538/delivery-inputs.json` with a script of your own. Only the
     regenerated diagnostics above may differ. If anything else differs, stop and report.
   - Check the JAR hash and the fixture seals with the runbook's preflight. Check that free space is above 10 GB on C
     and on D, and check the machine as above.
   - From this worktree, run:
     - the dry validator: exit 2, with structural PASS;
     - the 364 operator tests through W533's `w533/run_historical.py`;
     - W533's round-11 tests and W538's window tests;
     - the three dry checks, each exiting 0;
     - the harness tests `python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q` (246 tests with
       W537's).

     W538 and Root got exactly these results. A different result is a stop-and-report before Java.
2. **Run the smoke** with the runbook's entry command, a new tag and the smoke's row selector. If the entry refuses
   only because it is still before 16:30, wait until 16:30 and run the same command once more; that is not an operator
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
