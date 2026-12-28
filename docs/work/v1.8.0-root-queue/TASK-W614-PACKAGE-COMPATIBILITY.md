# W614 — Check the client fixes and original art in one development package

Version: v1.8.0. Root and integrator: Codex. Status: hosted package verified.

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

## Hosted package

The isolated build ran 6,875 tests in 1,231 suites without
failures, errors or skips. Both DataGen checks left the tree
clean. The combination JAR has SHA-256
`3d5078a9e964e6c8830454b04eb9616009be7c5d5b98466160b5af7dc0172993`.
All 6,703 non-directory members match the intended parents:
6,664 unchanged W613 entries plus 24 audited asset entries and
15 compiled classes from W607. All 1,950 asset and data paths,
including both translations and the solar array panel recipe,
were checked. The five negative tests cover either old parent,
a duplicate path, altered provenance, reverted recipe data and
a substituted vent class.

The external records are in
`D:/GitHub/ARCE-Task-Evidence/root-queue/W614-package-compatibility-hosted-52337740792`.
The verification scripts are in
`D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes`.

- `verify_w614_hosted.py --build`: `8890231ba3a0af355c66540dd04a289feda398add105d3f94b8d480b71e2f37f`.
- `test_w614_package.py`: `cb82fedc7010091116bf3ebdd160f46e04bf5766cc8c6297f2f5fd81d35570f8`.
- Verified runtime: `0455af78a5ae7d451dcc4f27b2ec279f6558774d42bca6448ffd8fdc1345c80d`.
- `verify_w614_game_tests.py --union`: `bb6202dabd36a4c4077540b2151f49b86d983e46295c371f1084117d1bdcc7d9`.

## Hosted regression

All six jobs succeeded. Replaying the exact revision's
checkers on the four raw logs gave the same 406/647/406/429
tests and 826 batches as the aggregate, with the unchanged
W613 roster. All 1,888 tests used the same runtime bundle,
`2595a8a90e1cd99e1392fab49ebebf943861106a7ec8e5bdf4fd92056a4ca74f`.
The logs include 16 server-overload warnings (4/5/4/3);
this is functional evidence, not a reference-node result.

The shard 3 vent fixture was ready after 382 ms. The trace
shows all 16 vents at tick 1 and 16 providers at tick 2.
The original 90 warmup ticks and 6,000 authority passes
completed. The peak inspection count was 112, with zero
additional inspections during measurement. The console
and archived logs agree.

The package is compatible in these automated checks. There
is no native visual claim on this combination, no approval of
the artwork and no shared product change.
