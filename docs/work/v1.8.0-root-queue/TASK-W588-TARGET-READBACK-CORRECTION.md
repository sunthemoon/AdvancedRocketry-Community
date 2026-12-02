# TASK W588: correct the pre-click target readbacks that name the wrong block, without starting the game

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w588` that Root created there from the shared commit named in QUEUE row W588. Round 21's tools are bound to this path |
| Decision | Root decision R876 (QUEUE row W588), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | Round 20 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w584/round-20/`, still running: read only its inputs and the finished sessions `a02-w584-s0/` and `g06-w584-s0/`; round 21 under `phase2/authoring-w586/round-21/` with its inventory `w586/delivery-inputs.json` (`9c7d342714624c87a7789cc09ee27bdca3e7d521d2ce505628f562ae32e7a671`); the records of [W575](records/W575.md) (the target readbacks and lint, R844), [W584](records/W584.md) and [W586](records/W586.md); C6's source under `src/` (read only) |
| Outputs | Round 21 corrected in place, with your notes, originals and new inventory in `round-21/w588/`; corrected copies of round 20's affected requests in `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w588/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W588.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **14:00** local time on 2026-12-02 |

## Why

Before each click after a teleport, W575's readback (R844) requires the clicked block to exist. In round 20 it named
the wrong block twice:

- `a02-w584-s0-s02-place-earned-machine` op 19 requires `42 150 34` not to be air. Ops 1 and 2 had just confirmed that
  spot is air and set the support block at `42 149 34`, and the teleport faces that support block. The click places
  the electrolyser at `42 150 34`, so the readback names the placement destination, not the block the crosshair hits.
- `g06-w584-s0-s02-craft-silicon_wafer-1` requires `2 150 12` not to be air, and it is air in G06's scene.

W584 added about 1,700 readbacks and W586 about 2,388 with the same classifier, so round 21 may stop the same way.

## What to do

1. **Find the rule.** From W575's classifier and C6's and vanilla's pick semantics, state which block a crosshair
   click hits from a given pose and facing point. For a placement click that is the supporting face's block, never the
   destination. Explain both round 20 failures with evidence lines.
2. **Check every readback** in round 21's inputs and in round 20's inputs: compute the block the click actually hits,
   from the teleport pose and facing point against the scene's block state at that moment (the scenario's own
   `setblock`, `fill` and placement operations and its world fixture). List each readback that names a different
   block, or a block that is air at that moment.
3. **Correct them.** Each corrected readback stays one read-only existence check of the block the click hits, with the
   same attempts, interval and timeout. Never remove a readback, change a pose, hand, wait or guard, or retry a click.
   If the hit block cannot be determined from the inputs, leave that readback unchanged and list it.
   - Round 21: change its files in place. Keep the originals under `round-21/w588/originals/`, record every before and
     after SHA-256, and write the new inventory `round-21/w588/delivery-inputs.json` covering the whole round.
   - Round 20: write corrected copies of its affected requests in `authoring-w588/` for a later round. Never write
     inside round 20.
4. **Fix the lint** so that it rejects the A02 pattern: a placement click whose readback names the destination. Add
   tests for both round 20 failures and negative controls.
5. **Check** at idle priority, because round 20 runs on this machine:
   - round 21's dry validator with the command check and the corrected target lint: zero rejections;
   - round 21's own tests, including W586's real-loader proof;
   - the three dry checks and the 246 harness tests;
   - your tests;
   - W556's checker on every changed request.
6. **Record:** the rule with its sources, the counts per row, each correction class, the unresolved readbacks, the
   commands you ran and `python -B scripts/validate_repository.py` with `Summary:` showing `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside round 20, any sealed round, the other authoring folders, the planning, analysis or judgment
  packages. Never touch round 20's worker or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
