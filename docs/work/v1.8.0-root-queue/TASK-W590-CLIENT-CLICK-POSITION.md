# TASK W590: stop real pointer events from replacing the harness's posted click position

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w590` that Root created there from the shared commit named in QUEUE row W590 |
| Decision | Root decision R881 (QUEUE row W590), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Write scope | `scripts/campaign_client/` and its tests under `tests/`, plus the record `docs/work/v1.8.0-root-queue/records/W590.md`. Nothing under `src/` |
| Sources | [W587](records/W587.md) section 3 and `phase2/analysis-w587/` (E01's misplaced click, F-W587-03); [W573](records/W573.md) and [W566](records/W566.md) (earlier click analyses); `scripts/campaign_client/input.py` and the rest of the client; the evidence of round 20's `e01-w584-s0` under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w584/round-20/` (read only). Public documentation is allowed as in the worker rules: name every page you use, and put no private data in a query |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **15:00** local time on 2026-12-02 |

## Why

W587 proved that in round 20's `e01-w584-s0` one posted put-back click landed in slot 13, the slot under the window
centre, instead of its target. The client posts a mouse move, then a foreground call, then the button messages
(`input.py` lines 65 to 80), and nothing keeps the real desktop cursor from producing its own mouse move at the
window centre in between. 466 of round 20's and 783 of round 21's requests left-click inside an open screen. A
misplaced click can make any of them fail, and it may explain some of the scattered click failures W573 could not
attribute.

## What to do

1. **Find the mechanism.** From the client's code, Minecraft's and GLFW's handling of window messages, and Windows'
   documented behaviour, list every step in the click path that can make the game see the real cursor position
   instead of the posted one: for example a foreground or activation call, a cursor-mode change or a synthesized move.
   Match the result to E01's evidence.
2. **Fix it with the smallest change**, so that the position the game uses for each button event is the posted
   one. For example, finish every foreground call before the posted move, and post the move again immediately before
   each button message. Keep every pacing guard, check and timeout. Move the real desktop cursor only if no other fix
   works; if so, explain why, keep it inside the harness's own window and restore it after.
3. **Test it.** Add tests that fake the Windows calls and prove the new order, including a negative control that
   fails on the old order. Every tracked test must run on Linux, where the repository checks run. Run the 246 harness
   tests and your tests.
4. **Name what a round must update.** List every test, pin or hash in round 20's
   (`phase2/authoring-w584/round-20/`) and round 21's (`phase2/authoring-w586/round-21/`) inputs that pins a file you
   change, by source, AST or hash, so that Root can update them before the next round. Change neither round.
5. **Record:** the mechanism with its sources, the change, the tests, that list, the commands you ran and
   `python -B scripts/validate_repository.py` with `Summary:` showing `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/`.
- Never write inside any round folder, the authoring folders, the planning, analysis or judgment packages. Never touch
  round 20's worker, its processes or the heavy-JVM lock. Round 20 uses the client checked out in
  `D:/GitHub/arce-v180-w509`; never change that worktree.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit on the branch in the style of AGENTS.md section 6, the code and the record as separate commits. Do not push.
- The last line of your answer is the path of the record.
