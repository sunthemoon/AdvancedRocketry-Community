# TASK W555: author J19's observatory survey and analysis as one whole row, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w555` that Root created there from the shared commit named in QUEUE row W555 |
| Decision | Root decision R803 (QUEUE row W555), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W547](TASK-W547-E01-ROUTE-AUTHORING.md) applies: literal `require` gates tested through the real matcher, idle priority, no window and no JVM, because W553 runs round 15's native sessions now |
| Sources | [W532](records/W532.md) with `planning-w532/STEP-MAP.json` (all J19 keys) and `planning-w532/ROUND11-PLAN.md` (tasks A33 and A34); [W547](records/W547.md) as the model; [W526](records/W526.md) (J19 step 1 PASS) and W515's read-only inspection; the step texts in [CAMPAIGN-CHECKLISTS-J](records/CAMPAIGN-CHECKLISTS-J.md) (J19); the earlier rounds' J19 sessions; round 11's tools and W542's parted video (read and copy only); C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w555/`, with row files, scenarios, requests, scripts, tests and an `INTEGRATION.md`, which Root will add to a later round. Tracked: the record `docs/work/v1.8.0-root-queue/records/W555.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **02:00** local time on 2026-12-01 |

## Why

J19 steps 2 to 5 and 7 to 11 are open, and step 1 passed (W526, R763). The row covers the observatory survey with its
sky, day, weather, power and loaded-cell pauses, the data processor's claim and analysis with their exact FE and
research credits, a second processor's refusal, break, rebind and cancel cases, the station case and its
changed-system pause, and save and reopen in the middle of a survey and of an analysis (W532 tasks A33 and A34).

## What to do

1. **Read C6 first.** For each step, find the ordinary player path through the observatory's and processor's screens,
   their job and instance states, the FE and research ledgers and the pause reasons. Cite files and lines in
   `authoring-w555/STATE.md`. Never write a result with a debugger or NBT.
2. **One continuous row, steps 1 to 11 in order, on one copied world**, with separate pinned saved copies where a step
   requires separate runs (steps 3 and 9):
   - **Step 2:** start the observatory, with the job and instance state read back from WAITING_SAVE through progress.
   - **Step 3:** each pause reason separately: obstructed lens, day, rain, no power and an unloaded required cell.
   - **Step 4:** complete the survey, with an exact 20,000 FE control and one result.
   - **Step 5:** select the job at the processor with PREVIOUS and NEXT, then press CLAIM.
   - **Step 6:** run it as the row has it.
   - **Step 7:** a second processor's refusal with no second credit.
   - **Step 8:** exactly 4,000 FE and 120 research points, credited once.
   - **Step 9:** break, rebind and cancel as separate cases.
   - **Step 10:** the station case and its changed-system pause.
   - **Step 11:** save and reopen in the middle of the survey and of the analysis, with the final completion credited
     once.
3. **Every reply check is literal**, with a real-matcher test per `require`. Long clips use the parted video.
4. **Estimate**, **check** (dry validator on the new row, round 11's operator tests against your own copy, your tests,
   at idle priority) and **inventory** (`authoring-w555/delivery-inputs.json`).
5. **Record:**
   - the readbacks with their source lines;
   - the row;
   - every finding;
   - the estimates;
   - the commands you ran;
   - `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

   A gap is never evidence that C6 cannot reach a state: say which it is.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Open no window and capture no
  screen. Make no change under `src/`, `scripts/campaign_client/` or `scripts/campaign_observe/`.
- Never write inside any round folder, the other authoring folders, the planning, analysis or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
