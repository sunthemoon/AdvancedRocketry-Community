# W605 — Original Classic Progress backdrop

- Version: v1.8.0. Owner and integrator: Codex. Provenance approval: maintainer.
- Art authoring: a new headless Antigravity CLI session with all file, command,
  network-fetch and MCP tools denied. Codex reviews the returned grids.
- Base: W603 at `d6bb4e7e9a699504d87a62e1129e956877c80398`.
  Worktree `D:/GitHub/arce-v180-w605`, branch
  `codex/v1.8.0-w605-classic-advancement-art`.

The Classic Progress tab still uses a vanilla stone tile as its background,
outside the block/item model audit. Replace only the tab background with a
project-owned, opaque 16 × 16 tile drawn from a functional text brief.
Keep every advancement ID, trigger, criterion, icon, parent and reward.
The crafting-table icon represents the actual acquisition requirement and
is not placeholder art. Vanilla tabs, game interface sprites, the W602 ore
art and W603 item art are outside this change.

The write scope is the existing classic advancement display binding, its
generated root JSON, the v1.8 client art provider and its DataGen
registration, the single new texture and test, and this batch's provenance
and task record. No other candidate, test world or sealed evidence is
changed.

Require a validated tool-denied response and independent decoded-pixel
comparison, inspect a repeated tile preview, and run the unchanged
vanilla-derivation screen using both pinned clients after authoring. Verify
that only the root JSON background changed, the bound project PNG is
opaque and generated deterministically, and provenance and repository
checks pass. The hosted development regression runs on the exact branch
commit. A real-GPU open, pan and resource-reload check waits until the
current native tests release the desktop; no release Gate is awarded here.
