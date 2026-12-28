# W614 — Check the client fixes and original art in one development package

Version: v1.8.0. Root and integrator: Codex. Status: in progress.

The [W613 terminal review](TASK-W613-TERMINAL-NOTICE.md)
and the [W607 fixture regression](records/W607.md) used
different JARs. Neither establishes that the original art,
new recipe data, translated controls and fixture changes work
together in the same package.

## Scope

In `D:/GitHub/arce-v180-w614`, branch
`codex/v1.8.0-w614-package-compatibility`, combine only:

- W613 at `0c7f6959b94c102e21df952378dc7fe180c17794`.
- W607 at `5dbdb83ec7a09be45a101ba06937d58424bd1c05`.

Use an isolated two-parent integration commit. Verify both
parent trees against their common ancestor before merging.
Preserve their source, generated resources, build exclusions,
tests, provenance records and notices. Report any collision
before changing an input. Do not change the shared product,
the frozen candidate, earlier archives or a Gate. This test
does not replace human review or grant adoption of artwork.

## Verification

- Check disjoint file sets and exact Git objects from both
  parents, including W602, W603 and W605 provenance targets.
- Verify the exact hosted revision, unit results, both
  DataGen passes and all four GameTest shards on one runtime.
  Check actual vent coverage, not just a successful aggregate.
- Inspect the hosted JAR for duplicate paths, the intended
  artwork, generated recipes, translations and both sets of
  implementation changes. Bind the result to its digest.
- Do not transfer a visual verdict from either parent. No
  local game or Gradle process may overlap the active quarry.

## Combined test revision

[Run 52337740792](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52337740792)
tests `2a7f5f44025dbd301a09b1fb2c90fb78e5b2415d`.
The two parents diverge at
`28708acdafe3305fb91a6fb0a56c6826fef955d0`.
The 123 changed paths on the client side and 44 on the art
side are disjoint. All 167 raw Git changes, including blob
identities and modes, match the union in tree
`0ced1da8f5bc95c59881f27d45bf40c1b6283fb9`.
The 24 distinct target digests match the three existing
provenance records. This is a byte comparison, not human
originality or licence approval.
