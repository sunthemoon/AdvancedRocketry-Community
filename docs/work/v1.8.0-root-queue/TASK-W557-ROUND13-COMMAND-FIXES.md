# TASK W557: fix round 13's rejected commands with W556's checker, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w505`, on the new branch `codex/v1.8.0-w557` that Root created there from W554's commit `3c091e909`. Round 13's tools are bound to this path |
| Decision | Root decision R805 (QUEUE row W557), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W554](TASK-W554-ROUND13-REFUSAL-RULE.md) applies. Run at idle priority and open no window: W553 runs round 15 now |
| Sources | Round 13 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w542/round-13/`, identified by `w554/delivery-inputs.json` (SHA-256 `2078d679b369620ccf86515a3753cf46dbc4d685a00267deed55da7a35b91967`); W556's package `phase2/authoring-w556/`, identified by its `delivery-inputs.json`, above all its command checker, `command-report.md` and corrected B06 route commands (record `docs/work/v1.8.0-root-queue/records/W556.md` on branch `codex/v1.8.0-w556`); C6's source (read only), above all `PlanetaryRouteCommands.java` |
| Outputs | Round 13's changed files in place under `round-13/`, with your notes and a new full inventory in `round-13/w557/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W557.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **03:00** local time on 2026-12-01 |

## Why

W556's offline command checker found faults that would stop round 13, which starts at 22:00 on 2026-12-01:
- **A02, eight commands:** `item replace entity ArceTester1 inventory.27` to `inventory.34`. Vanilla accepts
  `inventory.0` to `inventory.26`, with `hotbar.0` to `hotbar.8` for the hotbar.
- **A02, one command, and E01, four commands:** namespaced route IDs such as `arce celestial route
  advancedrocketrycommunity:earth_moon`. C6 registers an unqualified route ID (`PlanetaryRouteCommands.java:22-25`).

## What to do

1. **Verify first.** Check round 13 against W554's inventory, and W556's checker files against W556's inventory.
2. **Copy W556's checker into round 13** and add it to round 13's dry checks, so that a rejected command fails the dry
   check. Test that it rejects the original faulty commands and accepts the corrected ones.
3. **Fix A02's slots.** Change them so that each supplied stack lands in a valid, empty slot with the same item and
   count. Update any readback that names the slot to the same slot. Prove with a test that every supplied item, count
   and later reference stays the same.
4. **Fix the route IDs** in A02 and E01 to C6's unqualified form, as W556 did for B06. The literal reply checks stay
   the same; C6 prints the namespaced ID in its reply.
5. **Run the checker over every round-13 row** (C04, I04, A02 and E01) and fix any other rejected command the same way,
   with tests. List every change.
6. **Check** at idle priority:
   - the dry validator: exit 2, with structural PASS;
   - the 364 operator tests;
   - W554's 3,106 tests;
   - your tests;
   - the three dry checks and the new command check;
   - the 246 harness tests.
7. **Inventory and record.** Write `w557/delivery-inputs.json`, listing every changed file with its reason. Record
   the fixes, the checker's result over all rows (it must be zero rejections), the commands you ran and `python -B
   scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). A fix must keep the same scene,
  items and proof. Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside rounds 01 to 12, 14 or 15, the other authoring folders other than round 13, or the planning,
  analysis or judgment packages. Never touch W553's files, processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
