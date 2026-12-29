# W622 — Rolling Machine tooltip viewport edge

Version: v1.8.0. Root: Codex. Status: scoped branch checks complete.

## Observation and scope

[W621](TASK-W621-ROLLING-PROGRESS-TOOLTIP.md#five-profile-review)
resolved the competing progress tooltips. In the English
K13 progress frame at 1920 × 1080 and GUI scale 4,
the last bright glyph pixel of the first line is at
x=1911. The background continues to x=1919 with no
vertical right border. The text remains legible.

Use `D:/GitHub/arce-v180-w622` on
`codex/v1.8.0-w622-rolling-tooltip-edge` from
`0c8b9e9e2b8806a7d0af574fb3a41bed03eacf71`. This is
separate from the C6 quarry input q622. Limit changes
to `RollingMachineScreen.java` and `MachineScreenLayoutTest.java`.
Root maintains the task, queue, handoff, status,
implementation log and external test evidence.

## Checks and exclusions

Check the available width and tooltip position on both
sides of the cursor, including the observed frame. Keep
the complete progress value and optional recipe hint
together. Check translation wrapping, ordinary short
labels and all original click bounds. Verify a new build
on the affected profile and a default control. Preserve
all prior observations; do not replay W621.

No change to recipes, JEI routing, the cost caption,
translation packs, shared panel rendering, the server,
persistence, C6 product sources or release decisions.

- Frame: `D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes/w621-rolling-progress/native/c07-w621-s2/terminal-evidence/w621-2-progress.png`.
- SHA-256: `41ff3194b9e1e52562bc44e5f6b1694312c098778b5c43d002227f9da41c1fa3`.

## Isolated layout correction

Commit `89fb172c5774fe49e5e53ae4e772b74347b862ba`
uses the font's styled line splitter on each message.
It budgets the larger side of the cursor, reserving
12 GUI pixels for the cursor offset and five for the
frame and margin. The default positioner still handles
vertical placement. For horizontal placement it sees
the usable right edge rather than the end of the screen.

At scale 4, a 206-pixel line starting at GUI x=273
would end at 479 in a 480-wide viewport. That fits the
text but not its frame. The new layout places the line
to the left of x=261. A shorter 110-pixel line still
opens on the right. The click rectangle, menu values,
translations, recipe adapter and cost card are unchanged.

`gradlew.bat --offline --no-daemon --max-workers=2 --console=plain test`
with the nine focused filters passed 53 tests with no
failure, error or skip. The two added tests cover the
observed edge, short text and the full progress value
with both languages at four widths and four pointer
positions. `verify_w622_focus.py` checked all nine XML
reports and inspected the compiled panel and optional
JEI handlers with `javap -p -c`. The headless metrics
are not visual approval.

- Evidence: `D:/GitHub/ARCE-Task-Evidence/root-queue/W622-rolling-tooltip-edge/focused-evidence`.
- Seal: `ec509f6555359b95ef376cf40a55f2d43b6dee189a5a165da8d20185be93f18c`.

## Hosted build

[Run 52519377781](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52519377781)
built `89fb172c5` and passed 6,886 tests in 1,232
suites with no skips, errors or failures. Both data
generation checks were clean. `verify_w622_hosted.py --build`
found changes only to the Rolling Machine screen and its
generated switch table. The latter has the exact one-byte
source line change from 209 to 229 and identical instructions.

The first local reader expected the development name of
the positioner method. The release build uses the Forge
mapping `m_262814_`. The corrected reader checks the
mapped call, its six-int descriptor and the new layout
references in the packaged class with `javap`.
`verify_w622_game_tests.py --runtime` verified the runtime
identity separately. Neither step is a shard result.

- Root: `D:/GitHub/ARCE-Task-Evidence/root-queue/W622-rolling-tooltip-edge-hosted-52519377781`.
- JAR: `a18f7dc1c25119f929f385b5ffa8676f674dbc824be0b3a7e3b4e81e24505ee3`.
- Build: `71b895639e84f451d981a2985ef2fe2ef15cfec9fe41c46acb8cab8eb7996b07`.
- Runtime: `767e1981130d6b04d6b3baecad5eb9eeb0cdb6741172c2bda694d9bbcbb70094`.

## Hosted workflow and comparison inputs

GitHub reports success for all six jobs on attempt 1.
`check_w622_jobs.py --jobs` checked the run, commit,
workflow, runtime and published artifact identities. It
checked the individual Forge, runtime identity, log and
aggregate steps. The public download relay initially
returned HTTP 500 for both the aggregate and individual
shards. A job receipt is not an independent inspection
of the raw logs. Keep `verify_w622_game_tests.py --union`
separate from both client observations and release review.

`prepare_w622_rolling.py --prepare` verified the hosted
JAR, runtime, completed workflow and 105 commands.
Each of the five profiles starts on a separate copy
of K16/v2, with Forge 47.4.10 and JEI. The measured
W621 input positions are unchanged; screenshot names
identify the new build. No previous session or world
is reused. The preceding q622j terminal only supplies
the desktop release. `test_w622_rolling.py` passed 13
checks and `test_w622_dispatch.py` passed 15.

- Workflow receipt: `ddb2c73b733f915be614a1783a1d8385a2d60a87de00f365c2ec7e2cf68505cd`.
- Native root: `D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes/w622-rolling-edge`.
- Admission: `f6a5ba1a56c33b26b141a480cf021741b9c3043d45ba05632dffd19536fa1f32`.
- Offline: `4c0bfba69264bc0114642d266ce41c174e558c21429d4561ba68bffb4e052cb7`.
- Controls: `34fea62ece6d3126075da6fbd347172aa938f95ca3af000b520ea819198a8626`.
- Dispatch: `8e80357d86c3bae8429dec6f2021981969d209dc098490e81fedd357a1d85a74`.

## Five-profile review and log comparison

All five controls completed between 21:09 and 21:20:58.766
Taipei on December 29 on an RTX 3070 Laptop GPU.
`audit_w622_rolling.py --case` verified the machine, click,
effective profile, Forge, JEI, GPU, three captures, exits,
separation and cleanup for each session. `--review` binds
the 15 F2 observations to 25 fixed requests in ten groups.
The K16/v2 source was unchanged. No world was exported.

| Language, pack and scale | Progress and shortcut | Rolling Machine recipes |
| --- | --- | --- |
| English and Chinese, default, 2 | One box on the right, two readable rows. | Page 1/6. Full costs, no extra box on hover. |
| English, K13, 3 | Left box. Two progress rows, then one shortcut. | Page 1/9. The first cost expands to two lines on hover. |
| Chinese, K13, 3 | Left box. One row per message. | Page 1/9. The first cost expands to three lines on hover. |
| English, K13, 4 | Left box, both sides visible, two progress rows and one shortcut. | Page 1/9. Both costs are clear before hover; the first expands to two lines. |

`compare_w622_tooltip.py --compare` and
`measure_w622_tooltip.ps1` checked the English K13
scale-4 progress screenshots at 1920 × 1080. The
colored frame previously reached x=1919, with only
its two horizontal endpoints at the last column.
It now runs from x=160 to x=1007. Both sides have
36 of 36 logical samples. The three text bands have
the same 690 bright samples and the same 262-column
ink mask after removing empty columns. This compares
shape, not the meaning of the translations.

After the relay recovered, `verify_w622_game_tests.py --union`
matched each download to GitHub's byte count and SHA-256.
The local log audit matched the W621 roster: all 1,889
GameTests across 826 batches (406, 647, 407, 429).
The missing-module refusal remains in shard 2. The
logs retain 3, 4, 1 and 2 overload notices respectively.
The vent trace recorded 6,000 passes with no measured
inspections after 90 warmup ticks. No test reran.

`match_w622_artifact.py --match` linked the completed
jobs, recovered artifacts, runtime, build, reviewed
screens and edge measurement to the same JAR. This
does not change C6, integrate a branch or approve a Gate.

- Union: `906bb82d229a1cb0a1d2fb115fa5806a444bf94da2e2656ffe4398e36739b84b`.
- Visual review: `326fb22a4cf6dd7664ca7a978d1770151f017c0eee173db66476632f3756921f`.
- Scale-4 frame: `native/c07-w622-s2/terminal-evidence/w622-2-progress.png`, SHA-256 `ae61f6bcf44166c2e33059655c9ea7f2c8ecf3027cc9b9be586fb80d9319ef98`.
- Viewport: `3075c741da3c31ffc246875f287f093fefb2ccb4ef4bb9ddc6e2cebcef59c6dc`.
- Artifact comparison: `d685766a11fa8aecc632aa57e6f5ecd03fd1aafb5a76adafc6e95f839737abf9`.
