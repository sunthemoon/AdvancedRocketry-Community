# TASK W532: map the open steps and plan round 11, without starting the game and with light reads only

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w503`, on the new branch `codex/v1.8.0-w532` that Root created there from the shared commit `307fb9e71` |
| Decision | Root decision R772 (QUEUE row W532), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | R690's per-step scoring: the latest round counts, NOT_RUN and NOT_COVERED keep the earlier result, and P_PENDING needs a fresh judgment. R713's cap of two operator corrections per logical row in a round |
| Score | `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/planning-w532/inputs/score-r765.json` (SHA-256 `8423269108bc61882bd60be71786f66d6d35696f67da9a24e4be87fbbe87ca8e`): the 394 step keys `ROW\|STEP` with their result after R765, 98 PASS, 8 FAIL, 33 STILL_PENDING, 183 NOT_RUN and 72 NOT_COVERED |
| Sources | The step texts in [CAMPAIGN-CHECKLISTS-A](records/CAMPAIGN-CHECKLISTS-A.md) to [J](records/CAMPAIGN-CHECKLISTS-J.md); [FINAL-CAMPAIGN-PLAN](records/FINAL-CAMPAIGN-PLAN.md), [CAMPAIGN-INPUTS-MANIFEST](records/CAMPAIGN-INPUTS-MANIFEST.md) and [CAMPAIGN-PREP-BREAKDOWN](records/CAMPAIGN-PREP-BREAKDOWN.md); the records from W471 to W531 and their QUEUE rows; under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/`, read only: `round-01/` to `round-07/`, the authoring folders (`authoring-w491/` to `authoring-w531/`, which hold rounds 08 to 10 and the packages not yet run), the judgment folders and `analysis-r09-frametime/`; C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/planning-w532/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W532.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **18:00** local time on 2026-11-30 |

## Why

Round 10 runs on this machine until 07:45 on 2026-12-01. It covers only A12 and I09. Outside those two rows, 183
steps are NOT_RUN and some STILL_PENDING steps need a recapture. Root needs to know which of them already have an
authored input that would run, which need authoring, and which cannot run on C6, so that round 11 is ready to start
when round 10 ends. The 72 NOT_COVERED steps wait for the owner's resources and are out of scope, unless you find
one that does not actually need such a resource.

## Light load

Round 10 records frame times with PresentMon on this machine while you work, so keep the machine quiet:

- Read the files you need by their paths. Use the inventories (`delivery-inputs.json`, `SHA256SUMS.txt`,
  `step-summary.json`, `queue-status.json`) instead of walking or hashing evidence trees.
- Run no test suite, no Gradle, no Java and no PresentMon. The one exception is `scripts/validate_repository.py`,
  run once at the end.
- Do not read or open anything under `authoring-w527/round-10/` except its `tools/` and `w527/` folders, and never
  write there.

## What to do, in this order

1. **Verify the score file** against the SHA-256 above. Save the result in `planning-w532/`.
2. **Map every open step.** Map each step whose result is NOT_RUN or STILL_PENDING, except A12's and I09's, which
   round 10 covers. Write one entry per step to `planning-w532/STEP-MAP.json` with:
   - the key and current result;
   - the step text from the checklist;
   - every round that scheduled its row, and why the step stayed open there: not reached, refused, a precondition,
     R713's cap, a connection timeout, a frame still pending, or never scheduled;
   - the authored input that would run it (row descriptor, scenario and request paths), if one exists;
   - what is missing;
   - one class:
     - `READY`: an authored input exists and runs unchanged.
     - `NEEDS_REBIND`: an authored input exists and needs only new paths, labels, window or gate bindings.
     - `NEEDS_AUTHORING`: a new scene, fixture or request is needed, and the harness's existing actions can do it.
     - `NEEDS_HARNESS`: an action that `scripts/campaign_client/` lacks is needed.
     - `NEEDS_OWNER`: an owner resource is needed (an account, a human listener, a second client or GPU, the
       reference node). Such a step should be NOT_COVERED, so flag it for Root.
     - `NOT_REACHABLE_ON_C6`: C6 cannot reach the step. Cite the source file and lines.
3. **Summarize** in `planning-w532/STEP-MAP.md`: counts per class and per row, then every `NEEDS_HARNESS`,
   `NEEDS_OWNER` and `NOT_REACHABLE_ON_C6` step with its reason.
4. **Plan round 11** in `planning-w532/ROUND11-PLAN.md`:
   - **Order.** `READY` and `NEEDS_REBIND` rows first, as whole rows with their paired baselines where a step
     compares against one. Then rows that need authoring.
   - **Estimates.** Estimate each segment from the measured timings of rounds 08 and 09 (`w516/SEGMENT-TIMINGS.md`
     and the summaries' start and end times). Show the cumulative minutes against windows of 1,170 minutes, one per
     day.
   - **Authoring work.** Group the `NEEDS_AUTHORING` work into tasks that one session can finish. For each task give
     the steps, the scenes, the fixtures and the tests.
   - **H06.** Include W531's package and what its baselines' worlds need: the same seed, a vanilla-only space
     dimension, and how the empty-Forge and Vanilla baselines get them. The black-hole generator runs separately.
   - **Owner resources.** List the steps that the owner's open resources would unlock, grouped by resource.
5. **Record:** counts per class; the plan's order and estimate; the files you wrote; the commands you ran; and the
   `Summary:` line of `python -B scripts/validate_repository.py`, which must show `0 failed`.

## Rules

- Read only, except `planning-w532/` and your record. Make no change under `src/` (frozen at C6, R600),
  `scripts/`, `tests/` or any round, authoring, judgment or analysis folder.
- Never create `baseline-qualification.json` anywhere.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Never close, change or block a
  program you did not start.
- Run Python only as `python -B <script file>`. Never pipe a heredoc into `python -`, and leave no process running
  when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
