# W610 — Contain the Precision Assembler recipe cost caption

- Version: v1.8.0. Owner and integrator: Codex. Status: ready.
- Finding: [W609](records/W609.md) opens the genuine Precision Assembler
  category from the bar. Its Chinese K13 scale-4 capture shows the
  duration and energy caption extend past the recipe card into the JEI
  sidebar. The default English control does not show this overflow.
- Scope: the Precision Assembler category's duration and energy
  caption and focused layout tests. Start from the tested W609 lineage
  on a separate worktree. Do not change the category identity,
  recipe data, ingredient slots, tooltip shortcut, other categories,
  translations, assets, world data or the frozen C6 candidate.

Keep the caption inside the recipe card at a readable size, and
preserve access to the full translated duration and energy rate when
the caption cannot fit. Use the actual card width and the client font;
do not limit the number of characters by language. Both numeric values
and their units must remain readable.

Verify short captions, long English and Chinese samples, and the hover
boundary with a targeted test. On the exact hosted JAR, reproduce the
K13 Chinese scale-4 click-through and inspect the card and full caption.
Check default English and Chinese without changing recipe navigation.
This is separate from the W609 tooltip result and does not authorize
integration or a release Gate.
