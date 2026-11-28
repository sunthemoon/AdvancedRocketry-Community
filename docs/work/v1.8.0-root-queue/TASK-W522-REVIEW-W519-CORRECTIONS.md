# TASK W522: review W519's corrections of W517's label rule independently

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w522`, branch `codex/v1.8.0-w522` from the shared branch |
| Decision | Root decision R754 (QUEUE rows W519 and W522), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Under review | The seven fix commits on `codex/v1.8.0-w517` from `b44030148` to `367b96a06`: `756155c20`, `759c89ffc`, `050a7ef35`, `023597568`, `e04d71cbb`, `722ea5913` and `367b96a06`. W519's record is `docs/work/v1.8.0-root-queue/records/W519.md` in commit `bc63ec9d6`. Read them with `git log`, `git show` and `git diff` in this worktree, which shares the repository. Another session may add a commit to that branch while you work; review only these commits |
| Sources | [TASK W519](TASK-W519-FIX-W518-TEXT-FINDINGS.md), [W518](records/W518.md) (findings F1 to F7), [TASK W517](TASK-W517-FIX-ROUND8-TEXT-FINDINGS.md), `records/W517.md` and `records/W504.md` on that branch, W518's probe in `D:/GitHub/ARCE-Task-Evidence/root-queue/W518/` (read only), and the code under `src/` |
| Outputs | The record `docs/work/v1.8.0-root-queue/records/W522.md` only |
| Time | Deliver by **13:00** |

## Why

W518 found that W517's label rule cut or rearranged text that fitted. W519 corrected it with a more involved rule and a
button wrapper that reads two vanilla fields by reflection. The candidate decision (R716) should rest on corrections
that someone other than their author has read.

## What to check

1. **Each finding is closed.** For F1 to F6 of W518, say whether the commits close it, with file and line, and test
   W518's own probe cases against the new code. Name any case that is still wrong.
2. **Nothing new breaks.** For the new label rule in `BoundedTextLayout`: text that fits, a trailing value group with
   its label, interior values, times, coordinates, namespaced and digit-bearing identifiers, Chinese text, surrogate
   pairs, very narrow spaces and empty strings. Name any input where it throws, loops, cuts inside a value or an
   identifier, or produces a line wider than its space at scale 1.
3. **The button wrapper.** `ScreenText` reads `Button.onPress` and `Button.createNarration` by reflection, with
   the Forge runtime names `f_93717_` and `f_252416_`. Check those names against Forge 1.20.1's mappings, say what
   happens in a production client if the lookup fails, and whether a plainer design (no reflection) would do the same.
   Check that press, enabled and visible state, tooltips and narration still work for every screen that uses it.
4. **The HUD and reserved rows.** Compact and unfit HUD panels draw every measured row as at `d03a6588c`, normal
   panels are unchanged, and no screen loses a status row. `noticeBounds()` and the drawn rows agree.
5. **Tests.** Each new test fails without its fix, and no existing assertion was weakened, deleted or given a wider
   tolerance. Say what a test checks that a real font would not.
6. **Boundaries.** No save schema, network format, permission, service logic or ADR change; common and server code
   do not reference client classes; English and Chinese stay in step.
7. You may run targeted unit tests with `gradlew.bat --offline test --tests '<class>'`, holding the heavy-JVM lock as
   WORKER-RULES says and releasing it by 21:00. Another worker may hold the lock; wait for it rather than skip the
   run. A full build is not needed; W519 and hosted CI run it.

## Outputs

The record lists:
- each commit with a verdict: sound, sound after a named fix, or wrong;
- each W518 finding with closed, partly closed or open;
- each new finding, with file, line, a concrete case and its severity;
- the commands and their results;
- the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not change the code under review or any file outside your record.
- Do not start a Minecraft client. Release the heavy-JVM lock by 21:00, because tonight's client run takes the
  machine from 23:30.
- Run Python only as `python -B <script file>`. Never pipe a heredoc into `python -`, and leave no process running
  when you finish. Remove any export you make before you finish.
- Never close, change or block a program you did not start.
- Commit the record on your branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
