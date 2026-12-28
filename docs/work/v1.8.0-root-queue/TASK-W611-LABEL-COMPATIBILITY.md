# W611 — Test the existing caption and station label fixes together

Version: v1.8.0. Root and integrator: Codex. Status: in progress.

[R1354](records/W601.md#r1354-pass-s48-and-review-the-first-two-full-production-captures)
shows partial warp action captions with K13 on W610. The W517
branch already handles station button text. A direct comparison
identifies three conflicting client files and a fourth shared
layout file changed by both lineages.

## Scope

- Use `D:/GitHub/arce-v180-w611` on
  `codex/v1.8.0-w611-label-compatibility` only. Prepare a test
  combination of W610 at `ba92e282e58cc971438f1352ea4acb72f87944ff`
  and W517 through W525 at `af70a79945f598b750bdfa26758cfefb7cb47138`.
  Both original branches and the shared C6 source stay untouched.
- The integration write scope is the union of the two committed
  inputs. Manual resolutions are limited to `ScreenText`,
  `BoundedTextLayout`, `PrecisionAssemblerScreen`,
  `PrecisionAssemblerJeiCategory` and their focused client tests.
  Root records the results here and in the shared queue, log
  and status files.
- Keep label and status bounds, complete values and hover access,
  station control identity, activation and keyboard behavior,
  the assembler's single combined progress tooltip, exact click
  region, and recipe category identity, caption and ingredients.
  No new gameplay, data, network, save or build changes.

## Verification

Check the combined source against both parents, including the
automatic merges. Run focused layout tests and the exact combined
revision's development regression. Check long action labels,
hover text and the assembler category on that revision's real
GPU client before recommending the combination. Earlier visuals
on either parent do not qualify it. Do not replay sealed cases.
This test branch is not a change to the campaign candidate, a
merge into shared development, or a version or Gate decision.

## Combined test revision

The isolated revision is `6510fdbb0adeef6eb346c396f46c242c59a3effe`.
The three resolutions use the shared fitted button and title
rules, a single per-frame label registry, the drawn bar's exact
progress and recipe hitbox, the compact JEI category title and
the bounded translated recipe caption. The automatically
combined `BoundedTextLayout` retains both value-aware fitting
and the plain-caption method. Only the three conflicting files
and two focused test classes differ from Git's automatic tree.

The initial 59-test run stopped on an existing assertion:
the abbreviated diagnostic path read the menu again at hover
time. The screen now uses the coordinates it displayed with
the diagnostic and sends the full text and coordinates to
the shared tooltip renderer once. Three added tests cover the
warp captions, the half-open header regions and the one-copy
coordinate display.

The 12-class `gradlew.bat --no-daemon --offline --max-workers=2 test`
selection passes all 60 tests with no skips. The K16 energy
hover test and all 45 strict repository checks pass.
`D:/GitHub/ARCE-Task-Evidence/root-queue/W611-label-compatibility/focused-evidence`
retains both local runs and the exact selection, seal
`46b043617a02b29ff5711b4e7ba3e60581fed9c4828e421ae851d94e83d81fba`.
The tested tree matches the pushed revision. The
[hosted regression](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52308771980)
and exact-JAR visual check are separate.
