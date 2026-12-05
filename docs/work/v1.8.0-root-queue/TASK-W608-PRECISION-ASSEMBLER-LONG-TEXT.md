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
is running on this exact commit. That result and the real-GPU
replay are required before adoption.
