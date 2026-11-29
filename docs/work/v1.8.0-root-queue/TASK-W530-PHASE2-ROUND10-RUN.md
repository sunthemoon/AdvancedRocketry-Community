# TASK W530: run round 10, 2026-11-30 to 2026-12-01, from W527's and W529's inputs

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w512`, on the new branch `codex/v1.8.0-w530` that Root created there from W529's commit `ab7751c7c`. Round 10's tools are bound to this path; do not rebind them |
| Branch note | This branch predates this task. Read it at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W530-PHASE2-ROUND10-RUN.md`. In your record, link only to files that exist on this branch, and name this task as a code span |
| Decision | Root decisions R762, R767 and R768 (QUEUE rows W527, W529 and W530), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W488](TASK-W488-PHASE2-ROUND6-NIGHT1.md) applies, except where this task changes it |
| Sources | [W527](records/W527.md), [W529](records/W529.md), [W516](records/W516.md) and round 10 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w527/round-10/`, identified by `w529/delivery-inputs.json` (SHA-256 `c36d344694d606d5cea4d6cee2b1d01bafa27ce60fc5302683a54707ec467c1a`); read `w527/OPERATOR-RUNBOOK.md`, `w529/METHOD.md`, `w529/NIGHT-ORDER.md`, `w527/ATTRIBUTION.md` and `w527/CONNECT.md` before starting |
| Outputs | Outside Git: the round's evidence in `round-10/`, with your notes in `round-10/w530/`, sealed at the end with `round-10/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W530.md` |
| Window | Segments start from **11:00 on 2026-11-30** and not after 07:30 on 2026-12-01. The input deadline is 07:43; stop everything by 07:45 |

## What is different from W516

- **The package is W527's with W529's amendment.** Root verified every file against W529's inventory and reran the
  checks below from this worktree at about 05:40. Rerunning the dry checks regenerates their diagnostics
  (`queue-dry-check.json`, `tools/night-round06-dry-check.json`, `tools/night-runner-dry-check.json` and the dry
  validator's own outputs); those are the only expected differences. Change nothing before the first segment.
- **The order (R767, R768).** The baseline smoke, Vanilla then empty Forge; A12 as a whole row with its paired
  baselines; I09 as a whole row with its paired baselines, including the 512, 2,048 and multi-rocket scenes and all
  15 JEI sessions. 37 segments, projected at 1,166.4 minutes against 1,230. There is no H06 segment: W528's need N8
  waits for a later round. Segments not reached by 07:30 stay NOT_RUN. Do not reorder, skip or shorten segments.
- **The smoke and Root's qualification.** Every segment after the smoke is a capture whose gate reads
  `round-10/baseline-qualification.json`. Run the smoke alone first with the runner's row selector. Root reviews its
  native evidence and writes that file only if it qualifies; never create, copy or edit it. Check for it every five
  minutes for up to 90 minutes after the smoke ends, then run the rest from the first A12 segment. If it has not
  appeared by then, leave every later segment NOT_RUN with the reason `QUALIFICATION_ABSENT` and end the round; that
  is not an operator fault.
- **W529's readings.** Each session records an F3 frame, the owned client's process memory and a class histogram
  before the warm-up and after the capture, plus the supplemental reload and dimension probes, PresentMon's time base
  and the markers. They are records, not oracles. A failed reading does not stop a session and is not an operator
  fault unless it changes the session's own result; keep its error and say which obligation stays open.
- **Operator corrections are capped (R713).** One fresh whole-row rerun per distinct operator fault, each with its
  own test, and at most two operator corrections per logical row in this round. W527's and W529's authored changes
  are not yet verified live; read their attributions before you decide whether a failure is an operator fault or a
  product finding. A failure of an authored change is not by itself a new operator fault.
- **Connection timeouts.** A pre-join timeout (KI-V180-CONNECT-01) gets one fresh retry per row; a repeated timeout
  leaves the row NOT_RUN, and three consecutive pre-join timeouts stop the round. Keep W527's passive observer output
  for every attempt.

## What to do

1. **Before Java:**
   - Verify every file of `round-10/` against `w529/delivery-inputs.json` with a script of your own. Only the
     regenerated diagnostics above may differ. If anything else differs, stop and report.
   - Check the JAR hash and the fixture seals with the runbook's preflight, free space above 10 GB on C and D, that
     no Java runs and that `D:/GitHub/ARCE-Task-Evidence/locks/heavy-jvm` is absent. If another worker's Gradle holds
     that lock or runs Java, wait for it, checking every minute for up to 30 minutes, and then stop and report if it
     is still held; never touch another worker's lock or process.
   - From this worktree, run:
     - the dry validator: exit 2, with structural PASS;
     - the 364 operator tests;
     - the three dry checks, each exiting 0;
     - the harness tests `python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q` (227 tests).

     Root got exactly these results. A different result is a stop-and-report before Java.
2. **Run the smoke** with the runbook's entry command, a new tag and the smoke's row selector. If the entry refuses
   only because it is still before 11:00, wait until 11:00 and run the same command once more; that is not an
   operator fault. Then wait for Root's qualification as above.
3. **Run the rest** from the first A12 segment with a new tag. When the runner stops before 07:30, apply TASK W488
   step 3 with R713's cap above.
4. **Score each step on its own** (R690). Label captured visual-oracle steps P_PENDING, keep partial inputs NOT_RUN
   as `PARTIAL_INPUT_ONLY`, and do not judge frames yourself.
5. **Collect and record** everything TASK W488 step 5 lists, with each segment's minutes against W529's estimate,
   every W529 reading's file and result, and the observer output of every connection.
6. **Seal round 10.** When no further segment will start, clean up as the runbook says and seal round 10 with
   `round-10/SHA256SUMS.txt`, covering every file under `round-10/`. Say in the record when you sealed.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- Do not edit rounds 01 to 09, the other authoring folders, W528's package or the judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
