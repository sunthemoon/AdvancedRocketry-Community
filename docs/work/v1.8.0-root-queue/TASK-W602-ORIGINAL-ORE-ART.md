# W602 — Original ore substrates

- Version: v1.8.0. Base: `28708acdafe3305fb91a6fb0a56c6826fef955d0`.
- Owner and integrator: Codex. Worktree: `D:/GitHub/arce-v180-w602`.
- State: in progress. The frozen C6 acceptance campaign is independent of this work.

All four shared material ore templates still point their `base` slot at an
official stone or deepslate texture. Give each one an opaque project-owned
16 × 16 substrate with an identifiable pattern. Keep the overlay, tint
index, geometry, render type, world-generation targets and block IDs as they
are. Do not change vanilla stone or deepslate for other blocks.

Write scope: `V180MaterialModels.java`, `V180MaterialArt.java`, the new
`V180OreBaseArt.java` and its datagen test; the four material ore templates
and their four new textures in `src/generated/v1.8/resources/`; this task
and its original-art record. No changes to the frozen candidate, the
acceptance harness, the code's resource roots or the acceptance thresholds.

Verify the four model bindings, PNGs and provenance, and compare the
generated change against its base. Use the unchanged original-art screen
against the pinned vanilla clients. Review light and dark ore faces with
their tinted overlays before calling the art ready for a real-client V1
review. A static preview or a passing art screen is not V1 approval.
