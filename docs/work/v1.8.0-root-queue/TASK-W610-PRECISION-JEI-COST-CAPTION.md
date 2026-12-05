# W610 — Contain the Precision Assembler recipe cost caption

- Version: v1.8.0. Owner and integrator: Codex. Status: hosted regression and scoped real-GPU controls verified; integration pending.
- Finding: [W609](records/W609.md) opens the genuine Precision Assembler
  category from the bar. Its Chinese K13 scale-4 capture shows the
  duration and energy caption extend past the recipe card into the JEI
  sidebar. The default English control does not show this overflow.
- Scope: the Precision Assembler category's duration and energy
  caption and focused layout tests. Start from the tested W609 lineage
  on a separate worktree. Do not change the category identity,
  recipe data, ingredient slots, tooltip shortcut, other categories,
  translations, assets, world data or the frozen C6 candidate.

Keep the caption inside the recipe card at a readable size, and
preserve access to the full translated duration and energy rate when
the caption cannot fit. Use the actual card width and the client font;
do not limit the number of characters by language. Both numeric values
and their units must remain readable.

Verify short captions, long English and Chinese samples, and the hover
boundary with a targeted test. On the exact hosted JAR, reproduce the
K13 Chinese scale-4 click-through and inspect the card and full caption.
Check default English and Chinese without changing recipe navigation.
This is separate from the W609 tooltip result and does not authorize
integration or a release Gate.

## Implementation and verification

`D:/GitHub/arce-v180-w610` on `codex/v1.8.0-w610-precision-jei-caption`
contains commit `ba92e282e58cc971438f1352ea4acb72f87944ff` based on W609.
The caption is drawn at the original font size and baseline. Text that
fits the 180-pixel inner width is unchanged. Otherwise it is abbreviated,
and hovering the caption row reads the original translated component
and wraps it with the same font. There is no reason-code scaling in
the plain-text fit. The JEI tooltip callback is [part of the public category API](https://github.com/mezz/JustEnoughItems/blob/1.20.1/CommonApi/src/main/java/mezz/jei/api/recipe/category/IRecipeCategory.java).
The shared fitter keeps its existing reason-code behavior for other
screens. No ingredients, assets, recipe values or C6 files changed.

The three new cases in `PrecisionRecipeCostCaptionTest` exercise the
existing locale templates, long English and Chinese captions, recovery
of the original values, and both sides of the hover boundary. Strict
repository checks pass 45 checks, and Git diff checks pass.
The exact [hosted regression](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/47493406879)
passes the independently verified build: 6,773 unit tests, zero failures,
errors or skips, and both DataGen runs clean. Relative to W609 the JAR
changes two client classes and adds one; all 1,938 asset and data members
are identical. The JAR SHA-256 is
`cd346f3f29285ec00c874f6c14f424c8c618f2d09d2f06e1359bc635f858400e`.
The verified build in `root-queue/W610-caption-hosted-47493406879/verified-build`
is sealed as `5573e394137aa20aa586b013a7de5fabde80d41750d74b9ecdf1bdaa93f91fe7`.

`verify_w610_game_tests.py --runtime` verifies the four member hashes
in the official GameTest runtime and that its release JAR is byte-for-byte
the verified build. The runtime binding in
`root-queue/W610-caption-hosted-47493406879/verified-gametest-runtime` has
seal `1bf14b6d135a0bf5e330a3677081953351af01abf394454e84f6f4ce40ce1ca3`.
`verify_w610_game_tests.py --union <runtime seal>` verifies all four
successful shard reports against the unchanged W609 roster: 406, 647,
406, and 429 cases. The individual and aggregate artifact reports and
retained logs match. An independent replay of the native Forge logs
with the exact W610 commit's checker confirms 1,888 GameTests in 826
batches, with the existing log expectations and warning ceilings.
The union in `root-queue/W610-caption-hosted-47493406879/verified-native-union`
is sealed as `ff0025c9814e1813eec5abab01a556a7a3dd8b46bd3c8eec3c5e45e46ee805ac`.

AGY's tool-denied review of the public diff is sealed in
`root-queue/W610-agy-review/review-evidence` as
`e7ee08538ca6b5712040bb1f11dab280cf029b3d34d15638389bfe4b8682dec2`.
The follow-up source check confirms that the ordinary caption branch
cannot return a sub-unit scale, and that the bound row uses the original
unstyled numeric arguments to the existing translations. The review
did not execute tests.

`prepare_w610_caption_checks.py --plan` verifies three native prefixes:
Chinese K13 at scale 4 and default English and Chinese at scale 2,
all with real JEI and the original 98-member S8 source. The two extra
actions move to the caption and capture an F2 frame after the original
recipe click-through, before the unchanged Escape. It preserves the
original server staging and all other requests. The offline-only plan
in `w604-solar-recipes/w610-caption-plan-evidence` has seal
`bc5795a14d7841c02d4b1b756be0de4250305490829012864936797a3642f39c`.
The three controls are now bound to the exact hosted JAR in
`w604-solar-recipes/w610-caption-replay/offline-evidence`, seal
`1e5ca2163ae657da347b5806e179f411027cc211b787bd742693d066dce5c565`.
This was the pre-launch admission, not the result of the controls below.

## Real-GPU caption controls (2026-12-05)

`PYTHONUTF8=1` and `python -X utf8 -B -u run_w610_caption_replay.py --series <admission> <offline seal>`
run the three original prefixes serially on the exact hosted JAR above.
The `m350c` terminal supplies time only, and each control copies the same
unchanged S8 source. All queue and operator exits are 0; no control
exports a world, and the disposable server, client and input copies are
removed. The Forge 47.4.10 / Java 17 client logs identify the NVIDIA
GeForce RTX 3070 Laptop GPU with driver 566.36 and the JEI GUI startup.

| Control | Authored groups / wire | Review of the original F2 frames |
|---|---:|---|
| S51, K13 Chinese, scale 4, 1920×1080 | 7 / 11 | Both visible captions end inside their own cards, with `200` ticks and `10` FE/t readable. Hover shows the full translated line wrapped onto two lines. |
| S52, default English, scale 2, 1440×900 | 8 / 12 | Four visible costs fit without truncation, including `200 t / 10 FE/t` and `900 t / 100 FE/t`. Hover adds no redundant tooltip. |
| S55, default Chinese, scale 2, 1440×900 | 8 / 12 | Four visible costs fit at the same scale; ticks and FE per tick are readable. Hover adds no redundant tooltip. |

All three open the genuine Precision Assembler category from the progress
bar and return to the running machine with Escape. The new
`audit_w610_caption_visual.py <observations.json>` command exits 0 after
matching the nine reviewed F2 files and their hashes to the three native
terminals. The review at `w604-solar-recipes/w610-caption-replay/visual-review-evidence`
is sealed as `0383153cf047f4fa2a2f1c679d0a5ab9955b856dd18d3c87d2c0a5950b3511e5`.
The original F2 files are in the sibling `native/<label>/terminal-evidence`.
This is scoped V1 evidence for W610, not a complete I08 replay, integration
approval, or a change to C6 or any Required Gate. The sealed hosted and
W609 tests were not rerun.
