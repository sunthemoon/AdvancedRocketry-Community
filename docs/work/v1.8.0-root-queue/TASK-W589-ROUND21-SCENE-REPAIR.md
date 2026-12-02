# TASK W589: supply the vanilla blocks that round 21's clicks expect, without starting the game

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w589` that Root created there from the shared commit named in QUEUE row W589. Round 21's tools are bound to this path |
| Decision | Root decision R879 (QUEUE row W589), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | Round 21 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w586/round-21/`, identified by W588's inventory `w588/delivery-inputs.json` (`08f9033749b93329237bc2474e9bb6765d250b1f0d116c8acf440608cfc9c496`), with W588's audit in `w588/` (`audit-round-21.json.gz`, `corrections.json.gz`, `unresolved-round-21.json.gz`); W588's copies in `phase2/authoring-w588/round-20-corrected/`; W588's record on branch `codex/v1.8.0-w588` (`docs/work/v1.8.0-root-queue/records/W588.md`); [W578](records/W578.md), [W571](records/W571.md), [W582](records/W582.md); C6's source under `src/` (read only) |
| Outputs | Round 21 changed in place, with your notes, originals and new inventory in `round-21/w589/`; repaired copies for round 20's rows in `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w589/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W589.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **16:00** local time on 2026-12-02 |

## Why

W588 made the pre-click target readbacks name the block each click actually hits. At 64 sites in round 21 (32 in I08)
and 248 in round 20's copies (220 in G06), the old readback named a block that is air in the scene. Some of those
clicks expect a vanilla block the scene never places: G06's `g06-w584-s0-s02-craft-silicon_wafer-1` clicks toward
`2 150 12` and then requires a crafting screen, but its world has no crafting table there. A truthful readback
cannot open that screen, so the session would still stop. Round 21 has not run yet.

## What to do

1. **Classify every named-air site** in W588's round 21 audit, and in round 20's copies, by what the request does after
   the click: which block or screen it requires (for example a crafting table's screen or a placed block's state).
   Use the request's own later guards and expectations, never a guess.
2. **Where the scene never supplies a vanilla block that the request requires,** add the minimal preparation before
   the click's teleport, as A02's own requests already do with `setblock ... minecraft:iron_block`: one `setblock` of
   that vanilla block at the position the request expects, followed by one read-only guard that it is there. Then the
   W588 readback names that block again. Justify each position from the request's pose, facing point and later
   guards, and say why C6 or the authored world does not provide it.
   - Supply only vanilla blocks. Never place a mod block, give an item, edit NBT, change a pose, hand, wait, guard,
     attempt count or timeout, or retry a click.
   - If a site needs anything else, leave it unchanged and list it with the reason.
3. **Round 21:** change its files in place. Keep the originals under `round-21/w589/originals/`, record every before
   and after SHA-256, and write the new whole-round inventory `round-21/w589/delivery-inputs.json`.
   **Round 20:** write repaired copies, based on W588's copies, in `authoring-w589/`. Never write inside round 20.
4. **Check** at idle priority, because round 20 runs on this machine:
   - round 21's dry validator with the command check and W588's target lint: zero rejections;
   - W586's real-loader proof and tests, W588's tests and your tests;
   - the three dry checks and the 246 harness tests;
   - W556's checker on every changed request.
5. **Record:** the classification counts per row, each repair with its justification, every site left unchanged with
   its reason, the commands you ran and `python -B scripts/validate_repository.py` with `Summary:` showing
   `0 failed`.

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
