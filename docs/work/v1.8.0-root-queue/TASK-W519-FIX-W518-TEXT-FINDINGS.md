# TASK W519: correct W517's label rule after W518's review

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w517`, branch `codex/v1.8.0-w517` at `b44030148`, which holds W493's, W504's, W507's and W517's fixes. Add your commits on top; do not rewrite history |
| Branch note | This branch predates this task and the records W518 and W514. Read them at their absolute paths under `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/`. In your record, link only to files that exist on this branch, and name this task and those records as code spans |
| Decision | Root decision R751 (QUEUE row W519), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | `records/W518.md` (findings F1 to F7, with file, line and probe cases), `records/W517.md` on this branch, `records/W504.md` on this branch for the HUD placement, `records/W514.md`, TASK W517 at `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W517-FIX-ROUND8-TEXT-FINDINGS.md`, W518's probe in `D:/GitHub/ARCE-Task-Evidence/root-queue/W518/` (read only), and the code under `src/` |
| Outputs | One commit per finding group below, each with its tests; the record `docs/work/v1.8.0-root-queue/records/W519.md` |
| Time | Deliver by **13:00** local time. If you run Gradle, hold the heavy-JVM lock as WORKER-RULES says and release it by **21:00**, because tonight's client run takes the machine from 23:30 |

## Why

`src/` stays frozen at C6 for the campaign (R600), and fixes are prepared on unmerged branches for the candidate
decision (R716). W518 reviewed W517's commit `937ccb009` independently and found that, beside fixing real overflow,
it cuts or rearranges text that players could read whole before. TASK W517's rule still stands: a label wider than its
space is shortened with an ellipsis and the full text stays available. These corrections make it apply only where text
really does not fit, and keep everything else as it was at `d03a6588c`.

## What to fix

1. **The life-support HUD (F1, and the HUD part of F6).** Restore the compact-mode drawing of `d03a6588c`: in compact
   and unfit placement every wrapped line is drawn, as W504 measured it. Remove the HUD tooltip hook on
   `ScreenEvent.Render.Post`. In normal placement the panel is as wide as its text, so nothing changes there. Test a
   compact panel with long text in both languages: every wrapped line is drawn whole, and the test fails on
   `937ccb009`.
2. **Reserved rows (F2).** Where a screen reserves several rows for a status or notice, the text wraps into them as at
   `d03a6588c`. Only when it needs more rows than reserved is the last reserved row shortened with the ellipsis, its
   trailing reason code kept, and the full text on hover. Restore the wrapped rows on the station controller (lines
   and status), both rocket cargo screens and the research controller, and keep `noticeBounds()` and
   `StationControllerLayoutTest` in agreement with what is drawn. This also covers `BlackHoleGeneratorScreen`,
   `OrbitalLaserDrillScreen` and `SatelliteBuilderScreen` through `ScreenText.wrapped`. Test, with the repository's
   font-advance model and the committed language files, that every station, cargo and research status that fitted
   its reserved rows at `d03a6588c` is drawn whole in English and Chinese.
3. **Values stay where they stand (F3).** The rule never moves a value away from its label and never cuts inside a
   number or an identifier. Shorten the prose at a word or character boundary from the end; keep a trailing value
   group (a number with its unit, a counter, a range, a time such as 12:30) and a trailing reason code whole after the
   ellipsis. Match a number only between word boundaries, so 'X:-1234567', '12:30' and 'Station 3f2a9c7e' are never
   split. If the kept tail alone does not fit, the present scaling stays. Test W518's probe cases: 'Burn time 30 s
   remaining in the current batch', 'Tier 2 rocket needs 4 engines and 16 tanks here', 'Position X:-1234567 Y:64
   Z:7654321 in the overworld', 'Countdown 12:30', 'Station 3f2a9c7e' and the station cooldown status, in narrow
   spaces: no output may hold a value without its label or a part of a number or identifier.
4. **Text that fits looks as before (F4).** A label that fits draws exactly as at `d03a6588c`: the same position,
   alignment, colour and shadow. Button labels keep vanilla's shadow and vertical position. The Precision Assembler's
   OUTPUT label stays right-aligned at x=230 when it fits. The Precision Assembler and Rolling Machine status lines
   and the rocket countdown keep their shadow, and a status line that was scaled to fit before may still be scaled
   rather than cut. Test that a fitting label and a fitting button label produce the same draw call as at
   `d03a6588c`.
5. **The button wrapper (F5) and duplicate tooltips (F6).** The wrapper keeps a tooltip set on the builder, passes the
   visible button to the press handler, and a later message change does not remove a tooltip the screen set; a
   shortened label without a screen tooltip shows its full text. One tooltip is drawn at a time: the rocket monitor
   does not show the same text twice, and on the Precision Assembler the diagnostic zone's tooltip and a shortened
   line's tooltip do not overlap. Test each.

Fix the tests that W518 calls blind (F7) only by adding tests. Do not delete, weaken or rewrite an existing test.

## Boundaries

- No save schema, network format, permission, service logic or ADR change. If a fix needs one, stop that fix and
  report why.
- English and Chinese stay in step, and the generated language files match their providers. No language string
  changes in place.
- Keep `afc45590d` (the orientation buttons) as it is. Do not change W493's, W504's or W507's fixes, other than to keep
  their tests passing.
- C07 is not part of this task.

## Tests and checks

- A unit test for each fix that fails on `b44030148`. Report each red run before its fix.
- Under the heavy-JVM lock: `gradlew.bat --offline clean build`, then `runData` followed by `git diff --exit-code`,
  then `runGameTestServer` and `python -B scripts/check_gametest_log.py build/gametest/logs/latest.log`. Report each
  result, and release the lock by 21:00.
- `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Never write inside the round folders, the authoring folders or the judgment packages.
- Do not start a Minecraft client. Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
