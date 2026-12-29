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
- [Hosted regression](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52495304669) is pending.
  Native JEI verification and integration remain open.
