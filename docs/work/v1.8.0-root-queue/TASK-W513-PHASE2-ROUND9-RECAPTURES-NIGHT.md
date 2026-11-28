# TASK W513: round 09's recapture segments, the night of 2026-11-28 to 2026-11-29

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w512`, on the new branch `codex/v1.8.0-w513` that Root created there from W512's commit `4e0fa0525`. Round 09's tools are bound to this path; do not rebind them |
| Branch note | This branch predates this task. Read it at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W513-PHASE2-ROUND9-RECAPTURES-NIGHT.md`. In your record, link only to files that exist on this branch, and name this task as a code span |
| Decision | Root decisions R735, R740 and R742 (QUEUE rows W510, W512 and W513), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-28 that freed the desktop until 07:45 on 2026-11-29 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md), R741) |
| Rules | Everything in [TASK W488](TASK-W488-PHASE2-ROUND6-NIGHT1.md) applies, except where this task changes it |
| Sources | [W512](records/W512.md) and round 09 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w512/round-09/`, identified by `w512/delivery-inputs.json` plus Root's `r742/` files; read `w512/OPERATOR-RUNBOOK.md` and `r742/changes.json` before starting |
| Outputs | Outside Git: the night's evidence in `round-09/`, with your notes in `round-09/w513/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W513.md` |
| Window | Rows start not after 07:30 on 2026-11-29. The input deadline is 07:43; stop everything by 07:45 |

## Why tonight

Round 08's queue (W508) completed at 00:01, inside the desktop window the owner freed until 07:45. Round 09's first
four queue segments need no baseline qualification: `J18` (9.4 minutes), `A14` (the isolated lift-off, 7.3), `J19`
(six cells, 87.0) and `I04` (its two JEI-present cells, 55.2), 158.9 minutes in all. **R742** runs them tonight.
Round 09's later segments, its frame-time captures and their baselines, need Root's qualification from round 08's
smoke and run on a later night with round 08's carry-over.

R742 moved every window date literal in eleven of round 09's tool files back exactly one day, so the window is
2026-11-28 23:30 to 2026-11-29 07:30 with the same times; the changed `night_window.py` is byte-identical to round
08's original. The preimages are in `r742/preimage/`, and Root restores them before round 09's later night. Root ran
the checks below from this worktree after the change.

## What to do

1. **Before Java:**
   - Run `python -B <round-09>/r742/verify_inputs.py`. It must report PASS. W512's `w512/inventory.py --verify`
     reports R742's eleven files as changed; use R742's script instead. If it fails, stop and report.
   - Check the JAR hash and the fixture seals with the runbook's preflight, and free space above 10 GB on C and D.
   - From this worktree, run:
     - the dry validator: exit 2, with structural PASS and 129 H and 29 P mapped;
     - the 326 operator tests;
     - the three dry checks, each exiting 0;
     - the harness tests `python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q` (227 tests).

     Root got exactly these results. A different result is a stop-and-report before Java.
2. **W508 may still hold the machine.** W508 runs round 08 from `D:/GitHub/arce-v180-w500` until it seals after
   07:45. Never touch its files, processes or lock. If its runner holds `D:/GitHub/ARCE-Task-Evidence/locks/heavy-jvm`,
   round 09's own lock wait applies; do not break or wait around it.
3. **Run the four segments in order**, each with the runbook's entry command, a new tag and `--only-row` with the
   exact queue ID: `J18`, then `A14`, then `J19`, then `I04`. Do not start any other segment tonight: every later
   segment is a frame-time capture or baseline that needs Root's qualification. If a segment stops for diagnosis,
   apply TASK W488 step 3 with R713's cap (one fresh whole-row rerun per distinct operator fault, at most two operator
   corrections per logical row), then continue with the next segment. A failure of an authored recapture is a product
   or authoring finding for Root, not by itself an operator fault.
4. **Score each step on its own** (R690). Label captured visual-oracle steps P_PENDING, keep partial inputs NOT_RUN
   as `PARTIAL_INPUT_ONLY`, and do not judge frames yourself. Record each J19 frame's three readbacks next to its PNG.
5. **Collect and record** everything TASK W488 step 5 lists, with each segment's minutes against W512's estimate.
6. **Do not seal round 09**: later nights continue it. When your last segment has finished and its cleanup is done,
   write `round-09/w513/night-SHA256SUMS.txt` listing the SHA-256 of every file under `round-09/` except itself, and
   say in the record when you wrote it. Root's later checks compare against it.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600) or `scripts/campaign_client/`. No owner account, launcher profile or
  credential. No production admission switch. Never close, change or block a program you did not start.
- Never create `baseline-qualification.json` anywhere; only Root writes it.
- Do not edit rounds 01 to 08, anything under `authoring-w500/` (round 08 belongs to W508), `authoring-w509/`, the
  judgment packages, or any input under `authoring-w512/`. Write only what round 09's tools write when run, and your
  notes in `round-09/w513/`. Do not run W512's authoring transformations.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
