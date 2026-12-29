# W621 — Rolling Machine progress and recipe shortcut

Version: v1.8.0. Root: Codex. Status: in progress.

## Scope and evidence

[The W620 review](TASK-W620-ROLLING-JEI-COST.md#five-session-review)
identified two tooltips competing for the Rolling Machine
progress bar. They collide in both default languages at
scale 2 and in English with K13 at scales 3 and 4. The
Chinese K13 frame shows two separate bubbles. The bar
still opens the correct Rolling Machine recipes.

Use `D:/GitHub/arce-v180-w621`, branch
`codex/v1.8.0-w621-rolling-progress-jei`, based on
`157ddd41231c5a513339feae14af4f9b09b73bef`. This is a
separate test revision, not the C6 quarry directory q621.
Limit code changes to `RollingMachineScreen.java`,
`ArceJeiPlugin.java` and `MachineScreenLayoutTest.java`.
Root maintains this record, the queue, status, handoff,
implementation log and external evidence.

## Checks and exclusions

Check all bar edges and fractional coordinates, the
translated progress values with and without the optional
shortcut, runtime teardown, and routing to the Rolling
Machine category. Preserve the Precision Assembler shortcut
and the Electrolyzer's separate area. Retain the
original energy, water and item hit areas. Compare real
client output with W620 on the new build, moving the pointer
off the first card before the scale-4 baseline capture.

No server logic, translations, resource pack, JEI dependency,
recipe, cost label, saved data or C6 changes. No promotion
or Gate decision.

## Isolated implementation

Commit `0c8b9e9e2b8806a7d0af574fb3a41bed03eacf71`
keeps the progress bar at (96, 43) with size 47 × 12.
The console renders the original progress value plus
the recipe hint only while the JEI runtime is available.
The optional adapter shares the silent clickable-area
implementation with the Precision Assembler. Each area
retains its own category and half-open pixel bounds.

`gradlew.bat --offline --no-daemon --max-workers=2 --console=plain test`
with nine class filters passed 51 tests. Two new tests
check the drawn pixels, fractional edges, idle and active
values and the optional recipe hint. `verify_w621_focus.py`
checked the nine XML reports and the compiled screen,
adapter and three handlers with `javap -p -c`. It verified
the category references, tooltip suppression and runtime
availability and teardown calls. This is not client evidence.

- Focus: `D:/GitHub/ARCE-Task-Evidence/root-queue/W621-rolling-progress-jei/focused-evidence`.
- Seal: `1912e3b46b22dd8aaf3a18eddcc54f374d51ffbdcf32d6a28c05024ccce39c88`.
- [Hosted run 52509281839](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52509281839) and native review are pending.
