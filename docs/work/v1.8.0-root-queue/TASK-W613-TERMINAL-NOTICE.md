# W613 — Keep the satellite terminal refusal clear of controls and titles

Version: v1.8.0. Root: Codex. Status: scoped checks complete; integration open.

The [W610 frame review](records/W601.md#r1361-verify-the-last-fullscreen-cases-and-the-complete-w610-request-set)
distinguishes inventory overlap from overlap with the dimmed HUD.
The W612 S47 terminal `c15317e79d78b0cd5bbe6b229d2754d695c737e2e0f35073b6a52951e07d46e4`
moves the long message off the slots, but obscures both headings.
The red operation code and an abbreviated reason are also present.

## Scope

Use `D:/GitHub/arce-v180-w613`, branch
`codex/v1.8.0-w613-terminal-notice`, based on W612
`daf87bd611cd0b2e49a630dbb878f1e3d76ffa6e`. Only the client
terminal notice layout, dispatch, status display helper and
their focused tests may change. Keep the server action bar,
the full localized reason, error code, hover, menus and slot
geometry. Preserve nonmatching messages and all unrelated
screens. Do not change C6, the shared product, server, network,
data, builds or acceptance criteria.

## Checks

- Exercise compact, medium, full and resized geometry including
  the threshold for a separate notice. Check exact status identity
  independently of locale and distinguish messages with extra text.
- Check the focused tests, development regression, original default
  and long receiver messages, titles, hover text and actual slot
  separation on the exact test revision. Keep the W612 observations
  separate. No Gate decision or integration is included.

## Test revision

`0c7f6959b94c102e21df952378dc7fe180c17794` checks the actual
component against the server-selected terminal status. On an
exact match, a duplicate strip may use the space below or
above the panel, bounded by the panel columns. The lower
position reserves 52 logical pixels for the HUD. At 240
logical pixels there is no spare row. Keep the existing
status, code and full-text hover there rather than painting
a second copy over the panel. Other messages still use
the previous rules.

Four new tests exercise the 240 and 270 layouts, the lower
placement threshold, every height from 234 to 1,080, and
structural message identity including arguments, styles and
additional text. The [hosted run](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52326848184)
uses this revision. The test branch does not replace W612.

## Hosted build

The build passes 6,869 tests in 1,228 suites, including the
four new cases and 16 other named checks. Both DataGen passes
leave clean trees. The audit initially stopped on the nested
`ScreenNoticeLayout$Bounds.class`. The record declaration moves
from source line 35 to 51. Exactly eight line-number entries
change accordingly. Replacing only those entries reproduces
the hosted class byte for byte. The other two changed classes
are the two edited client classes. No resource changed.

Evidence under
`D:/GitHub/ARCE-Task-Evidence/root-queue/W613-terminal-notice-hosted-52326848184`:

- Packaged JAR: `94af0c0e8b095895eeafe653aa48cab3631eb716a512f6716377f59a2a20c170`.
- Verified build: `2bb2b07ea86f43d7ff801f708a164e0f36e0b6ccf0eba5fa70d5ac784560faf3`.
- Single GameTest runtime: `84cd327c4043f9a8564b396b61f3bcc1cfb0826fd8931981ab3f4daad78d0e3c`.

All six jobs finished successfully. The raw Forge log audit
matches 1,888 distinct tests in 826 batches on the four shards
to the W612 roster, with one runtime. The union seal is
`c5384fc0bb103d8b130f4d6c3077dc6011538d3d16db4c46e155ca003f415807`.

## Native controls

Use only the new `w604-solar-recipes/w613-terminal-view`
profiles S47, S50, S51, S52 and S55. They cover both languages,
the long pack at scales 3 and 4, and the two resized defaults.
Each copy comes from the 98-file S8 source. Require the original
empty chip and the server result 16, then record the terminal,
the title or the separate notice, and the status hover. The
offline inputs have 17 authored groups, 32 fixed requests and
130 command checks. All 16 control and dispatch tests pass.

- Admission: `fc84412d86df56080b5e76f5d208075b2436e8b7da23ba6adfac865372b87cd7`.
- Offline: `c639b020075aed9a839603cfbff1c407f240dbc2b0a50c878f85ea5014227adf`.
- Tests: `d8e8a4659705f93eb3707d32d20aba84b5c3ebeac12987b2ef9ac7548ac8abc6`.

## Visual review

[Five native controls](records/W601.md#r1367-review-the-satellite-terminal-status-on-w613) use the hosted
JAR above and record 15 task frames. The server selects
result 16 in each case. The red inline status always includes
`[RECEIVER_REQUIRED]`; hovering it reveals the full reason
and code.

- At 1280×720, scale 3 (S47 and S50), no extra strip covers
  the headings, slots or actions. Hovering the English title
  shows the complete repeated translation. The repeated
  Chinese title already fits without a tooltip.
- At 1920×1080, scale 4 (S51), both Chinese copies fit in
  a single strip above the panel, stopping before the JEI
  buttons. Some dim background text is visible through the
  strip. This is separate from the terminal headings.
- At 1440×900, scale 2 (S52 and S55), both default languages
  fit below the terminal and above the dim HUD hotbar. Neither
  strip opens an unnecessary hover. The English inline tooltip
  extends over part of the item browser only while pointing at
  the status, not as a persistent notice.

These checks address the duplicate notification in the five
tested profiles. They do not cover unrelated notices, every
resource pack, other screens, integration or release.
