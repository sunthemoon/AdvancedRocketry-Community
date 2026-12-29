# W622 — Rolling Machine tooltip viewport edge

Version: v1.8.0. Root: Codex. Status: in progress.

## Observation and scope

[W621](TASK-W621-ROLLING-PROGRESS-TOOLTIP.md#five-profile-review)
resolved the competing progress tooltips. In the English
K13 progress frame at 1920 × 1080 and GUI scale 4,
the last bright glyph pixel of the first line is at
x=1911. The background continues to x=1919 with no
vertical right border. The text remains legible.

Use `D:/GitHub/arce-v180-w622` on
`codex/v1.8.0-w622-rolling-tooltip-edge` from
`0c8b9e9e2b8806a7d0af574fb3a41bed03eacf71`. This is
separate from the C6 quarry input q622. Limit changes
to `RollingMachineScreen.java` and `MachineScreenLayoutTest.java`.
Root maintains the task, queue, handoff, status,
implementation log and external test evidence.

## Checks and exclusions

Check the available width and tooltip position on both
sides of the cursor, including the observed frame. Keep
the complete progress value and optional recipe hint
together. Check translation wrapping, ordinary short
labels and all original click bounds. Verify a new build
on the affected profile and a default control. Preserve
all prior observations; do not replay W621.

No change to recipes, JEI routing, the cost caption,
translation packs, shared panel rendering, the server,
persistence, C6 product sources or release decisions.

- Frame: `D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes/w621-rolling-progress/native/c07-w621-s2/terminal-evidence/w621-2-progress.png`.
- SHA-256: `41ff3194b9e1e52562bc44e5f6b1694312c098778b5c43d002227f9da41c1fa3`.

## Isolated layout correction

Commit `89fb172c5774fe49e5e53ae4e772b74347b862ba`
uses the font's styled line splitter on each message.
It budgets the larger side of the cursor, reserving
12 GUI pixels for the cursor offset and five for the
frame and margin. The default positioner still handles
vertical placement. For horizontal placement it sees
the usable right edge rather than the end of the screen.

At scale 4, a 206-pixel line starting at GUI x=273
would end at 479 in a 480-wide viewport. That fits the
text but not its frame. The new layout places the line
to the left of x=261. A shorter 110-pixel line still
opens on the right. The click rectangle, menu values,
translations, recipe adapter and cost card are unchanged.

`gradlew.bat --offline --no-daemon --max-workers=2 --console=plain test`
with the nine focused filters passed 53 tests with no
failure, error or skip. The two added tests cover the
observed edge, short text and the full progress value
with both languages at four widths and four pointer
positions. `verify_w622_focus.py` checked all nine XML
reports and inspected the compiled panel and optional
JEI handlers with `javap -p -c`. The headless metrics
are not visual approval.

- Evidence: `D:/GitHub/ARCE-Task-Evidence/root-queue/W622-rolling-tooltip-edge/focused-evidence`.
- Seal: `ec509f6555359b95ef376cf40a55f2d43b6dee189a5a165da8d20185be93f18c`.
- [Hosted run 52519377781](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52519377781) and new client review are pending.
