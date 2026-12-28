# W619 — Keep the workstation notice clear of the HUD

Version: v1.8.0. Root: Codex. Status: hosted artifact and roster verified; six native comparisons prepared.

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

## Artifact inspection

The hosted build on December 29 passed 6,879 tests across
1,231 suites with no skips, errors or failures. All three
new layout checks and both earlier workstation checks ran.
DataGen was clean twice, including untracked files. The
provenance check ties the 6,703-member JAR to this commit.

The first comparison expected two classes and the nested
bounds record to change. It stopped on a fourth member,
`MissionPayload.class`. Comparing that class to W616 found
the exact reverse of the previously recorded permitted-type
reordering. Its source is identical. Its first 1,069 bytes
are identical, and the last six encode the same three
indices in order 13, 9, 11 instead of 9, 13, 11.
The eight line-number entries in `ScreenNoticeLayout$Bounds`
move from source line 51 to 58 with no other byte changes.
`verify_w619_hosted.py --build` now checks the exact two
hash pairs, source comparisons, positions and bytes. Only
`ScreenNoticeLayout` and `ScreenActionMessages` change
beyond metadata. No member was added or removed.

Evidence under `D:/GitHub/ARCE-Task-Evidence/root-queue`:

- `W619-workstation-notice/probe-evidence`:
  `aaeaa70a2a27261521e302e84ea3edc15c5d17ff40e1aa2faf494c8f1485514c`.
- `W619-workstation-notice-hosted-52377199023/verified-build`:
  `d5acbeb37b0920ee3543f7cd82f9bd4fbac10fab6c019c1e839a6dc2fb400140`.
- JAR: `d36f110c7844469848de219c385cbd171f9a891e0966e639734fd643c0a78024`.
- `verify_w619_game_tests.py --runtime`, `verified-gametest-runtime`:
  `f6ca386b443f75261e540c2b7887a77d0617b133ecf24f3c32e4c69278e0166a`.

The runtime identity includes the exact release JAR. It does
not by itself establish a successful native GameTest run.

## Hosted GameTests

[Run 52377199023](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52377199023)
completed on the first attempt. `verify_w619_game_tests.py --union`
matched the tested commit and runtime digest, zero native
exits, all four inventories and all executed cases to W616.
The shard counts are 406, 647, 407 and 429. All 1,889 tests
in 826 batches completed. The empty-install case remains
in shard 2 only. The independent raw-log audit counted
3, 3, 1 and 3 overload messages within the existing limits.
After the 90-tick warmup, the vent fixture completed
6,000 passes with final counters 16, 16 and 0. Peak block
inspections were 112; none occurred in measured passes.
No acceptance decision follows from the hosted run.

- Runtime bundle: `c92c53017e927ae2a250ec98b385e6b8f1a382fc0ce3cc32b252ef3a561abaef`.
- `W619-workstation-notice-hosted-52377199023/verified-native-union`:
  `9d7cf81ce442248e32ba877e6c4d0a20515583db7907800101f078c3584fe1b6`.

## Screen comparison input

`prepare_w619_a13.py --prepare` checks the exact hosted JAR,
the prior workstation GameTest, the sealed round-22 inputs,
the original K16/v2 source and the six no-JEI profiles.
It verified 612 commands in 46 authored groups and 100 fixed
requests. The dated slot follows the q619 desktop schedule.
No quarry world transfers. Each launch uses its own copy.

`test_w619_a13.py --seal`, `test_w619_dispatch.py` and
`test_w619_review.py` passed 20, 14 and seven checks.
The live controls must establish the screen transitions,
unchanged installed tank, display profile and rendered text
independently. Compare the new refusal band with the same
locale and scale in W616 after reviewing the full frames.

Directory: `D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes/w619-a13-workstation`.

- Admission: `cbec198ac899ccbd5b3374f872581c55a37e12c3691a936822997e57e055568e`.
- Offline: `19dff52d9cf381393909cba15739f53bfa613ff7d91249a443b1edf97b3b2cc8`.
- Control tests: `4de64290bbbfeaf072db085696053503f9e6440d7b98e80c441919e0d16cf2c3`.
- Dispatch tests: `2a1aa63d0d0b1bb7f6b0904c68f8f79f0ec53e92a379017231c1f5d916ca6b48`.
- Frame reader tests: `1706c02ec1b5bbd14b9cd6380508e0b8316ba5510a57f6fbb04b02af1b48f02f`.
