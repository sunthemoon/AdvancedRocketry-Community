# W602 — Original ore substrates

- Version: v1.8.0. Base: `28708acdafe3305fb91a6fb0a56c6826fef955d0`.
- Owner and integrator: Codex. Worktree: `D:/GitHub/arce-v180-w602`.
- State: verified offline and ready for branch review. The frozen C6 acceptance campaign is independent of this work.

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

The authored source and test are in `893985d2072714885a2b558fcf2465123e6cc63a`.
The four shared ore models cover nine block/item pairs. The focused Gradle
test ran four tests with no failures. The first real `runData` reproduced
every sprite and rewrote four handwritten trailing newlines in the model
files. The actual generated JSON is in `8680602930e8ade9df86fcb110d73a0d5ed6b7a1`;
on that commit the repeat `runData` and `git diff --exit-code` both
exited 0. Both pinned vanilla comparisons returned CLEAR for all four
sprites. Strict repository validation passed (45 checks). The source-tree
v1.8 asset provenance audit passed (1,060 targets); its packaged-JAR
checks were not run locally for this branch.

Evidence: `D:/GitHub/ARCE-Task-Evidence/root-queue/W602-ore-integration/SHA256SUMS.txt`.
The 25 evidence entries verify against manifest SHA-256
`57b38fab98f197b5b6b1b21752d6a2f34c5a5513e72d260c515deeea4d54672f`.
Native V1, human originality and integration into a later acceptance
candidate remain open. Do not amend or replace evidence for C6.
