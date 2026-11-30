# TASK W559: author I07's hulls, models and resource fallbacks as one whole row, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w559` that Root created there from the shared commit named in QUEUE row W559 |
| Decision | Root decision R808 (QUEUE row W559), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W547](TASK-W547-E01-ROUTE-AUTHORING.md) applies: literal `require` gates tested through the real matcher, idle priority, no window and no JVM, because W553 runs round 15 now. Also run W556's offline command checker (`phase2/authoring-w556/`) over every request you write; it must reject nothing |
| Sources | [W532](records/W532.md) with `planning-w532/STEP-MAP.json` (all I07 keys) and `planning-w532/ROUND11-PLAN.md` (tasks A23, A24 and A25); [W556](records/W556.md) (the checker); [W552](records/W552.md)'s census (`phase2/authoring-w552/`); the step texts in [CAMPAIGN-CHECKLISTS-I](records/CAMPAIGN-CHECKLISTS-I.md) (I07); round 09's and round 11's I07 sessions, W515's fixed hulls and the judgments that left them open; round 11's tools and W542's parted video (read and copy only); C6's source and assets under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w559/`, with row files, scenarios, requests, scripts, tests and an `INTEGRATION.md`, which Root will add to a later round. Tracked: the record `docs/work/v1.8.0-root-queue/records/W559.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **04:30** local time on 2026-12-01 |

## Why

I07 steps 1, 2, 7, 8, 9, 13, 14 and 15 are open (W532 tasks A23 to A25). Round 09 and round 11 covered parts of the
row in separate scenes.

## What to do

1. **Read C6 first.** For each step, find the ordinary placement, formation and action path and the server state a
   readback can check. Cover the six hulls (black-hole generator, orbital laser drill, normal precision assembler,
   railgun, rolling machine, surface elevator anchor), the elevator capsule's lifecycle, the mono, bipropellant and
   nuclear motors and their facings, `basic_laser_gun`'s hand and display transforms, the worn armour and components,
   and the project's resource fallbacks. Cite files and lines in `authoring-w559/STATE.md`. Never force a state.
2. **One whole row, steps 1 to 15 in order**, with separate saved copies where a step needs separate runs:
   - **Step 1:** form each hull in every supported orientation.
   - **Step 2:** walk around and through the elevator platform, and frame all six hulls from every side.
   - **Step 7:** start, cancel and commit elevator rides, remove an endpoint and change Level, with the capsule
     readbacks.
   - **Step 8:** view both mono and both bipropellant motors placed, next to tanks and pad surfaces, and assembled on
     rockets.
   - **Step 9:** view the nuclear nozzle in all six facings.
   - **Step 13:** hold and use `basic_laser_gun` in both hands, then frame its GUI, ground, fixed and head views.
   - **Step 14:** inspect the armour and worn component fit from all sides, sneaking and with elytra.
   - **Step 15:** press F3+T, reconnect, and exercise the approved missing-primary-resource packs.

   The other steps run as the row has them. Step 6 stays FAIL.
3. **Every reply check is literal** and tested through the real matcher. Every command must pass W556's checker. Long
   clips use the parted video.
4. **Estimate**, **check** (dry validator on the new row, round 11's operator tests against your own copy, your tests,
   the command checker, at idle priority) and **inventory** (`authoring-w559/delivery-inputs.json`).
5. **Record:**
   - the readbacks with their source lines;
   - the row;
   - every finding;
   - the checker's result;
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
