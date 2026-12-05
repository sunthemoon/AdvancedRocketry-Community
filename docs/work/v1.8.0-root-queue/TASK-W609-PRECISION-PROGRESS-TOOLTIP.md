# W609 — Unify the Precision Assembler progress tooltip

- Version: v1.8.0. Owner and integrator: Codex.
- Worktree: `D:/GitHub/arce-v180-w609`; branch
  `codex/v1.8.0-w609-precision-progress-jei`; base: W608
  `b7b59f278d1919b6ab72de0e6aade4a858ee8802`.

The Precision Assembler should expose its numeric progress in one tooltip
while preserving the optional JEI progress-bar recipe shortcut. Without
JEI, numeric progress should remain available and the shortcut hint should
not appear.

Write scope: `PrecisionAssemblerScreen.java`, `ArceJeiPlugin.java`,
`MachineScreenLayoutTest.java` and this record. Do not change recipes,
menu state, overlays for other machines, assets, network, or C6.

Verify the exact 212 by 11 pixel hit area, progress and shortcut text with
and without JEI availability, and hosted regression. Real-GPU acceptance
must hover and click the bar with JEI, and hover the bar without JEI;
check default English and Chinese and the W608 long-text fixture.
