# TASK W547: author E01's research and Mars-Venus route as one whole row, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w547` that Root created there from the shared commit named in QUEUE row W547 |
| Decision | Root decision R790 (QUEUE row W547), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W544](TASK-W544-A02-CORE-FLOW-AUTHORING.md) applies, including idle priority, no window and no JVM |
| Sources | [W532](records/W532.md) with `planning-w532/STEP-MAP.json` (all E01 keys) and `planning-w532/ROUND11-PLAN.md` (tasks A09, A10 and A11); [W544](records/W544.md) and [W536](records/W536.md) as models; R787's lesson in QUEUE row W546: every `require` is a literal match against the real reply, in singular and plural wording; the step texts in [CAMPAIGN-CHECKLISTS-E](records/CAMPAIGN-CHECKLISTS-E.md) (E01); the earlier rounds' E01 sessions and judgments; round 11's tools under `phase2/authoring-w533/round-11/tools/` and W542's parted video in `phase2/authoring-w542/round-13/tools/` (both read and copy only); C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w547/`, with row files, scenarios, requests, scripts, tests and an `INTEGRATION.md`, which Root will add to a later round. Tracked: the record `docs/work/v1.8.0-root-queue/records/W547.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **23:30** local time on 2026-11-30 |

## Why

E01 steps 2 to 14 are open. The row covers the Mars and Venus research missions and their claims, a launch from the
console's star map to Mars, the terrain and environment there, the return and the flight to Venus, and two
same-copy restarts with a return between them. Only one continuous chain on one copied world meets it (W532 tasks
A09 to A11).

## What to do

1. **Read C6 first.** For every step, find the ordinary player path through blocks, menus, items and hand actions,
   and the server state a readback can check. Cover the research package and chip, the claim after 200 ticks with
   its first-discovery net 20, the star map and Use surface, the fuel quote and debit, the body and terrain identity,
   and the environment and HUD. Cite files and lines in `authoring-w547/STATE.md`. Never force a state.
2. **One continuous row, steps 1 to 14 in order, on one copied world**, across saved-copy sessions where a restart is
   required (steps 10, 11 and 13). Step 1 passed in an earlier round; run it again as part of the chain.
3. **Every reply check is literal.** Before writing a `require`, find the real reply text: the vanilla message key or
   C6's source string. Match it as literal text that covers every wording the same state can print. For each
   `require`, add a test through the real matcher of `scripts/campaign_client/`.
4. **Long clips** use W542's parted video, so note every span over 14 seconds.
5. **Estimate**, **check** (dry validator on the new row, round 11's operator tests against your own copy, your
   tests, at idle priority) and **inventory** (`authoring-w547/delivery-inputs.json`), as W544 did.
6. **Record:**
   - the readbacks with their source lines;
   - the row;
   - every finding, including any step C6 cannot reach by ordinary means;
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
