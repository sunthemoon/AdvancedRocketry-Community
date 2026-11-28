# TASK W518: review W517's screen-text fixes and its C07 reading independently

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w518`, branch `codex/v1.8.0-w518` from the shared branch |
| Decision | Root decision R750 (QUEUE rows W517 and W518), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Under review | The two fix commits on `codex/v1.8.0-w517`, against `d03a6588c`: `afc45590d` (Station Orientation Controller button labels) and `937ccb009` (one rule for labels wider than their space). W517's record is `docs/work/v1.8.0-root-queue/records/W517.md` in commit `b44030148`. Read them with `git log`, `git show` and `git diff` in this worktree, which shares the repository |
| Sources | [TASK W517](TASK-W517-FIX-ROUND8-TEXT-FINDINGS.md), QUEUE rows W514 (R747) and W517 (R749), [W514](records/W514.md), [W515](records/W515.md) and the round-08 frames and C07 receipts they cite (read only, under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w500/round-08/`, sealed), `records/W504.md` on branch `codex/v1.8.0-w504` (below W517's commits) for the life-support HUD placement that W517 builds on, [W487](records/W487.md) for the language rule, and the C6 code under `src/` |
| Outputs | The record `docs/work/v1.8.0-root-queue/records/W518.md` only |
| Time | Deliver by **12:00** |

## Why

`src/` stays frozen at C6 for the campaign (R600). A Codex session prepared these fixes on an unmerged branch, so that
the candidate decision after phase 2's first full pass rests on tested changes (R716). Review them independently
before Root relies on them.

## What to check, commit by commit

1. **Matches the task.** The change does what TASK W517 asks, no more. Note every change outside the files W517's
   record names, and every behavior that changed where no text overflowed before.
2. **Correct.** Name any input, locale, GUI scale, screen size or state in which a fix is wrong, with file and line:
   - the orientation buttons with Minecraft's real default and Unicode fonts in English and Chinese, at GUI scales 1
     to 4 and at the window sizes where those scales apply, and whether the panel still holds every control;
   - the label rule in `BoundedTextLayout` and `ScreenText`: which text it keeps, moves or drops, signed and decimal
     numbers, ranges, units, reason codes, Chinese text, very narrow spaces, and text that fitted before;
   - the button wrapper: press, enabled and visible state, tooltips that screens set before or after a label
     change, narration and keyboard focus;
   - each changed screen, in particular the Precision Assembler's three label spans and the life-support HUD in
     every placement mode W504 introduced, with and without a screen open;
   - values and slot numbers stay whole everywhere.
3. **Tests.** Each new test fails without its fix: read it against the code before the fix. Say what a test checks
   that a real font or screen would not. No existing assertion was weakened, deleted or given a wider tolerance.
4. **Boundaries.** No save schema, network format, permission, service logic or ADR change. Common and server code
   do not reference client classes. English and Chinese stay in step, and the generated language files match their
   providers.
5. **C07.** Read W517's C07 section against C6's precision assembler menu, slots and handlers and the sealed request
   and results. Say whether its reading holds, and whether any source line shows a product cause or an operator
   cause that W517 missed.
6. You may run targeted unit tests with `gradlew.bat --offline test --tests '<class>'`, holding the heavy-JVM lock
   as WORKER-RULES says and releasing it by 21:00. A full build is not needed; hosted CI runs it on the branch.

## Outputs

The record lists:
- each commit with a verdict: sound, sound after a named fix, or wrong;
- each finding, with file, line, a concrete case and its severity;
- the C07 verdict;
- the commands and their results;
- the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not change the code under review or any file outside your record.
- Do not start a Minecraft client. Release the heavy-JVM lock by 21:00, because tonight's client run takes the
  machine from 23:30.
- Never write inside the round folders, the authoring folders or the judgment packages.
- Run Python only as `python -B <script file>`. Never pipe a heredoc into `python -`, and leave no process running
  when you finish.
- Never close, change or block a program you did not start.
- Commit the record on your branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
