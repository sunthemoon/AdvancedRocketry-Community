# TASK W523: settle the label rule after W522's review and drop the button reflection

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w517`, branch `codex/v1.8.0-w517` at `b1a97e850`, which holds the unmerged fixes of W493, W504, W507, W517, W519 and W521. Add your commits on top; do not rewrite history |
| Branch note | This branch predates this task and the records W518 and W522. Read them at their absolute paths under `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/`. In your record, link only to files that exist on this branch, and name this task and those records as code spans |
| Decision | Root decision R755 (QUEUE row W523), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | `records/W522.md` (findings N1 to N8 and the button wrapper section), `records/W518.md`, `records/W519.md` on this branch, TASK W519 and TASK W517 at their absolute paths in the shared checkout, W522's probes in `D:/GitHub/ARCE-Task-Evidence/root-queue/W522/` (read only), and the code under `src/` |
| Outputs | One commit per item below, each with its tests; the record `docs/work/v1.8.0-root-queue/records/W523.md` |
| Time | Deliver by **16:00** local time. Hold the heavy-JVM lock for Gradle as WORKER-RULES says and release it by **21:00**, because tonight's client run takes the machine from 23:30 |

## Why

`src/` stays frozen at C6 for the campaign (R600), and fixes are prepared on unmerged branches for the candidate
decision (R716). W519 stopped values from moving, but W522 found that its rule now shrinks whole lines that could have
been shortened, adds an ellipsis where nothing is missing, and can leave a label as '...' alone. This task settles the
rule so that it is simple to state and test, and removes a failure mode that only a production client could show.

## The rule to implement

For a single line in a space of a given width, with the font's own widths:

1. If the text fits, draw it unchanged.
2. Otherwise keep a protected tail: a trailing stable reason code, and a trailing value group (a number with its unit,
   a counter, a range or a time) together with the word just before it, only when that group ends the text.
3. Drop whole tokens from the end of the rest, where a token boundary is whitespace or the boundary of a CJK
   character, and draw the kept prefix, '...' and the protected tail. Never cut inside a token that contains a digit,
   a colon, an underscore or a namespace, so a value, a time, a coordinate or an identifier is either whole or gone.
4. If not even the first token fits, and that token is plain prose (letters only), cut it by character, as the old
   rule did, rather than leave '...' alone.
5. Never add '...' when nothing was dropped: if the only way to fit is to keep all the text, scale the whole text
   without an ellipsis.
6. Scale only when the protected tail with '...' alone does not fit. Do not scale otherwise.

This closes N1, N2, N3 and N4. Keep W519's guarantees: no value moves away from its label, fitting text draws exactly
as at `d03a6588c`, and reserved rows wrap before the last one is shortened.

## Other items

1. **N5.** The two rocket cargo screens draw their status rows 10 pixels apart, as at `d03a6588c`.
2. **N6.** Add a test that calls the real cargo and research screen adapters, as `StationWrappedRenderingTest` does
   for the station, and fails on `b44030148`.
3. **N7.** `SolarArrayScreen` and `CombustionGeneratorScreen` show one tooltip at a time, through the panel tooltip
   dispatch the Precision Assembler uses.
4. **N8.** The rule's cost on long text without spaces stays bounded: for example keep the last result per label and
   width, or bound the patterns. Test that a 1,000-character Chinese line is fitted in well under a millisecond after
   the first call or in bounded time on every call.
5. **The button wrapper.** Replace the reflective copy of `Button.onPress` and `Button.createNarration` with a factory
   that takes the label, the press handler and the bounds and builds the wrapper directly, with no reflection, as
   W522 describes. Every present caller of `fitButton` moves to it; behaviour stays as W522 lists it (the handler
   receives the visible button, a screen tooltip survives a message change, narration reads the full label, a fitting
   label draws as vanilla). Remove the reflection code and its Forge runtime names.

## Tests and checks

- A unit test for each item that fails on `b1a97e850`; report each red run before its fix. Include W518's and W522's
  probe cases for the rule, both languages, and the committed language files at narrow widths: no output may scale
  where shortening would fit, add '...' with nothing dropped, be '...' alone, or cut inside a value or identifier.
- Do not delete, weaken or rewrite any test that existed at `b44030148`. Root's ruling under R755: a test that W519
  added on this unmerged branch (its six new classes and `TextRenderFixture`) and that asserts the behaviour W522 calls
  wrong, for example `LabelValuePositionTest` demanding a scaled whole sentence at 12 pixels, may be changed to assert
  the rule above, and only that far. Name each such change in your record with the old and the new assertion. Keep
  every other assertion of those classes.
- Under the heavy-JVM lock: `gradlew.bat --offline clean build`, then `runData` followed by `git diff --exit-code`,
  then `runGameTestServer` and `python -B scripts/check_gametest_log.py build/gametest/logs/latest.log`. Report each
  result, and release the lock by 21:00.
- `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Boundaries

- Client code and its tests only. No save schema, network format, permission, service logic or ADR change.
- English and Chinese stay in step, and no language string changes in place.
- Keep `afc45590d` and the W521 fixture commit as they are.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Never write inside the round folders, the authoring folders or the judgment packages.
- Do not start a Minecraft client. Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish. Remove any export or copy you make before you finish; if Windows long
  paths block a removal, use a `\\?\` path prefix with PowerShell's `Remove-Item` on your own export only.
- Commit on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.

## Amendment (Root decision R756, 2026-11-29 11:10)

W523 delivered at 11:09 with two failing assertions from tests that W517 added on this branch in `937ccb009`. Root's
ruling on each:

1. `ScreenLabelOverflowTest.shortenedLabelsAlwaysHaveAnEllipsisAndRetainCompleteValues` (line 28) requires every
   number of the source to appear in the shortened line, which is W517's superseded rule and the cause of W522's N1.
   Change only that loop so that it asserts the settled rule: every digit run kept in the line is a whole number of the
   source, in the source's order, and a trailing value group and a trailing reason code are kept. Keep the ellipsis,
   the width and the reason-code assertions. Name the change in the record with the old and the new assertion.
2. `ScreenLabelRenderingTest.buttonsFitTheirPaddingKeepFullMessagesAndStillInvokeTheirActionAfterLabelChanges`
   (line 85) stays as it is. The rule is what changes: in CJK text, the protected word before a trailing value group is
   at most one token under rule 3's boundaries (one CJK character), not the whole unspaced run, so the prose before it
   can still be shortened and the line keeps '...', the sign and the value. Add a test with the K13 doubled Chinese
   orientation labels and the case of that assertion.

Then run the six new classes, `LabelValuePositionTest`, `ScreenLabelOverflowTest`, `ScreenLabelRenderingTest` and
`gradlew.bat --offline clean build` under the heavy-JVM lock (the full unit suite must pass), and
`python -B scripts/validate_repository.py`. `runData` and `runGameTestServer` need not be repeated, because only
client label code and client tests change; say so in the record. Commit each change on its own, update the record's
status and results, and release the lock by 21:00.
