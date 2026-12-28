# W613 — Keep the satellite terminal refusal clear of controls and titles

Version: v1.8.0. Root: Codex. Status: in progress.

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
