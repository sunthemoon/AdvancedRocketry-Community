# TASK W525: close W524's label findings on the fix branch

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w517`, branch `codex/v1.8.0-w517` at `f57368137`, which holds the unmerged fixes of W493, W504, W507, W517, W519, W521 and W523. Add your commits on top; do not rewrite history |
| Branch note | This branch predates this task and the records W522 and W524. Read them at their absolute paths under `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/`. In your record, link only to files that exist on this branch, and name this task and those records as code spans |
| Decision | Root decision R759 (QUEUE row W525), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | `records/W524.md` (findings F1 to F7, with file, line and probe cases), TASK W523 with its R756 amendment at its absolute path (the rule), `records/W523.md` on this branch, W524's probes in `D:/GitHub/ARCE-Task-Evidence/root-queue/W524/` (read only), and the code under `src/` |
| Outputs | One commit per item below, each with its tests; the record `docs/work/v1.8.0-root-queue/records/W525.md` |
| When | Root starts this task only after round 09's client run (W516) has ended, so that no build competes with the native sessions. Deliver within eight hours of your start. Hold the heavy-JVM lock for Gradle as WORKER-RULES says, and release it as soon as your runs end |

## Why

`src/` stays frozen at C6 for the campaign (R600), and fixes are prepared on unmerged branches for the candidate
decision (R716). W524 found that the settled label rule treats Chinese text differently from English where a value
follows a full-width colon, still shrinks a whole line when the first word holds a hyphen or punctuation, and has three
small latent faults.

## What to fix

1. **F1, the full-width colon.** Treat '：' (U+FF1A) as ':' wherever the rule reads a label before a number or marks an
   identifier, so a Chinese string keeps the same trailing value or range that its English string keeps. Test the 45
   committed strings that end in such a value in both languages at widths 46 to 156: the Chinese output keeps its final
   value or range whenever the English output keeps it.
2. **F2, the first word.** Cut the first token by character unless it contains a digit, a colon (either form), an
   underscore or a namespace, instead of scaling the whole text. Test W524's cases ('NON-BREATHABLE ATMOSPHERE' in 78
   pixels, 'Titanium-Iridium Alloy Ingot', 'Non-breathable', 'Jackhammer: disabled', 'Confirm: this removes blocks')
   and extend `LabelRuleTest` so that a whole-text scale is checked against "shortening would fit" too.
3. **F3, values with their parts.** Keep a number together with a unit that follows it, and numbers joined by ', ', '/'
   or '-' (a coordinate list or a range), as one token, so that no output cuts between the parts of one value or keeps a
   number without its unit. Test W524's cases ('Storage: -1234, 64, 7654, slot 12', 'Altitude 120.5 km above the 2nd
   planet surface', 'Stored 500 mB / 1000 mB in the main tank', '12 t / 12 FE/t', the Chinese time case) and that
   no output ends in four dots.
4. **F5, very narrow spaces.** In a space too narrow for one character with '...', scale the first character with
   '...' rather than the whole text, as the rule already does for a space narrower than '...'.
5. **F6, long numeric tokens.** The rule must not recurse without bound: for example do not run the number pattern on a
   token longer than 64 characters, which then stays one whole token. Test W524's 3,787-character case on a thread with
   a 1 MiB stack.
6. **F7, the font switch.** `ScreenActionMessages`' long-lived holder must not reuse a fit after vanilla's Force Unicode
   Font option changes the glyphs without a resource reload: give it a new `ScreenText` per screen or invalidate its
   fits when that option changes. Test it.

W524's F4 (the one token kept before a trailing value can be a separator) is accepted as the R756 rule and is not
changed. Do not change anything else in the rule.

## Tests and checks

- A unit test for each item that fails on `f57368137`; report each red run before its fix.
- Do not delete, weaken or rewrite any test that existed at `b44030148`. A test that W519 or W523 added on this branch
  may be extended, and changed only where it asserts the behaviour an item above corrects; name each such change in the
  record with the old and the new assertion.
- Under the heavy-JVM lock: `gradlew.bat --offline clean build` (the full unit suite must pass). Only client label code
  and client tests change, so `runData` and `runGameTestServer` need not run; say so in the record.
- `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Boundaries

- Client code and its tests only. No save schema, network format, permission, service logic or ADR change.
- English and Chinese stay in step, and no language string changes in place.
- Keep `afc45590d`, the W521 fixture commit and the button factory as they are.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Never write inside the round folders, the authoring folders or the judgment packages.
- Do not start a Minecraft client. Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe anything into `python -`, and
  leave no process running when you finish. Remove any export or copy you make before you finish.
- Commit on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
