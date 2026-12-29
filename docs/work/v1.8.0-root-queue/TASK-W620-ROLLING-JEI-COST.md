# W620 — Rolling Machine JEI cost caption

Version: v1.8.0. Root: Codex. Status: in progress.

## Scope

The Rolling Machine category draws its process cost at (5, 37)
on a 146 × 55 card without measuring the final language string.
A resource pack can lengthen that same translation used by the
[precision and classic adapters](TASK-W612-CLASSIC-JEI-COST.md).
The normal five-pixel margins leave 136 pixels for this line.

Use `D:/GitHub/arce-v180-w620`, branch
`codex/v1.8.0-w620-rolling-jei-cost`, based on the [W619](TASK-W619-WORKSTATION-NOTICE.md)
test revision `cf1375d855172337234bc77e47b5d0c26227ec1e`.
Limit product edits to `RollingMachineJeiCategory.java`,
`RecipeCostCaption.java` and `RollingRecipeCostCaptionTest.java`
under client/compat/jei. Root maintains this record, the queue,
handoff, status, implementation log and separate test evidence.
This is distinct from the C6 quarry input named q620.

## Checks and exclusions

Use the registered process cost, duration and energy rate.
Check the generated iron bars recipe in English and Chinese,
long pack values, exact fit and half-open tooltip boundaries.
Preserve the normal font scale, whole text on overflow,
slot geometry, fluid quantity, arrow, card size and color.
Check the adapter as well as the arithmetic, then the exact
hosted regression and real client separately.

Do not change recipes, translations, assets, server logic,
build files, other machine categories or the frozen C6 source.
Do not reuse native evidence from another category as a
Rolling Machine observation. No integration or Gate decision.

## Local comparison

Commit `157ddd41231c5a513339feae14af4f9b09b73bef` is on the
isolated branch above. It uses the shared recipe cost
policy with a five-pixel inset. The Rolling Machine
still shows the same translation, duration and FE/t at
the original scale. Only an overflowing line is shortened.
The tooltip wraps the original component at 136 pixels
within the label's horizontal hit area. It cannot cover
the fluid slot's hover region. The arrow and slots did
not move.

`gradlew.bat --offline --no-daemon --max-workers=2 --console=plain test`
with eight class filters passed all 25 tests. The three
new tests exercise generated iron bars (100 ticks, 20 FE/t),
both normal languages, both K13 strings, the 136/137
boundary and pointer limits. `verify_w620_focus.py` checked
the eight XML files, the compiled adapter with `javap -p -c`
and the exact test strings against the K13 pack. The default
width estimates are 78 and 110 pixels for English and Chinese.
The K13 estimates are 174 and 278 pixels. These are offline
measurements, not client captures.

- Evidence: `D:/GitHub/ARCE-Task-Evidence/root-queue/W620-rolling-jei-cost/focused-evidence`.
- Seal: `3e27d64b02c7ff0ad299b75f5a0bafa548038cf232b8617904b9068609375abc`.

## Hosted comparison and pending visual controls

[Run 52495304669](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52495304669)
on this commit, attempt 1, completed all six jobs.
`verify_w620_hosted.py --build` checked the artifact
digests, all 1,232 suites and both clean DataGen outputs.
All 6,882 tests ran without failures, errors or skips.
The 6,703-member JAR differs from W619 only in
`RollingMachineJeiCategory.class` and `RecipeCostCaption.class`.
The relay initially returned HTTP 500. The recovered files
match GitHub's byte counts and SHA-256 values. The bytecode
check matches complete constant-pool names because the old
exception message already contained the word “display”.

`verify_w620_game_tests.py --runtime` and `--union`
verified the same JAR and compared the four sets of raw
Forge logs to the hosted aggregate and W619 roster.
All 1,889 GameTests in 826 batches are present:
406, 647, 407 and 429. The logs retain three overload
notices per shard. These results are not a visual verdict.

Evidence under `D:/GitHub/ARCE-Task-Evidence/root-queue/W620-rolling-jei-cost-hosted-52495304669`:

- JAR: `3fd9eabdc80ace23dc8f74e31a03b4a9f6f291b993d3dec3d05431a54b006fc6`.
- Build: `b11f0dac46d75c345dbdb6bee40143de8ae8e4fb91ac0cf3815c391ab54fb755`.
- GameTest runtime: `ccdd50b87a4b2da2a674297c06586ab7404369f17a3b1f2661b7d699c83a66b7`.
- Raw-log union: `b227c60dff74589ca20b56c6240c0a10eaef98c6c0fe4e8289fda59871eee381`.

`plan_w620_rolling_controls.py` used the stored Rolling
Machine clicks and screenshots of [round 08](records/W508.md)
to locate the first cost line. The old click outputs contain
the viewport, not pointer coordinates. The positions come
from the corresponding requests, and the images from the
matched screenshot receipts. No prior visual result transfers.
The coordinate record
is in `W620-rolling-jei-cost/coordinate-evidence` under
the same root queue, sealed as
`0639fd33dd9bc24e4c461eb75730a500b0fadd3c93c3cbc9323e2c6ca45f2b7c`.

`prepare_w620_rolling.py --prepare` produced five
non-exporting, separate K16/v2 profiles under
`D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes/w620-rolling-card`.
Each opens the machine and clicks its recipe area. The only
insertions in the archived click sequence are the cost hover
and its capture before Escape. The profiles cover default
English and Chinese at GUI 2, K13 in both languages at GUI 3
and K13 English at GUI 4. All 25 fixed requests and 105
command checks passed offline. No complete C07 session or
production batch is repeated or credited.

- Admission: `6164f6c1b3c74bee6f4639f42c66415e0b51b346f3eeddd779aff5efa72c34f9`.
- Offline: `c5de0109f093d6504b2cc89c947855efaa304fbc3f0e2d5f624f67d153c913d0`.
- Live controls, review and integration remain open.
