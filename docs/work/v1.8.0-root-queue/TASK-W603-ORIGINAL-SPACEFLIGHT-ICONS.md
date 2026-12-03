# W603 — Original spaceflight icons

- Version: v1.8.0. Owner and integrator: Codex.
- State: original sprites and independent resource-pack preview verified;
  production bindings, real-client V1 and human provenance review are open.
- Input: the owner's 2026-12-04 Codex request to replace lookalike vanilla
  textures with new artwork. The frozen C6 candidate is not modified.

The scan of 385 JSON models follows their parents to the pinned 1.20.1
client. After W602's new ore substrates, seven mod items still inherit
vanilla artwork: `rocket_fuel_cell`, `satellite_chassis`,
`satellite_battery`, `large_satellite_battery`, `satellite_cargo_hold`,
`asteroid_drill_module`, and `gas_intake_module`. Change only their
inventory and held-item appearance. Keep all registrations, names, tags,
recipes, network behavior and world data unchanged. Vanilla building
blocks, interface assets and generic model geometry are out of scope.

AGY 1.5.23 drew seven new transparent 16 × 16 sprites in a tool-denied
headless turn using only the functional text brief. Root checked all
1,792 pixels against the response, looked at the light and dark previews
and verified that the preview archive contains only seven item model
overrides, seven original sprites and pack metadata. The unmodified
pixel comparison returned seven CLEAR against the pinned Minecraft
1.12.2 and 1.20.1 clients. The W602 local JAR plus this preview has no
vanilla block or item texture slots in its 385 mod-owned JSON models,
including parent bindings. The statement does not cover textures selected
outside the JSON model system.

Evidence:
`D:/GitHub/ARCE-Task-Evidence/root-queue/W603-item-icon-draft/SHA256SUMS.txt`.
Its 26 entries verify against
`07e0dd12a1e6a12b01fa8938366fdf8190fd441d8ff9a7a47e491da4bc63b29e`.
The preview ZIP is
`draft/ARCE-original-spaceflight-icons-preview.zip` in that evidence
directory, SHA-256
`aab5ae0258cd931ce4b79e34bc91f37e0b5ee8d1d1310c1804fdc67aba976fcb`.

For production, allocate a separate v1.8 worktree based on the W602 art
change. Limit writes to the seven item models, their seven new art
outputs, the corresponding generators and focused tests, the exact
historical-copy pack exclusions if needed, and the provenance record.
Keep the frozen candidate and acceptance inputs unchanged. Verify
deterministic DataGen, packaged model resolution and absence of duplicate
IDs, then capture comparable in-game inventory and held-item views,
including both battery sizes. Record the tested SHA and human provenance
review before integrating the batch into a later candidate.
