# TASK W536: author A13's interfaces and B06's destination pack as whole rows, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w505`, on the new branch `codex/v1.8.0-w536` that Root created there from the shared commit named in QUEUE row W536 |
| Decision | Root decision R776 (QUEUE row W536), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W534](TASK-W534-D04-D06-RESTART-AUTHORING.md) applies, including its idle-priority rule and its ban on starting any client, server or other JVM |
| Sources | [W532](records/W532.md) with `planning-w532/STEP-MAP.json` (all A13 and B06 keys) and `planning-w532/ROUND11-PLAN.md` (tasks A04 and A05); [W534](records/W534.md) as the model of an additive whole-row package; the step texts in [CAMPAIGN-CHECKLISTS-A](records/CAMPAIGN-CHECKLISTS-A.md) (A13) and [CAMPAIGN-CHECKLISTS-B](records/CAMPAIGN-CHECKLISTS-B.md) (B06); the earlier rounds' A13 and B06 sessions, frames and step results, and the judgments that left them open ([W482](records/W482.md), [W485](records/W485.md), [W514](records/W514.md)); round 10's tools under `phase2/authoring-w527/round-10/tools/` (read and copy only, through `round-10/w529/delivery-inputs.json`); C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w536/`, with row files, scenarios, requests, scripts and tests in round 10's formats and an `INTEGRATION.md` like W534's, which Root will add to round 12. Tracked: the record `docs/work/v1.8.0-root-queue/records/W536.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **20:00** local time on 2026-11-30 |

## Why

A13 steps 2 to 5 and B06 steps 2, 3, 4, 5 and 7 are open, and W532 classed them as needing authoring (R772,
R773). A13 step 1 and B06 step 1 need only rebinding and run with the whole row. B06 steps 6 and 8 are FAIL
(F-W482 findings) and stay FAIL; run them again as the row says, but do not try to make them pass.

## What to do, in this order

1. **A13 as a whole row**, steps 1 to 5 in order:
   - Cover the five production interfaces that the checklist and W532's task A04 name: the electrolyser, oxygen,
     rocket, station and satellite or research screens. Use K16's copied scene with each machine formed and
     supplied by ordinary means.
   - Cover all six display cells: English and Chinese at GUI scales 2, 3 and 4, with the window modes the checklist
     records. Use native full screen where a cell requires it, with W494's pointer gate.
   - For each interface and cell, take these readbacks and frames:
     - open the interface and frame its labels, numbers, tooltips (hovered) and controls (step 2);
     - press its recorded valid control and read back that the server state changed exactly once (step 3);
     - trigger its recorded invalid state and frame the reason (step 4).
   - Keep every frame label for the native review (step 5).
2. **B06 as a whole row**, steps 1 to 8 in order, on one copied world with K06's coherent valid pack and an owned,
   legal rocket:
   - Frame the destination interface on the Earth/Moon route (step 1).
   - Select the unknown or removed destination and the locked route, and frame their refusals. Read back that no
     launch, fallback or asset loss happened (steps 2 and 3).
   - Install the valid `test_mars` data-only pack. Issue `reload` the way earlier rounds' B06 sessions did, and read
     back the new body and routes (steps 4 and 5).
   - Run steps 6 and 8 as written.
   - Complete the old Earth/Moon selection and launch with exact target and cost readbacks (step 7).
3. **Read C6 first.** For every readback, cite the source files and lines in `authoring-w536/STATE.md`. Never plan to
   force a state with NBT, a debug command or a test hook. If C6 cannot reach a step by ordinary means, record why as
   a finding and author the rest.
4. **Keep round 10's contracts.** Use round 10's request, screen-assertion, nested-close, qualification-gate and
   restart formats unchanged, with fresh labels only.
5. **Estimate** each new segment's minutes from W532's `TIMING-BASIS.json`.
6. **Check.** At idle priority, run the dry validator on the new rows, round 10's operator tests against your own copy,
   and tests of your own for the new scenes. Write `authoring-w536/delivery-inputs.json` with every file, its size and
   SHA-256.
7. **Record:**
   - the readbacks with their source lines;
   - the rows;
   - every finding;
   - the estimates;
   - the commands you ran;
   - the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

   Write paths outside Git as code spans, not links.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Make no change under
  `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`.
- Never write inside rounds 01 to 11, the other authoring folders, the planning, analysis or judgment packages. W530
  is running round 10: never touch its files, processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
