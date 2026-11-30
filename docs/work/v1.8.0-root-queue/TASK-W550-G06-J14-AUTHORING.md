# TASK W550: author G06's resource missions and J14's HUD and worn equipment as whole rows, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w550` that Root created there from the shared commit named in QUEUE row W550 |
| Decision | Root decision R794 (QUEUE row W550), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W547](TASK-W547-E01-ROUTE-AUTHORING.md) applies, including literal `require` gates tested through the real matcher, idle priority, no window and no JVM: W548 runs round 14's native sessions now |
| Sources | [W532](records/W532.md) with `planning-w532/STEP-MAP.json` (all G06 and J14 keys) and `planning-w532/ROUND11-PLAN.md` (tasks A17 and A28); [W547](records/W547.md) and [W536](records/W536.md) as models; the step texts in [CAMPAIGN-CHECKLISTS-G](records/CAMPAIGN-CHECKLISTS-G.md) (G06) and [CAMPAIGN-CHECKLISTS-J](records/CAMPAIGN-CHECKLISTS-J.md) (J14); the earlier rounds' G06 and J14 sessions and judgments; round 11's tools under `phase2/authoring-w533/round-11/tools/` and W542's parted video in `phase2/authoring-w542/round-13/tools/` (read and copy only); C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w550/`, with row files, scenarios, requests, scripts, tests and an `INTEGRATION.md`, which Root will add to a later round. Tracked: the record `docs/work/v1.8.0-root-queue/records/W550.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **00:30** local time on 2026-12-01 |

## Why

G06 steps 2 to 6 and J14 steps 1, 2, 3, 4, 7 and 8 are open (W532 tasks A17 and A28).

## What to do

1. **Read C6 first** for each step: the ordinary player path and the server state a readback can check. Cite files and
   lines in `authoring-w550/STATE.md`. Never force a state.
2. **G06 as a whole row**, steps 1 to 7 in order, on one copied world, for the survey, asteroid and gas-giant
   resource missions:
   - launch and start each selected mission from its terminal, with progress and status read back from the registry
     (step 2);
   - select each target on the star map and match it to the body's mission or instance context (step 3);
   - frame the logical asteroid instance and reward selection and the gas-giant target context (step 4);
   - exercise failure, cancellation and expiry separately, each with its own readable feedback and no false success
     (step 5);
   - claim the completed mission with a single server payout (step 6).

   Never fabricate travel to an asteroid; record any step C6 cannot reach by ordinary means as a finding.
3. **J14 as a whole row**, steps 1 to 8 in order:
   - present every status and gauge extreme from server-authoritative equipment and rocket state (step 1);
   - capture each panel in English and Chinese at GUI scales 1 to 6 while resizing the window (step 2);
   - move each X and Y anchor through offsets of plus and minus 4,096 (step 3);
   - change the client HUD configuration in place and record its config-change log (step 4);
   - ride the rocket through its states (step 7);
   - view the worn jetpack, tank and visor from all sides with armour, sneaking and elytra (step 8).

   Steps 5 and 6 run as the row has them.
4. **Every reply check is literal**, as in W547, with a real-matcher test per `require`. Long clips use the parted
   video.
5. **Estimate**, **check** (dry validator on the new rows, round 11's operator tests against your own copy, your tests,
   at idle priority) and **inventory** (`authoring-w550/delivery-inputs.json`).
6. **Record:**
   - the readbacks with their source lines;
   - the rows;
   - every finding;
   - the estimates;
   - the commands you ran;
   - `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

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
