# TASK W524: review W523's settled label rule, button factory and fit cache independently

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w524`, branch `codex/v1.8.0-w524` from the shared branch |
| Decision | Root decision R757 (QUEUE rows W523 and W524), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Under review | The commits on `codex/v1.8.0-w517` from `b1a97e850` to `f57368137`: `accd39a39` (the token-safe rule), `8ba174c2f`, `78dac7431`, `23aa796d6`, `d9ac5fded` (the fit cache), `cad22183e` (the button factory), `0fdab443c`, `93de51906` (the changed overflow assertion), `3e7a359f1` (one CJK token before a trailing value), and W523's record in `166186f7b` and `f57368137`. Read them with `git log`, `git show` and `git diff` in this worktree, which shares the repository |
| Sources | [TASK W523](TASK-W523-FIX-W522-LABEL-FINDINGS.md) with its R756 amendment (the rule is stated there), [W522](records/W522.md), [W518](records/W518.md), W522's probes in `D:/GitHub/ARCE-Task-Evidence/root-queue/W522/` (read only), and the code under `src/` |
| Outputs | The record `docs/work/v1.8.0-root-queue/records/W524.md` only |
| Time | Deliver by **14:00** |

## Why

The label rule has been corrected twice after independent reviews (W518, W522). W523 rewrote it, replaced the
reflective button wrapper with a factory and added a cache. The candidate decision (R716) should rest on a version that
someone other than its author has read.

## What to check

1. **The rule as TASK W523 states it.** Run W518's and W522's probe cases and the committed language files in both
   languages at narrow widths against `f57368137`. Name any input where the output scales although shortening would
   fit, adds '...' with nothing dropped, is '...' alone, cuts inside a value, a time, a coordinate or an identifier,
   moves a value away from its label, or is wider than its space after scaling. Include CJK text with and without
   spaces, the doubled K13 strings and the orientation labels.
2. **W522's N1 to N8.** Say for each whether it is closed, with file and line.
3. **The button factory.** Every former `fitButton` caller now uses it: press receives the visible button, enabled and
   visible state, tooltips set by screens, narration and a fitting label drawn as vanilla still work. No reflection
   remains.
4. **The fit cache.** Its key covers everything that changes the result (text, style, width, font, continuation,
   resource reload); it cannot show a stale or another label's text; its size is bounded; it is not shared across
   screens in a way that leaks.
5. **Tests.** No test that existed at `d03a6588c` changed. The two assertions under R756 changed only as the amendment
   allows. Each new test fails without its fix, by W523's red runs.
6. **Boundaries.** Client code and tests only; no save schema, network format, permission, service logic or ADR change;
   English and Chinese stay in step.
7. You may run targeted unit tests with `gradlew.bat --offline test --tests '<class>'`, holding the heavy-JVM lock as
   WORKER-RULES says and releasing it by 21:00. A full build is not needed; W523 and hosted CI run it.

## Outputs

The record lists each commit with a verdict (sound, sound after a named fix, or wrong), each of N1 to N8 with closed,
partly closed or open, each new finding with file, line, a concrete case and its severity, the commands and their
results, and the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not change the code under review or any file outside your record.
- Do not start a Minecraft client. Release the heavy-JVM lock by 21:00, because tonight's client run takes the
  machine from 23:30.
- Run Python only as `python -B <script file>`. Never pipe anything into `python -`, and leave no process running when
  you finish. Remove any export you make before you finish.
- Never close, change or block a program you did not start.
- Commit the record on your branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
