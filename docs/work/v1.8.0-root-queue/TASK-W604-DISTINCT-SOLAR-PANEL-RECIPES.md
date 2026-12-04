# W604: distinguish standalone and array solar-panel crafting

Version: v1.8.0. Root: Codex. Type: product defect and regression.
Checkout: `codex/v1.8.0-w604-distinct-solar-recipes` in `D:/GitHub/arce-v180-w604`,
from `4e3ccb9ba4cb13653fa7cbe9ca7aa7ea7c45d8c8`.
Finding: [W601 R1116](records/W601.md#r1116-confirm-the-two-solar-panel-recipes-collide-in-the-frozen-candidate).
Evidence lives outside the repository under `D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes`.

Make each of the two 3×3 inputs resolve unambiguously through the ordinary
server crafting lookup. Preserve the standalone panel grid, both recipe and
result IDs, the result count and all ingredient counts and selectors. Use an
original arrangement of the existing array-panel materials; no upstream
recipe or resource is copied. No registry, world data, switch, machine,
texture, unrelated recipe or release changes. C6 remains immutable.

`write_scope`: `V180SolarArrayData.java`, its generated
`data/advancedrocketrycommunity/recipes/solar_array_panel.json`, the associated
data tests and a dedicated solar crafting GameTest, this record and the v1.8
implementation log. Any g90 replay input work is a new external package;
do not edit W601, the frozen candidate or a sealed test fixture.

Verify the non-collision and unchanged material costs in the data tests.
The GameTest must exercise first-match and all-matches lookup in the loaded
crafting registry, with both complete inputs and exact ordinary outputs.
Run the v1.8 clean build, deterministic DataGen and GameTest regression on
the fix branch. The original I08 g90 and g99 stock oracles still need to pass
with a new, explicitly bound JAR and an input differing only in ingredient placement.
Only a fully clean S2 may supply its original continuation.

For the distinction between the first matching recipe and all matching
recipes, see [Forge 1.20.1 Recipe Manager](https://docs.minecraftforge.net/en/1.20.1/resources/server/recipes/#recipe-manager).

## Evidence before native replay

- With the original generator, the added data assertion fails because both
  inputs are equal. With the new pattern, all nine solar DataGen unit tests
  pass (`gradlew.bat --offline test --tests '*V180Solar*DataTest'`).
- In read-only headless AGY conversation `398f8665-9d7d-483f-be86-4625c3fbd8d3`,
  the reviewer identified the gap between registry lookup and real menu
  execution. The GameTest covers both layouts, mixed glass and a differently
  arranged grid with the same materials. It does not exercise taking items
  from the result slot, autofill or the S2 stock sequence.
- The offline overlay reconstructs g90 from the admitted input and its sealed
  C6 native request. It swaps only two ingredient click targets and leaves
  all 114 frames, screenshot names, waits and all 18 before/after inventory
  conditions intact. `observed-input-overlay/SHA256SUMS.txt` is
  `e91f4e040f49ffdbfe949247f04a8346bb93eb331e60e946e52e931490ffdc3c`.
  The overlay is not yet bound to a native successor run.
- S2 contains a second array-panel craft at g99. The full overlay also swaps
  its two placement targets, without changing the stock checks for the
  second panel and the wafer left over. No observed C6 pass at g99 is implied.
  `complete-s2-overlay/SHA256SUMS.txt` is
  `50a0140c79c8ed930f83b0a6cc8fdb2ea19c95cc830e8509de62e64e88e6fef1`.
- The first `runData` at `65d9c478c` completed but the clean-diff check caught
  a final newline that the provider does not emit. The generated file now
  uses the provider's actual output; the failed diff is retained outside Git.
