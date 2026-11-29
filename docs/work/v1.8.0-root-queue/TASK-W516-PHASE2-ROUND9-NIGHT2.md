# TASK W516: round 09's second night, 2026-11-29 to 2026-11-30, from W515's inputs

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w512`, on the new branch `codex/v1.8.0-w516` that Root created there from W515's commit `2d562c200`. Round 09's tools are bound to this path; do not rebind them |
| Branch note | This branch predates this task. Read it at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W516-PHASE2-ROUND9-NIGHT2.md`. In your record, link only to files that exist on this branch, and name this task as a code span |
| Decision | Root decisions R740, R746, R748 and R758 (QUEUE rows W512, W515 and W516), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W488](TASK-W488-PHASE2-ROUND6-NIGHT1.md) applies, except where this task changes it |
| Sources | [W515](records/W515.md), [W513](records/W513.md), [W512](records/W512.md) and round 09 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w512/round-09/`, identified by `w515/delivery-inputs.json`; read `w515/OPERATOR-RUNBOOK.md` (the active supplement), `w515/NIGHT-ORDER.md`, `w515/ATTRIBUTION.md` and `w512/OPERATOR-RUNBOOK.md` before starting |
| Outputs | Outside Git: the night's evidence in `round-09/`, with your notes in `round-09/w516/`, sealed at the end with `round-09/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W516.md` |
| Window | Rows start from **12:00 on 2026-11-29** (R758) and not after 07:30 on 2026-11-30. The input deadline is 07:43; stop everything by 07:45 |

## What is different from W513

- **The package is W515's, with Root's R758 window edits.** Root verified every file against W515's inventory, moved
  the first start to 12:00 on 2026-11-29 in nine tool files (preimages and hashes in `round-09/r758/`), and reran
  the checks below from this worktree at about 11:50. Change nothing before the first segment.
- **The order (R746).** The baseline smoke, Vanilla then empty Forge; the carry-over, I07 then I06, each a whole fresh
  row; A14's fresh lift-off; J19 as a whole fresh row; then W512's frame-time segments in their order. W515 projects
  1,721.1 minutes; the window now holds about 1,170. Segments not reached by 07:30 stay NOT_RUN for round 10. Do not reorder, skip or
  shorten segments.
- **The smoke and Root's qualification.** Root reviews the smoke's native evidence during the night and writes
  `round-09/baseline-qualification.json` only if it qualifies. Never create, copy or edit that file. The frame-time
  segments' gates refuse while it is absent. If the runner reaches the first frame-time segment and the gate refuses
  because the file is absent, that is expected and not an operator fault: leave every frame-time segment NOT_RUN
  with the reason `QUALIFICATION_ABSENT` and end the night. A failed smoke does not stop the carry-over, A14 or J19.
- **Operator corrections are capped (R713).** One fresh whole-row rerun per distinct operator fault, each with its
  own test, and at most two operator corrections per logical row tonight. W515's authored corrections are not yet
  verified live; read `w515/ATTRIBUTION.md` before you decide whether a failure is an operator fault or a product
  finding. A failure of an authored correction is not by itself a new operator fault.
- **Connection timeouts.** A pre-join timeout (KI-V180-CONNECT-01) gets one fresh retry per row; a repeated timeout
  leaves the row NOT_RUN, and three consecutive pre-join timeouts stop the night.

## What to do

1. **Before Java:**
   - Run `python -B <round-09>/r758/verify_inputs.py`. It must report PASS. If it fails, stop and report.
   - Check the JAR hash and the fixture seals with the runbook's preflight, free space above 10 GB on C and D, that
     no Java runs and that `D:/GitHub/ARCE-Task-Evidence/locks/heavy-jvm` is absent. If another worker's Gradle holds
     that lock or runs Java, wait for it, checking every minute for up to 30 minutes, and then stop and report if it
     is still held; never touch another worker's lock or process.
   - From this worktree, run:
     - the dry validator: exit 2, with structural PASS and 129 H and 29 P mapped;
     - the 340 operator tests;
     - the three dry checks, each exiting 0;
     - the harness tests `python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q` (227 tests).

     Root got exactly these results. A different result is a stop-and-report before Java.
2. **Run the night** with the runbook's entry command and a new tag, at once. If the entry refuses only because it is
   still before 12:00, wait until 12:00 and run the same command once more; that is not an operator fault.
3. **When the runner stops before 07:30,** apply TASK W488 step 3 with R713's cap above.
4. **Score each step on its own** (R690). Label captured visual-oracle steps P_PENDING, keep partial inputs NOT_RUN
   as `PARTIAL_INPUT_ONLY`, and do not judge frames yourself. Record each J19 frame's three readbacks next to its PNG.
5. **Collect and record** everything TASK W488 step 5 lists, with each segment's minutes against W515's estimate.
6. **Seal round 09.** When no further segment will start tonight, clean up as the runbook says and seal round 09
   with `round-09/SHA256SUMS.txt`, covering every file under `round-09/`: W512's and W515's inputs, Root's `r742/`
   and `r748/` files, W513's night, your `w516/` notes and tonight's evidence. Say in the record when you sealed.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600) or `scripts/campaign_client/`. No owner account, launcher profile or
  credential. No production admission switch. Never close, change or block a program you did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- Do not edit rounds 01 to 08, `authoring-w500/`, `authoring-w509/`, the judgment packages, W513's night evidence, or
  anything under `authoring-w512/` outside `round-09/`.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
