# W608 — Bound Precision Assembler labels

- Version: v1.8.0; owner and integrator: Codex.
- Worktree: `D:/GitHub/arce-v180-w608`, branch
  `codex/v1.8.0-w608-precision-label-bounds`, based on the exact
  W604 commit `595c783d9ffe9098fa0df85026743c2f7e1c8539`.
- Input: [the S46 K13 capture](records/W601.md#r1277-verify-the-native-s46-result-and-retain-the-long-text-defect).

Give the title, inventory heading, input and output headers, and status
labels explicit bounds so the original long-language fixture does not
overlap the FE label, the slot frames or panel edges. Keep the full
translated label recoverable on hover if it does not fit. Retain
diagnostic coordinates and the original energy and progress tooltips.

Write scope: `PrecisionAssemblerScreen.java`, its existing `ScreenText`
helper only as needed to retrieve abbreviated labels for tooltip
wrapping, and `MachineScreenLayoutTest.java`. Do not change slot
geometry, recipes, translations, packs, networks, public IDs,
server-side state, files from other agents, or the frozen C6 binary.
Warp action buttons and further I08 leaves are separate work.

Exercise disjoint header bounds and long English and Chinese samples
with the existing bounded-line fitter in the linked test class. Verify
the exact pushed commit in the normal hosted regression. A fresh
real-GPU check on the resulting candidate must reproduce the K13
scale-2 S46 case and confirm label containment and readable hover text.
Check default English and Chinese as controls and confirm the same
behavior at scales 3 and 4 in fitting viewports. A healthy build or
successful recipe does not clear the visual finding.

## Implementation and evidence

The tool-denied, single-turn AGY 1.5.24 review used the public
screen source only. Its conversation is
`3826573a-a390-4ab2-9bc8-effec259d73a`; the review in
`D:/GitHub/ARCE-Task-Evidence/root-queue/layout-r1279-review/review-evidence`
is sealed as `2a831befb0e23924a493305815e77eff0999198b6d720c01dad0e5c6c463a165`.
It is a static opinion, not a test result. The screen uses the
existing bounded-line fitter and gives the FE gauge its own
header space. Only a shortened label exposes its full text on
hover; for an abbreviated diagnostic reason the tooltip can
still show the diagnostic location on its own line.

The implementation and geometry tests are pushed as
`b7b59f278d1919b6ab72de0e6aade4a858ee8802`. Whitespace and
static estimates pass: the default input, output and title
strings fit the assigned English and Chinese widths, while
the extended samples exceed those widths. The
[hosted regression](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/47483192469)
finishes its build job on this exact commit: 6,768 unit tests
pass, including the new long-text test, and both DataGen
worktrees are clean.

The verified hosted JAR is
`39555067d177bdaa39925693d6efec1c30685d6ed8c19a40d85742dd185fbc2d`.
The first binary audit correctly rejects a Windows-to-hosted
comparison as a label-only delta. Comparing the two original
hosted packages by their GitHub artifact digests leaves only the
four expected client classes changed; all 1,938 asset and data
members are byte-identical. The independently verified build
evidence at `root-queue/W608-layout-hosted-47483192469/verified-build`
is sealed as `8bd0c025b692bbf777f7232e2ff7aa33199975d38a1984f3bbf8b406ed0ba18c`.
This is a build and packaged-byte result, not the GameTest
matrix result or a rendered visual pass.

The offline replay plan in
`w604-solar-recipes/w608-visual-plan-evidence` has seal
`a40db82f3b785c099ab11de616e69409be016ab6f5ce1c681d745075a3eca237`.
It keeps the full original 15-group S46 manufacturing and JEI
sequence and adds only read-only cursor and frame samples while the
assembler is open. The five other cases use the original precision
input prefix: K13 English scale 3, K13 Chinese scales 2 and 4,
and default English and Chinese scale 2 without K13. Every case
starts independently from the verified S8 save, produces no
save, and needs a human review of the native frames.

## First native result

The admitted replay at `w604-solar-recipes/w608-layout-rt` is
sealed as `71f4f3d738f3e76367dbb2446a40d2cbfd51d56e98670b352fceec6f392b6c89`.
It takes only desktop time from q606's verified stop. The full
S46 replay runs the exact W608 JAR on an RTX 3070 Laptop GPU.
It completes all 15 authored groups and 26 wire requests, with
both exits zero, the genuine JEI recipe confirmed and no export.
Its terminal seal is
`22d6ebd869faa621e0706c81fb35eb998558831c1a5de41e078cb623f12af97c`.

At 1280×720, K13 English, scale 2, the native captures show the
title, FE, input, output and status text inside their assigned
regions without label overlap; the shortened labels recover their
full text on hover. The energy tooltip remains readable. The
progress hover still shows two overlapping messages. The JEI
recipe click area and the assembler progress hover are registered
over the same rectangle. Keep that issue open without counting
this scoped label result as the complete UI acceptance. The frame
review at `w608-layout-rt/native/i08-w596-s46/visual-review-evidence`
is sealed as
`dc564f0021715b4acd6cb23d221daf1ce195d8256f8ffac4a173f51dc64d751f`.

The layout controls run serially under controller PID 27652,
each after verified closure and the 90-second cooldown.
S47, the separate K13 English scale-3 prefix, completes all 7
groups and 11 requests. Manual review confirms the same label
bounds and full-text hover and reproduces the progress overlap
with the “Show Recipes” tooltip. Its terminal and visual seals
are `5f0739fcb4094222e0549f8f63f32b7ffacc94ef896acf4926a3731f7d752c6b`
and `b4091220f2fbc486c41da96e6e4ff077a5d67a422a96f422e2d0b668ae354b47`.
S49, the K13 Chinese scale-2 prefix, also completes 7 groups
and 11 requests. The complete Chinese title and input label fit
and do not need duplicate tooltips. The abbreviated output label
reveals its complete translation on hover. Its terminal and
visual seals are
`182babadcd0e611e1c573a813f68a181d36c88e70b86e22eea36f0da8e5c89e8`
and `e34470bf18f48ce81f23e56e944676edd46389641c458bd9a3fa548af40710c4`.
The Chinese scale-4 S51 case reports a connection timeout
before the identity gate sees the player. No precision command
or visual check runs. The client logs no Forge handshake
receives and the server logs no replies after sending sequences
0–22, as in the earlier q605 stop; there is not yet a cause
attribution. S51's terminal is sealed as
`7b18163dffe0241a38e08d39830f5fb452be3ada4c52c30255cf9e46ae3d66ad`
and its separately checked timeout frame and log comparison as
`eebc46014d010aa39636e95366818fcf49faf812488ed1f809b15c57c1f9bc8a`.
The controller stops, leaving both default-language controls
unrun. C6 and the original text fixture are unchanged.

The hosted GameTest union independently matches all four shard
reports with the sealed runtime bundle and the W608 release
JAR. All 1,888 cases execute once with no failure. The union
seal in `root-queue/W608-layout-hosted-47483192469/verified-native-union`
is `767354dec13be6b42f463ec4199cc2fddd1c2ed578e576378bca6c39582fe1bd`.
This automated result does not close the tooltip finding or
the visual matrix.

## Remaining native label controls

The original S51 timeout above is retained. A fresh, independently
prepared runtime in `w604-solar-recipes/w608-layout-r2` replays S51, S52
and S55 from the same original S8 source and W608 JAR, with no changes
to the native actions, assertions, coordinates, JEI or text fixture.
Only the absolute scenario paths move. Its offline seal is
`bbfda9eaafe2d046dfce3c1809865b2ed050ec3a23b40ac05d0314fff22ff88f`.
The terminal reviews and native F2 references are sealed separately
in `w608-layout-r2/visual-review-evidence` as
`18cb431543d8e5951cea66815bd0751a32251a7ce81fc3a0d00074ac26c4f934`.

| Case | Locale and viewport | Verified groups / requests | Terminal |
| --- | --- | ---: | --- |
| S51 | K13 Chinese, scale 4, 1920×1080 | 7 / 11 | `fe0cf032ffe5f82d9e1da133d4f6cee1a67f886a2d517b6c07cce11987b9675e` |
| S52 | Default English, scale 2, 1440×900 | 8 / 12 | `58fde5ee13f6825efecf20103026bf3bf30302775bea1ac51dc20fba01209dab` |
| S55 | Default Chinese, scale 2, 1440×900 | 8 / 12 | `43f52331bbce46df29220be7f859891d1a044308c07eeec3e9c868c89b9018c1` |

The scale-4 Chinese title, inputs and status fit. The abbreviated
output header does not reach FE or the slots and reveals its full text
on hover. Both default-language panels fit without abbreviation.
The progress and JEI hints still overlap in the three native controls.
Every case exits cleanly, removes its private runtime copies and exports
no world. This completes the planned W608 label samples, not the full
I08 routes, integration or visual Gate. The tooltip has separate work
in [W609](records/W609.md).
