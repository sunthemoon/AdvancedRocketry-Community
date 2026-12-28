# W619 — Keep the workstation notice clear of the HUD

Version: v1.8.0. Root: Codex. Status: client patch on W616; hosted and native checks pending.

[W616](TASK-W616-WORKSTATION-INSTALL-FEEDBACK.md) provides a
server explanation for installing with no module. At 640 by
360 logical pixels the open screen draws that line near the
bottom of the window. The same text can be read on the
dimmed action bar, and the bright copy crosses the background
hotbar. The actual container slots remain usable.

## Scope

Use `D:/GitHub/arce-v180-w619`, branch
`codex/v1.8.0-w619-workstation-notice`, based on W616
`093964a898277b219193905faa8c4eff2ffc732f`. Limit product
changes to the existing client notice layout and rendering
for the workstation's missing-module message in
`ScreenNoticeLayout.java` and `ScreenActionMessages.java`.
Add focused checks in `MachineScreenLayoutTest.java`.
Root owns this task, queue, implementation log, handoff,
status and the separate comparison records. Keep the frozen
C6 source, W616 captures, language, other screen messages,
client events, server logic and inventory untouched.

## Checks

Check the bounds of the panel, logical action-bar line,
hotbar and notice across both tested window sizes and the
native fullscreen pair. Preserve text access on small
windows. Test both languages, the branch regression and
real screen captures. A single server notification and a
single visible line are different observations. No existing
native case, version decision or Gate approval transfers.

## Client comparison

Commit `cf1375d855172337234bc77e47b5d0c26227ec1e` limits the
exception to the exact unmodified translated message on
the suit workstation screen. A wide view places the opaque
notice over the dim action bar, leaving at least 52 logical
pixels for the HUD. Where there is not enough room below
the panel, the notice stays above the panel. The original
placement, color and visibility rules apply to other messages.

A standalone `javac --release 17` and `java` probe using JDK
17.0.7 checked 903 layouts at heights 240 through 540.
At 427 × 240 the top remains 0. At 640 × 360 the top moves
from 336 to 284. These checks do not measure text drawn
in the live game. Three additional JUnit cases cover the
translation identity, panel and HUD boundaries and the
two localized messages at GUI scales 2, 3 and 4.

[Hosted regression](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52377199023)
started on this commit. Verify its artifact before preparing
new native comparisons. No W616 capture is evidence for W619.
