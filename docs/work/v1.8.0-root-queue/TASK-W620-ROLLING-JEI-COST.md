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

## Dispatch qualification

`test_w620_rolling.py` passed 13 checks of the package,
exact machine actions, load guards, profile selection,
hover bounds, and missing or mismatched receipts.
`test_w620_dispatch.py` passed 14 checks of the dispatch
order, source separation, prior process exit, cooldown,
active options and occupied controls. Native dispatch
requires the sealed runner and a second desktop check.
No world is taken from q621 or a preceding menu session.

Seals under `w620-rolling-card`:

- Reader tests: `9ecd35fb415a8a2027da4acbb8b20f9574e7627afcd659e35a2c38f0b2a54f9b`.
- Dispatch tests: `a9e48ac76b6226266141f64ec052a8cd704738f2db3def5cb787ada4848902a4`.

## First connection and unexecuted controls

At 18:42 Taipei on December 29, the first English scale-3
client in `w620-rolling-card` attempted to join the local
server. The server began the Forge handshake and logged
a disconnect at 18:43:06 without a player join. The F2
capture reads "Failed to connect to the server / Timed out".
The identity check exhausted its 60 attempts. The only
other requests were the failure capture and stop. The
summary counts one failed request; its `COMPLETE` field
records harness shutdown, not a successful comparison.

`audit_w620_prejoin.py --observe` verified zero fixed requests,
the unchanged source and both exits (controller 7524 and
operator 6416, code 1). The operator released at 18:44:26.723.
The private copies were removed. There is no menu observation
or exported world. The reason for the stalled handshake is
unknown. Keep this failure and do not reuse its reservation.

- Terminal: `6394a765c1baa95b5eabc4488342d8fb4427e33b99bfaec2d3c659c604dee10d`.
- `w620-rolling-card/prejoin-evidence`: `8d5cc945f3099b2f533528a162000fe9f5a66db163e2e054f203d8f743ccff75`.

`prepare_w620r_rolling.py --prepare` uses new labels and
a separate directory, `w620-rolling-fresh`. It compared
all 25 lists of operations and the five profiles with the
unexecuted plan, verified 105 command checks and bound the
same JAR, JEI, K13 and K16/v2 inputs. The first session
must follow the prejoin release, not just the earlier
quarry. `test_w620r_rolling.py` passed 13 checks and
`test_w620r_dispatch.py` passed 16. There is no automatic
retry or change to the 90-second separation.

- Admission: `97c4802cd18990cdf4c2c6936daa2435f58b6ed85e26f5ed8dcc942b1beb4b17`.
- Offline: `370473822dbbd82e1410d38cc79f03bd76da231404781670c9bca7067d2653f8`.
- Reader tests: `f8bd4556d66987e025365fa91ecc94b1b164d04e36c82d6db57d1cf8fd3ac886`.
- Dispatch tests: `d6128851557217fda6f63bf0b34e5595564917ca41cf54c31ccaf3bc6ec23d42`.

## Five-session review

The isolated commit `157ddd412` ran on Forge 47.4.10
with JEI and an RTX 3070 Laptop GPU. Five independently
prepared K16/v2 copies ran between 18:55 and 19:06 Taipei
on December 29. Every session checked the machine block,
opened the console, clicked the progress area, hovered
the iron bars cost and closed the menu. All ten authored
groups and 25 fixed requests completed. The input copies
were removed and the source matched its 64-file manifest.
No world was exported. This does not explain the earlier
prejoin timeout.

`audit_w620r_rolling.py --case` verified the effective
settings, driver and package hashes, order and 90-second
spacing, each original F2 image and its dimensions, GPU
and JEI log markers, the exits and cleanup. The subsequent
`--review` binds 15 observations to the five terminals.

| Profile | Cost on card and hover | Console before click |
| --- | --- | --- |
| English K13, scale 3 | Both lines end in ellipses; the top cost opens in two lines. | Progress and recipe hint collide. |
| Chinese K13, scale 3 | The first cost wraps to three lines on hover. | Two distinct bubbles are legible on opposite sides. |
| English default, scale 2 | 100 t / 20 FE/t fits. No extra tooltip appears. | Both hints occupy the same space. |
| Chinese default, scale 2 | Both units fit. Hover adds no extra tooltip. | The shortcut covers the leading progress text. |
| English K13, scale 4 | The lower cost fits with an ellipsis. The upper tooltip is already open before the explicit hover and moves left, remaining legible. | The long line and recipe hint collide. |

The scale-4 capture does not establish an unobstructed
first cost before hover. Move the pointer to neutral
space in a new comparison on a changed build. Keep the
four progress collisions separate from the card caption:
the shortcut opens the correct category in all five cases.
Do not reopen these controls. Integration, the full
campaign and Gate decisions remain open.

- Evidence: `D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes/w620-rolling-fresh/visual-review-evidence`.
- Seal: `4e5e3efa1220200a367c1f80942bdc86bd59382f72ea1b7403e5064e5a9f4126`.
- Last terminal: `2d46cbc1f0fe64a7a772cb81041be324f36bac213a6847dff379268559a99647`.
