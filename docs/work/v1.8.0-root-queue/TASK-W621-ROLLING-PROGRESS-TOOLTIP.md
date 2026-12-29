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

## Hosted build

[Run 52509281839](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52509281839)
built the isolated commit above. `verify_w621_hosted.py --build`
checked 6,884 tests in 1,232 suites without skips,
errors or failures and two clean data generation runs.
Only five class entries changed and one new handler was
added relative to W620. The initial comparison stopped on
`RollingMachineScreen$1.class`. Its single differing byte
at offset 1083 is the line number of the state switch
(185 to 209). Both source locations and the otherwise
identical `javap -p -l -c` output are checked explicitly.

`verify_w621_game_tests.py --runtime` checked the
bundle and its build identity. This does not count
as a shard result. The coordinate audit uses a neutral
pointer position between the click and the first card
capture for all five sessions.

- Root: `D:/GitHub/ARCE-Task-Evidence/root-queue/W621-rolling-progress-jei-hosted-52509281839`.
- JAR: `ba40a5b64afee0c0d7c5f5e5e7ca906979fac14225e51c38cb8d74c342229445`.
- Build: `5f31127f3aef2ed800017e18f84767cc9ff6606ef0dff5cb797312426e1324cf`.
- Runtime: `aef523d5e5cba9300f04d78d81bb89f5fcccddc42cdcfed1a3440f9626b78ea0`.
- Coordinates: `24b67ec1b0ae42225a87cc160b9ad42bc4dd81a04786146484e85f997d243287`.

## Shard review and client admission

The four shards of run 52509281839 passed 406, 647, 407
and 429 tests, respectively.
`verify_w621_game_tests.py --union` matched the 1,889 tests and 826 batches to
the W620 roster and replayed the log checks from the
tested commit. The first local read stopped on an
invalid inherited module reference. The union reader
now imports the same case and vent helpers directly.
The original runtime evidence, build and run are unchanged.

There were 11 server overload messages (4, 3, 1, 3).
The vent fixture reached its 90-tick warmup with counts
16, 16, 0. It completed 6,000 measured passes with no
inspections. The workstation refusal test is present
once, in shard 2. Neither a visual result nor a Gate
decision follows from the hosted run.

`prepare_w621_rolling.py --prepare` checked 105 commands
in five JEI profiles. `test_w621_rolling.py` passed
13 checks of the controls and `test_w621_dispatch.py`
passed 15 dispatch checks. Only the release time of
the private C6 cut is used. The new input is a fresh
copy of K16/v2 for each session, with no world export.

- Union: `49c51b3429164dc02dfcb49a6049fe3b1bafa763852127eff9034ff8497f3ec9`.
- Native root: `D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes/w621-rolling-progress`.
- Admission: `e0b6d28bfbcb74a8ca34f79022ea7521eb5744edadd911f073cda733b5d0ec0a`.
- Offline: `d2ab30ba0f3e27fc41eaed6bbff441ca4f39f957cebdae5a63c4a864604e57f8`.
- Reader: `251d8d48e85948a49c0702f0ce7aa289106851ecbb972538706bd721131baff1`.
- Dispatch: `6d89032506d2769db1a61b9f9ea7f4cc1241dec789fcd76ba5782ec29336b1fb`.

## Five-profile review

Five separate Forge 47.4.10 sessions with JEI on an RTX
3070 Laptop GPU completed between 19:59 and 20:10 Taipei
on December 29. `audit_w621_rolling.py --case` checked
the deployed build, machine guard, effective profile,
input order, GPU and JEI records, capture dimensions,
90-second separation, both exits and cleanup. The
original 64-file source was unchanged. All ten groups
and 25 fixed requests completed. `--review` binds the
15 F2 observations to the five terminals.

| Profile | Console progress and shortcut | Recipe category and iron bars cost |
| --- | --- | --- |
| English K13, scale 3 | One box on the left, two progress lines above the shortcut. | Page 1/9, ellipsis then two lines on hover. |
| Chinese K13, scale 3 | One box on the left, one row per message. | Page 1/9, ellipsis then three lines on hover. |
| English default, scale 2 | One box on the right, one row per message. | Page 1/6, full cost without a hover box. |
| Chinese default, scale 2 | Both rows are readable from the first character in one box. | Page 1/6, full cost without a hover box. |
| English K13, scale 4 | One box on the right, distinct lines, right frame edge missing. | Page 1/9, both captions clear at rest, two lines on explicit hover. |

The click opened the Rolling Machine category in every
session. At 1920 × 1080, moving the pointer away before
the card capture resolved the W620 observation gap. The
console text is readable but its border reaches the
viewport edge. [W622](TASK-W622-ROLLING-TOOLTIP-EDGE.md)
tracks this separately. These were idle consoles with
JEI, not real production or a no-JEI session. No shared
product change or release decision follows.

- Evidence: `w621-rolling-progress/visual-review-evidence` under the native tools directory.
- Review: `1ce62f6bbef455da6878452c2af070ab755fdfa6fd379bc724fd0408d1b10d6d`.
- Last terminal: `3cb50ad817b61d43c620a555a0939f352c969937533f625a670a4b12c49028ab`.
- Desktop release: 20:10:29.348 Taipei, no world transferred.
