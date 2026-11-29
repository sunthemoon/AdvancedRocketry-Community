# TASK W531: author H06's device operations and effects scene, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w503`, on the new branch `codex/v1.8.0-w531` that Root created there from the shared branch |
| Decision | Root decision R769 (QUEUE row W531), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W491](TASK-W491-PRESENTMON-AND-HULL-AUTHORING.md) and the tasks it names applies, above all R690's per-step scoring and the ban on starting any client, server or other JVM |
| Sources | [W528](records/W528.md) (need N8), [W529](records/W529.md) (its `w529/H06-N8.md`), [W527](records/W527.md), [W487](records/W487.md), [W491](records/W491.md) and the checklists `records/CAMPAIGN-CHECKLISTS-*.md`; round 09's H06 evidence and step results under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w512/round-09/` (sealed); round 10's tools under `phase2/authoring-w527/round-10/tools/`, which W530 is running now (read and copy only); C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w531/`, with row files, scenarios, requests, scripts and tests in round 10's formats, which Root will add to a later round. Tracked: the record `docs/work/v1.8.0-root-queue/records/W531.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **14:00** local time on 2026-11-30 |

## Why

H06 steps 1 to 4 are NOT_RUN. Round 09 opened each endgame device's idle screen, but no scene selects and links a
target with its danger confirmation (step 1), confirms a valid operation and compares its progress, effects and
completion with server state (step 2), shows each refused operation beside active effects (step 3), or runs the
laser, black-hole generator, gravity controller, elevator and railgun together in view (step 4, W528's N8). W529
found that the devices sit idle at different positions and dimensions in the K16 fixture and that each needs its
real conditions (for example a committed station, ownership, a formed structure and fuel for the black-hole
generator) to start.

## What to do, in this order

1. **Read the devices in C6.** For each of the five devices, find in C6's source how a player starts it through its
   ordinary screen: the menu actions, the resources, power or fuel, the targets or destinations, the danger
   confirmation, the server conditions that refuse an operation, and the state a readback can check. Cite the files
   and lines in `authoring-w531/DEVICES.md`. Never plan to force a state with NBT, a debug command or a test hook.
2. **One disposable scene.** Author a fixture copy and staging (W481's loaded-ground staging) in which all five are
   formed and in view from one viewpoint, with what each needs to run supplied by ordinary means. If one cannot be
   placed or started that way, record why as a finding and author the other four.
3. **Steps 1 to 3, in all six cells** (English and Chinese at GUI scales 2, 3 and 4): for each device, select or link
   a target and pass its danger confirmation through the screen (step 1); confirm a valid operation and read back its
   progress and completion from the server while frames show the effects (step 2); and trigger its refused operation
   while the others run, framing the failure text (step 3).
4. **Step 4.** With all available effects running together, capture native frames and one ten-minute PresentMon span
   in round 10's capture format, with two paired baselines at the same viewpoint and W529's readings before and after.
5. **Keep round 10's contracts.** Use round 10's request, screen-assertion, nested-close, qualification-gate and
   W529-reading formats unchanged. Fresh labels only.
6. **Estimate** each new segment's minutes as W527 did.
7. **Check:** run the dry validator on the new rows, round 10's operator tests against your copy, and tests of your
   own for the new scenes. Write `authoring-w531/delivery-inputs.json` with every file, its size and SHA-256.
8. **Record:** each device's start and refusal path with its source lines; the scene; every finding; the estimates;
   the commands; the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show
   `0 failed`. Write paths outside Git as code spans, not links.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Make no change under
  `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`.
- Never write inside rounds 01 to 10, the other authoring folders, the analysis or judgment packages. W530 is running
  round 10 now: never touch its files, processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
