# TASK W517: fix round 08's screen-text findings on the fix branch and read C07's input finding

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w517`, branch `codex/v1.8.0-w517` that Root created from `codex/v1.8.0-w507` at `d03a6588c`, which holds W493's, W504's and W507's fixes |
| Branch note | This branch predates this task and the records W508, W514 and W515. Read them at their absolute paths under `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/`. In your record, link only to files that exist on this branch, and name this task and those records as code spans |
| Decision | Root decision R749 (QUEUE row W517), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | `records/W514.md` (Proposed VISUAL_FAIL, Visual defects and Points for Root), `records/W508.md`, `records/W515.md` and its `w515/ATTRIBUTION.md`, the round-08 frames named there (read only, under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w500/round-08/`, sealed), [W487](records/W487.md) for the form of a fix proposal, and the code under `src/` |
| Outputs | One commit per fix on the branch, each with its tests; the record `docs/work/v1.8.0-root-queue/records/W517.md` |
| Time | Deliver by **14:00** local time. If you run Gradle, hold the heavy-JVM lock as WORKER-RULES says and release it by **21:00**, because tonight's client run takes the machine from 23:30 |

## Why

`src/` stays frozen at C6 for the campaign (R600). Fixes for product defects found in phase 2 are prepared on
unmerged branches, so that the candidate decision after phase 2's first full pass rests on tested changes (R716).
W514 judged round 08's frames and found two text defects that no fix covers yet (R747).

## What to fix

1. **Station Orientation Controller's narrow buttons.** On ordinary text the two narrow buttons at the right of each
   row lose their sign or their degree mark: at GUI scale 2 they read '-15' and '+15' with no degree mark, in English
   at scale 3 both read '15' with the sign cut to a dot, and in Chinese at scale 4 both read '15°', so a row's two
   buttons look alike (I08 step 5). Frames: `i08-r6-s5/.../i08-r6-s5-s02-station-orientation-controller-12-station-2eaed245.png`,
   `i08-r6-s1/.../i08-r6-s1-s01-station-orientation-controller-12-station-2bd321e2.png` and
   `i08-r6-s0/.../i08-r6-s0-s01-station-orientation-controller-12-station-d6dce1f2.png` (full paths in W514). Make
   every button label fit its button at GUI scales 1 to 4 in English and Chinese with the sign always visible, and
   test it.
2. **Long strings drawn over the labels beside them.** With the K13 long-text pack the Precision Assembler screen
   prints its doubled header label over the FE and OUTPUT labels, its title runs past the panel's right border, and
   the atmosphere panel's text runs out of its panel (C06 step 6); in I08's long-text cells titles, status lines and
   button labels run out of their panels on most screens (W514's I08 defects). Give the mod's screens one rule for a
   label wider than its space: it is shortened to fit, with an ellipsis, and the full text stays available, for
   example in a tooltip. Apply it to titles, section labels, status lines and button labels, keep values and slot
   numbers whole, and test the rule and its use on the Precision Assembler screen and the atmosphere panel.

## What to read and report (no fix unless the cause is in the product)

3. **C07's second precision input.** In round 08 cell 4 (`c07-r6-s4/results.jsonl:36`), item 5 of
   `arce_precision_resources` was absent where `advanced_circuit` was expected. W515 found that C6 writes five inputs
   then two outputs and that item 5 is right after one batch, but the failure frame shows iron in input 0, the
   boards still on the cursor and input 1 empty. Read C6's precision assembler menu and slots, and the scene's clicks
   in that request, and say why the boards did not enter input 1. If the cause is in the product (a slot that
   refuses a valid item, or a click path that loses it), fix it with a test. If it is the scene's click, report the
   operator cause with source lines for Root and change nothing.

## Boundaries

- No save schema, network format, permission, service logic or ADR change. If a fix needs one, stop that fix and
  report why.
- English and Chinese stay in step, and the generated language files match their providers. A text generated before
  v1.8 changes only through a new v1.8 key, as W487 explains.
- Do not touch the fixes already on the branch, other than to keep their tests passing.

## Tests and checks

- A unit test for each fix that fails without it.
- Under the heavy-JVM lock: `gradlew.bat --offline clean build`, then `runData` followed by `git diff --exit-code`,
  then `runGameTestServer`. Report each result, and release the lock by 21:00.
- `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Never write inside the round folders, the authoring folders or the judgment packages.
- Do not start a Minecraft client. Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
