# W612 — Localize the classic machine recipe cost in JEI

Version: v1.8.0. Root: Codex. Status: in progress.

[R1355](records/W601.md#r1355-review-the-first-three-full-chinese-production-cases)
shows the unlocalized duration on the Precision Laser Etcher
recipe. This page belongs to the classic category, not the
Precision Assembler category previously checked on W610.

## Scope and checks

- Start from [W611](TASK-W611-LABEL-COMPATIBILITY.md) at
  `6510fdbb0adeef6eb346c396f46c242c59a3effe` in
  `D:/GitHub/arce-v180-w612`, branch
  `codex/v1.8.0-w612-classic-jei-cost`. This branch is for
  testing. Its source does not replace C6 or the running W610 JAR.
- Limit product edits to the classic and precision JEI cost
  rendering, shared caption geometry and the corresponding tests
  in `client/compat/jei`. Reuse the registered process cost
  translation and the authored duration and rate. Preserve the
  existing precision card, slot placement, chance outputs, colors,
  layout bounds and hover behavior. Retain the full translated
  component on overflow without shrinking it.
- Check the built-in English and Chinese formats against the
  classic limits, a long pack in both languages, exact fit,
  half-open hover bounds and clearance above centrifuge results.
  Include the previous precision assertions and the classic
  adapter wiring. Check the exact hosted build, both DataGen
  passes and the complete GameTest roster. Review new real-GPU
  frames on the new JAR separately from the older receipts.
- No recipe, identifier, data, inventory, server, protocol, save,
  build or workflow changes. No approval, integration, retagging
  or repeat of sealed cases. Root maintains this record and the
  shared queue, handoff, status and implementation log.

## Implementation and local verification

`daf87bd611cd0b2e49a630dbb878f1e3d76ffa6e` replaces the literal
cost in the seven classic categories with the existing
`jei.advancedrocketrycommunity.process_cost` component. Both
the precision and classic adapters now use `RecipeCostCaption`
to fit text at normal scale and show complete wrapped text on
hover only when necessary. The classic line uses 148 logical
pixels; the centrifuge hover stops above the first chance slot.
The precision card keeps its 180-pixel caption. The previous
precision test assertions now use the shared geometry.

On JDK 17.0.7, `gradlew.bat --no-daemon --offline --max-workers=2 test`
with seven class filters passes all 22 tests without skips.
The three added tests cover actual format strings, exact width
and overflow, and hover geometry. The compile-only JEI adapter
source check includes the new wiring. Strict validation passes
all 45 checks. The command, XML and log are in
`D:/GitHub/ARCE-Task-Evidence/root-queue/W612-classic-jei-cost/focused-evidence`,
seal `80ed0c17ad246240a62898fa22ef9442756d9679dd5a129fd4cf1cde2c5a97c5`.
The [hosted run](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52311563813)
and actual translated and long-pack frames require their own checks.

## Exact hosted package

All 6,865 tests in 1,227 suites pass with no skips, including
the three new tests, the two classic layout tests and all three
precision tests. Both DataGen passes leave a clean tree. No
resource or recipe changes appear in the archive. The first
package comparison also found a change outside the edited
classes. The untouched `MissionPayload` source builds with the
Resource and Data indices swapped in `PermittedSubclasses`.
Only bytes 1070 and 1072 differ. The audit pins both class hashes,
the identical prefix and the full final attribute on each side.

`D:/GitHub/ARCE-Task-Evidence/root-queue/W612-classic-cost-hosted-52311563813`
contains the following independent receipts:

- JAR: `e2d207e3d111cc2d424470f68fdb675524e928b91b55b05e0c6c6387e536c707`.
- Build seal: `38738583030755422133ab78d9871b840c412d289d4265903ff3c35d0416dc94`.
- GameTest runtime seal: `816985c018f89cc11c32319a1070b299197b9d05c0046d94316a79f14c0cdf46`.
- Union seal: `4ffe4272c3bc60686dfb1940d8ec8316ba0904b422727bbee4b96cbbcc715cb5`.

All six jobs pass. Independent comparison of all four raw Forge
shards, the single runtime, the union copy and the W611 roster
verifies 1,888 tests in 826 batches. No test moved or vanished.

## Combined visual controls

`D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes/w612-combined-view`
is a separate workspace for the new W612 JAR. The five inputs
come from the S47 and S50 scale-three K13 profiles, S51 at scale
four, and S52 and S55 with the default English and Chinese text.
The scenario adds cost and Quote button hovers. It also samples
the assembler header, energy and progress, and opens JEI via
the progress bar on the three profiles with prior click geometry.
These controls do not count toward W610 production totals.

The offline command model checks the candidate and all 132 fixed
requests. Removing the inserted view actions leaves the original
requests, commands, waits and stock checks byte for byte. The
five sessions require 69 task frames. All 16 offline controls pass.
The first new session needs the complete W610 receipts and a free
desktop after the last operator exits and its cooldown ends.

- Admission: `b9f5f4d1d7da2301464e1086ef912d7ee779fefd4f09d6234c8391e019902f54`.
- Offline receipt: `c46b1da4caed0d36116f1c39b8af9e4b8053def4fbeccb26489905f2f63fb72b`.
- Qualification: `6817772684cd17cd7b81fc75bef2c59d5ad924090dabe87fbc7db0592095ebee`.

## Native captures on the W612 artifact

[R1362](records/W601.md#r1362-review-the-five-w612-controls-on-the-combined-client) binds all five cases to
`e2d207e3d111cc2d424470f68fdb675524e928b91b55b05e0c6c6387e536c707`.
The review seal is `d04e2ee6cc5e5f1afbc115a61d5df7dd88c74a34f1f8527f5836caad11c386f3`.
All 69 task frames and all 132 fixed requests match. The
screen-specific findings are separate from the process exit.

- S47 and S50, 1280×720 at scale three. The long English costs
  and Chinese costs fit the card and expand to two lines on
  hover. The English warp buttons begin with complete words and
  Quote exposes the full label. The Chinese labels fit without
  redundant tooltips. The chip message moves off the active
  hotbar but covers both terminal headings.
- S51, 1920×1080 at scale four. The assembler hover combines
  progress with the JEI shortcut. The shortcut opens the correct
  category and Escape returns to the console. Both the 200-tick
  assembler cost and the 1,200-tick Laser Etcher cost expand
  with Chinese units. The terminal titles are clear, but the
  message spans the right item browser.
- S52, 1440×900 at scale two. The four default English assembler
  cards and the Laser Etcher cost fit. Moving the cursor to a
  complete cost adds no redundant tooltip. The receiver strip
  crosses the dim HUD hotbar, not the terminal slots.
- S55, 1440×900 at scale two. All four precision lines and
  the Laser Etcher caption fit in Chinese. The chip instruction
  also crosses the dim HUD hotbar.

Keep the receiver findings open under
[W613](TASK-W613-TERMINAL-NOTICE.md). This is scoped evidence
for the displayed cards and combined controls, not all seven
classic categories, the earlier W611 artifact or integration.
