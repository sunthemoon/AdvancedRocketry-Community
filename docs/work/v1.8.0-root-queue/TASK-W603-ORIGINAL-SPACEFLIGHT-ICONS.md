# W603 — Original spaceflight icons

- Version: v1.8.0. Owner and integrator: Codex.
- State: production resources and scoped real-GPU captures verified on
  the separate art branch. Human provenance review and adoption in a
  later acceptance candidate are open.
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

## Packaged art and visual verification

Production resource work is in `D:/GitHub/arce-v180-w603`, branch
`codex/v1.8.0-w603-spaceflight-art`, based on W602's
`e20a37ecfce087c3d554503df30735176ff3ae85`. Only the seven v1.8
model/sprite bindings, their generator and tests, exact archive
exclusions, and their provenance record were changed. No historical
resource, registration, recipe, world data or network behavior changed.
The tested and pushed SHA is `d6bb4e7e9a699504d87a62e1129e956877c80398`.
The binary JAR SHA-256 is
`7edfcc6af17f177a91c810cb0e16688b41c3f2f00588db88841f754801f0ece4`.

The first `clean build` found the old models also entered the sources
archive. The fix applies the same exact exclusions to both archives.
The repeat `clean build` passed 6,770 unit tests, including all three
new asset tests. `runData` and `git diff --exit-code` both returned 0.
Strict repository validation and the packaged provenance audit passed.
Both archives match the 14 W603 and eight W602 outputs, have no duplicate
entries, and resolve zero vanilla block/item texture slots across 385
mod-owned JSON models.

The exact binary ran on Minecraft 1.20.1 / Forge 47.4.10 with an
RTX 3070 Laptop GPU. The original and vanilla ore walls were captured
side by side, all seven icons were checked in the inventory hotbar and
held individually, and the separate silhouettes of the two battery
sizes are visible. This is scoped V1 evidence for these assets, not a
release Gate. The disposable world was deleted after capture.

Integration evidence:
`D:/GitHub/ARCE-Task-Evidence/root-queue/W603-item-icon-integration/SHA256SUMS.txt`.
The 43 entries verify at
`e32f5c971ec4407c0cb2db8f5d99249bf6492a4b6343e17afc06dcf8f4fe6216`.
[Hosted regression 47237869671](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/47237869671)
passed on the same commit. The downloaded union artifact matches
GitHub's recorded SHA-256. Its four native exits are zero, and the
distinct executed methods match the sealed inventory exactly: 406,
645, 406 and 429, for 1,886 tests with zero failures. The verified
reports are in
`D:/GitHub/ARCE-Task-Evidence/root-queue/W603-hosted-raw-47237869671/SHA256SUMS.txt`
(manifest `570934e67e87108f703a5ca6c98c2a12b56636123c785df93f2f3c4032862391`).
The frozen C6 candidate and its acceptance records do not change.
Human provenance review is still required before this batch becomes
a later acceptance candidate.

## Frozen and original-art package comparison

The same model walk resolves all 385 mod-owned JSON models in each
binary. C6 resolves 24 vanilla block or item texture slots in 20
models, including the ore substrates and seven spaceflight items.
W603 resolves zero. No vanilla parent is missing in the comparison.

The packaged PNG check independently decodes 272 C6 and 283 W603
block/item textures against 821 Minecraft 1.12.2 and 1,510 Minecraft
1.20.1 block/item textures. Neither binary ships a PNG with identical
dimensions and visible pixels; the C6 problem is vanilla model
references, not a byte-for-byte asset copy under a different name.
The comparison ignores RGB in fully transparent pixels and does not
establish that all creative designs are distinct or that all runtime
renderers avoid vanilla artwork. It extracts no Minecraft assets.

Both checks are repeatable and the three pixel matcher tests pass. The
five-member `D:/GitHub/ARCE-Task-Evidence/root-queue/W603-package-pixel-screen/verified-package/SHA256SUMS.txt`
has SHA-256 `88477be19ff27982bbf6395dbc4b4d009c5d7999cdd517cbc74db194e73f6d05`.
