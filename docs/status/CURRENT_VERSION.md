# CURRENT_VERSION

```yaml
current_version: v1.0.0
status: IN_PROGRESS
next_action: Review remaining adjacent-chunk loading and expiry behavior plus candidate acceptance gaps in docs/releases/v1.0.0/RELEASE-EVIDENCE.md; controlled native queue recovery and pending-player logout pass, genuine storage ordering and final v1.0 Gates remain open, no long-load work
last_updated: 2026-09-06
prerequisite_version: v0.9.0
prerequisite_status: PASSED
prerequisite_merge_commit: a7196ff9b22220c344071a1af69a663036f76aef
work_branch: codex/v1.0.0-stable-core
base_commit: 34b2e99b48a33f4ba8905b6a69a38efee1649d3f
build: 1.20.1-1.0.0-dev
tested_implementation_commit: ""
artifact_sha256: ""
```

The accepted Beta identity, approvals and published artifact remain immutable in
[v0.9.0 GATE-STATUS](../releases/v0.9.0/GATE-STATUS.md); the
[v1.0 implementation log](../work/v1.0.0-implementation-log.md) records inherited acceptance work.
The v1.0 stabilization scope excludes v1.1+ features; development checks are neither a frozen
release-candidate identity nor stable approval.

## Active development checkout

The acceptance cursor stays at the earliest unfinished release Gate; v1.8 development proceeds
separately under [ADR-060](../decisions/ADR-060-V180-DEVELOPMENT-BASELINE-EXCEPTION.md).

```yaml
active_development_version: v1.8.0
active_development_branch: codex/v1.8.0-classic-content
status: IN_PROGRESS
phase: IMPLEMENTING
root: Codex (AGENTS.md section 13, since 2026-12-03)
task_queue: docs/work/v1.8.0-root-queue/QUEUE.md
completion_plan: docs/status/COMPLETION-PLAN.md
development_log: docs/work/v1.8.0-implementation-log.md
accepted_development_baseline: 55da6a58842762c382edce0a5a842d06bb76ff6e
runtime_build: 1.20.1-1.8.0-dev
latest_code_commit: "9ae47fee3 (W623: independent Moon HUD requests and tests; no C6 product change). Earlier harness history, including b32a0cb14, is in docs/work/v1.8.0-implementation-log.md."
latest_hosted_regression: run 45195645440 at 60ead06cf passed (W461's and W463's merges and R664, R665); governance run 45195645531 passed. Candidate C6's own run is 44770334930 at `c8fa16e16` (attempt 1). Earlier entries are in the implementation log `docs/work/v1.8.0-implementation-log.md`, section "Commit and hosted regression history (moved 2026-11-10)".
latest_local_regression: 9a6091e25 on 2026-12-03; clean build, 6766 unit tests, clean runData diff, all 1886 GameTests and log checker passed. Local harness evidence, not a release approval.
ledger_planned_units: 0
asset_review_items: 0
required_gates_approved: none
last_updated: 2026-12-31
```

## Current state

Candidate C6 is the accounting-enabled candidate at `c8fa16e16be87554f26c402546733df6555d15e6`
(Root decision R581), with JAR SHA-256
`9f7e9d1ef708e27fa5778ca3c72ea3b3605f889465ae0d0d1054a890eb808dd4`.
In this file, W numbers identify tasks and their records, R numbers without a hyphen identify Root
decisions in [QUEUE](../work/v1.8.0-root-queue/QUEUE.md), and R- numbers identify entries of the
[risk register](../11-RISK-REGISTER.md); K numbers identify the final campaign's
[preparation packages](../work/v1.8.0-root-queue/records/CAMPAIGN-PREP-BREAKDOWN.md).
P numbers identify items in the owner's final packet, O numbers its resource arrangements,
and D numbers owner-brief decisions unless explicitly described as bay-deployment steps.
Codes such as P1-F8, R5(c), F9, N2, E4 and BI O-veto are the original design/matrix row identifiers
in the linked task evidence, not additional owner-packet items.

- **Candidate evidence.** C6's hosted run passed 1,886 GameTests; the native integrated campaign's
  attempt 2 ended with 74 PASS and 4 FAILED of 78 families, and the separately rerun
  `cargo-X03-REPAIR` passed both fresh-root-3 and upgraded-root-2 world origins after the Windows
  path-length harness failure. The original campaign remains FAILED, including the R-044
  `cargo-G2-REUSE`, `w336-downgrade` and `accounting-root3-old-jar` families; identities, native
  evidence paths and fingerprints are in [C6-SWITCH-REPORT section 2.1](../work/v1.8.0-root-queue/records/C6-SWITCH-REPORT.md#21-candidate-c6).
- **Crash and storage-fault evidence.** X01 is the application-level crash replay: with W448's
  harness repairs, 72 of 82 states pass both starts and 10 Windows late-loss states fail; W451
  observed no quantity lost or created in its lost-history states, but authority/history loss
  remains and the next operation is untested. X02 is the storage-fault matrix: retaining the two
  original bay-receipt images as R636 requires gives 49 SEEN_HELD, 14 CAUGHT_LATER, 5 NOT_CAUGHT,
  0 INCOMPLETE and 4 NOT_APPLICABLE; [C6-SWITCH-REPORT section 13](../work/v1.8.0-root-queue/records/C6-SWITCH-REPORT.md#13-x01-to-x03-c6-results-recorded-dispositions-and-residuals)
  retains the original runs, the alternative repaired-image tally and R636/R639 classifications.
- **Preparation packages.** The final campaign packages are delivered; delivery is not campaign
  execution, and the accepted partial packages retain their uncovered steps under R638, R642,
  R647, R655 and R661. K02 is accepted as partial ([W447](../work/v1.8.0-root-queue/records/W447.md), R661; latest counts
  under R666 and R667 in "Partial packages and checklist integration" below): its flight matrix now has 7 PASS and
  3 FAIL that are NOT_REACHABLE_ON_C6, all 89 sealed native cuts have a passing C6 run, and four of W437's legacy
  disassembly rows remain NOT_REACHABLE_ON_C6. W447's first counts (flight 5 PASS and 5 FAIL; cuts 81 PASS
  and 8 FAIL) stay in its record as history. K20's checklist second pass is merged ([W456](../work/v1.8.0-root-queue/records/W456.md), R654), K12 is accepted
  as partial ([W454](../work/v1.8.0-root-queue/records/W454.md), R655), and [QUEUE](../work/v1.8.0-root-queue/QUEUE.md) records each package's boundary.
- **Assets and accounting.** The asset plan has no REVIEW or IMPORT entries and retains
  89 IMPORTED, 365 EXCLUDE and 444 REGENERATE files under
  [ADR-062 revision 7](../decisions/ADR-062-CLASSIC-CONTENT-DISPOSITIONS-AND-BATCHES.md);
  provenance approval remains separate. W602/W603 replace the vanilla ore
  substrates and seven spaceflight icons on a separate tested branch.
  [W605](../work/v1.8.0-root-queue/records/W605.md) replaces the vanilla stone
  background of the mod's Classic Progress tab with an original tile.
  Its first build passes both art tests but fails the archived graph's
  citation check. The corrected JAR passes all 6,772 unit tests and both
  deterministic DataGen runs. The same JAR passes its scoped real-GPU
  background open, pan and reload. Its hosted regression fails at the
  sixteen-vent warmup and a separate shard is cancelled before its final
  result. [W606](../work/v1.8.0-root-queue/records/W606.md) passes all
  1,886 GameTests but confirms a transient loss of native vent tracking
  before entity storage loads. [W607](../work/v1.8.0-root-queue/records/W607.md)
  qualifies the test fixture before vent placement, with no changed
  production code or performance thresholds. Its hosted build and both
  DataGen checks pass, and the 1,950 packaged asset and data entries
  match W605 byte for byte. All 1,886 hosted GameTests pass, including
  the unchanged 16-vent warmup and 6,000 authority passes. The frozen
  C6 build, integration and human provenance approval are unchanged.
  C6 is unchanged. Signed per-fluid accounting is active
  (`EscrowAccountingFormat.ENABLED = true`, activation `5951d6df2`), so native worlds write
  root-3 ledgers; [FUEL-ADMISSION-REPORT](../work/v1.8.0-root-queue/records/FUEL-ADMISSION-REPORT.md) lists 31 prerequisites as
  15 DONE, 11 PARTIAL and 5 OPEN, without enabling admission.
- **Owner's packet and release boundary.** [OWNER-FINAL-PACKET-DRAFT](../work/v1.8.0-root-queue/records/OWNER-FINAL-PACKET-DRAFT.md)
  carries C6's results under R652 and Root's decisions R679 to R684 under the owner's 2026-11-24
  delegation. The bay, the cargo loading/unloading switches for items and fluids, and the separate
  fuel loader stay off in v1.8 (R682); the final real-client/reference-node campaign, remaining
  evidence, P11 and release documentation are still required, and no Required Gate is approved.
- **Independent client checks.** [W623](../work/v1.8.0-root-queue/records/W623.md)
  reached the Moon HUD from a clean K16/v2 copy in 68.870 seconds. F3, F1 and
  resource reload have separate GPU and server receipts for English scale 3
  with W571 scene settings. Chinese layout, reload and resize observations
  also cover the environment and oxygen panels at effective scales 3 and 4.
  The I06 workstation swaps and matched Venus/Space visor views have
  separate C6 evidence. They do not qualify a restart parent or Gate.
- **Latest campaign execution.** Round 23 is sealed with stopped rows, not
  passed. [W597](../work/v1.8.0-root-queue/records/W597.md) records seven native
  attempts and 102 selected sessions not run. J14 and I08 stopped at their
  Moon prerequisite; I06 stopped at generator placement. Round 22's input
  overlays ([W598](../work/v1.8.0-root-queue/records/W598.md)) now have
  offline-qualified replay inputs for 30 original B06, A02, E01
  and I07 sessions. [W623](../work/v1.8.0-root-queue/records/W623.md)
  reuses I07 flat-r13. Flat-r14 has partial obstruction; flat-r15 through flat-r17
  each have six views without chat. The four smooth-lighting motor scenes
  (rmooth-r14–r17) now have both lighting records and six views apiece.
  R1597 maps all 287 screenshot targets and six clips for flat-r18, rmooth-r13
  and rmooth-r18. Retain the flat assembly and smooth pickup interruptions;
  separate display fixtures do not prove acquisition. Some chat overlaps
  held-item, frame and particle views. Visual approval remains open.
  B06 s0–s5 have six actual Moon round trips and twelve paid legs.
  Retain the initial s1 aim failure. Centering the loader restored the
  required fuel state. An extra loader cycle in s5 left 296 after return.
  Retain the internal labels and English clipping. No export follows s5.
  A02 s0 restored the room and produced
  a 78-file export. A02 s1 completed the Moon return with a single saved rocket.
  Steps 15 and 19 retain raw cross-location comparison failures. The independent
  relocation review matches all four receipts and binds the 80-file export only to s2.
  A02 s2 completed both station legs and the mission claim. Its 84-file
  export is bound only to s3. Station steps 20–21 retain raw binding failures.
  R1593 retains partial chat overlap on the above-limit kit check.
  R1596 separately observed the exact one-station boundary: a fresh actor
  created one station, then saw the full refusal and retained the second kit.
  A02 s3–s7 now have consecutive restart observations without new flights.
  Preserve the initial s4 input failure, corrected fullscreen controls and
  truncated bilingual terminal notices. No export follows s7.
  R1599 indexes all 30 W598 entries; none is queued for replay.
  This is an execution index, not approval of the original sessions.
  R1598 completed both E01 research claims, four legs and two restarts.
  Keeping the occupied Mars column loaded through the transfer allowed the
  original countdown checks to observe the Venus launch. The mark was
  removed before saving. Retain R1590's unloaded interruption and the
  earlier boarding, recording, stopped-mission and cross-location failures.
  Relocation and four paid legs were independently checked; 94 fuel remains.
  The final restart has no export. Visual review remains open.
  R1588 verified the queued recorder
  on the independent station creation and flight (56 requests, 350 frames).
  Preserve the raw content comparison and the two-origin review.
  The separate
  G06 observation passes its original stock checks in all 29 assigned
  groups after an encoding-only launcher retry. The complete capture
  does not score the full G06 root or explain the historical stock stop.
  [W600](../work/v1.8.0-root-queue/records/W600.md) reproduced all three
  stops on C6, then passed the same checks on the adjusted prefixes: J14
  and I08 travel before their protected Moon access, and I06 aims at its
  intended support block. [W601](../work/v1.8.0-root-queue/records/W601.md)
  admitted the repaired full scenarios after fresh native smoke and
  structural checks. I06's two-client successor passed its 25-group
  parent and six original restart groups plus both keeper checks on
  the exact 78-file export. A non-op player kept the Space controller
  loaded while the observer captured the visible Overworld beam.
  The server recorded nine mined cells and nine output items, and
  subsequent layer progress during capture. This is not whole-row
  or authenticated V2 coverage. On the Moon, the full I08 parent
  passed 173/173 groups, including the raised support and the original
  air and stock checks at `mine-163` with the verified 0.9-second
  hold. A matched comparison at the first restart's `mine-169` stop
  reproduced the aluminum-ore air failure at 0.7 seconds and passed the
  original air and inventory checks at 0.9 seconds. Both runs were
  grounded and aimed at the same ore. The exact parent is intact;
  the comparison exported no world. I08's scoped native arc test
  restored formation by placing the rear generator above the plug,
  then verified downward power, both inputs and one steel ingot
  after the original 302 seconds. The complete first restart
  retains the measured positions and replaces the two legacy
  shell and cavity writes with exact read-only checks. It passes
  146/146 groups and exports 91 files cleanly from the unchanged
  parent. Both original steel-output groups pass their slot and
  stock checks. The second restart's measured-aim retry passes
  14/14, including both original steel extractions and the
  checkpoint. Its 91-file clean export is verified; the first
  export and stopped-attempt evidence remain intact. The next
  original session, `s1`, stops at 38/75: the steel placement
  passes, but the trigger clicks the iron below the lever at
  `g38`. It exports no world. The measured retry consumes the steel
  block and passes the original four-plate stock check, but stops
  at 38/75 before the reset click: the four plates occupy the slot
  that its new empty-hand guard checks. The original 91-file export
  is intact. A two-group native witness on the same bed verifies
  an ordinary hand swap, grounded lever reset and restoration of
  the existing iron plates and stock. The production and reset
  frames stay below the unchanged response limit and preserve all
  75 original groups and 2,720 seconds of waits.
  The replay starts from the exact second export after J14's clean
  release and passes client identity. The full S1 session completes
  all 75 original groups in 76 frames, including the real four-plate
  output, lever reset and stock restoration. It exits cleanly and
  seals a new 91-file restart export without modifying its source.
  The original one-group checkpoint restarts that exact export,
  verifies its client identity and save/visual group, and seals the
  clean 91-file S2 input. Its arc and press approaches are checked
  against that export and the original stock oracles. Both full S2
  attempts pass the repaired loaded checks and placements but stop at
  90/112 groups on the original solar-array stock predicate. In the
  sampled retry, 17 of 18 inspected slots match; only the third
  hotbar slot fails the expected item-and-count check. Its actual
  contents were not read. The frozen candidate contains separate
  `solar_panel` and `solar_array_panel` recipes with the same shaped
  input and different outputs. The separate W604 development branch
  changes only the array panel's arrangement and passes deterministic
  generation and the full 1,888-test hosted regression. Its full S2 replay starts
  from the original 91-file checkpoint, passes both native solar stock
  predicates and completes all 112 original groups. The clean 94-file
  W604 export passes all 16 native continuation groups, with the source
  unchanged and a separate clean export. S3 restarts that export and
  produces the first steel ingot, but the first extraction stock
  check stops after the authored camera lands one block lower and
  aims below the output hatch. The original stop exports nothing.
  The corrected S3 rerun uses the hatch approach that passed on both
  sides in the continuation, with all stock predicates unchanged.
  On the same export it passes the first extraction and both actions
  of the first input group and stops after 54 of 75 groups. The
  press block is placed, but the unsupported lever aim lands on the
  iron support and the original consumption predicate fails. That
  attempt exports nothing. The next replay binds the two lever
  aims to the grounded approach already seen in S2, keeps the
  original predicates, and passes native identity, pressure-block
  placement, press consumption and stock checks at the previous
  `g54` stop. All 75 authored groups and 96 wire requests pass,
  and the original restart checkpoint passes on its clean 94-file
  source, retaining a separate verified export and native frame.
  Both S4 specs pass offline wire checks after regenerating eight
  same-chunk loaded representatives. S4 starts on its own actual
  checkpoint export, passes native identity and its first original
  extraction and input predicates. The full S4 run passes 90
  authored groups and 122 wire requests, including the original
  press, precision assembler and station placement checks. Its
  original continuation also passes and produces a clean
  94-file export. S5 and its continuation pass offline wire
  checks with the original staging and support unchanged; the
  separate S5 dispatcher binds that actual continuation export.
  After C6's verified release and cooldown, S5 completes 86
  groups and 117 wire requests, with the original press
  stock and gravity controller crafting and placement
  checks. Its original four-group/six-wire continuation
  restarts the exact main save and produces a new verified
  94-file export. It supplies the qualified S6 world with
  both persisted station controls and an in-flight steel
  job. The S6 dispatcher now binds that export and both
  original wire payloads, with staging, waits and the
  cross-restart advanced circuit plate check preserved.
  S6 and its original restart pass on W604: 82 groups and
  106 wire requests, then six groups and nine wire requests.
  The arc and press stock predicates pass. The first
  precision plate is already in the saved machine on exit;
  the restart reads and extracts it, and preserves exactly
  one in player slot 11. The 94-file continuation export
  supplies the second advanced-plate job, still active at
  49 of 900 ticks, and the original station support for S7.
  S7 and its original restart pass: 94 groups and 124 wire
  requests, then eight groups and ten wire requests. Seven
  original steel outputs pass before the main save. The eighth
  job is saved at 2,045 of 6,000 ticks and produces its ingot
  after the restart. The station orientation persists. S8's
  source audit uses the exact S7 export, with the next job saved
  at 40 of 6,000 ticks. The full empty-hand S8 retry passes 71
  authored groups and 119 wire requests, including the ninth steel
  job, all six tower returns, twelve placements, `SUCCESS`,
  `ASSEMBLED` and the original flush. The independent audit of the
  clean 98-file export reads the five-block assembled rocket, all
  twelve tower blocks and the station orientation controller from
  disk. W604's S2–S22 and S24–S26 sessions pass. The separate full S16 retry
  verifies the two 2560×1440 fullscreen pointer samples, the
  1280×720 return, the resize, and all 64 groups and 141 requests.
  It leaves the earlier unknown fullscreen observation unchanged.
  S17–S22 each complete 64 groups and 141 requests with the strict
  Options checks. S23's original run stops at a zero-size Win32 client
  rectangle. Its full replay from the same S8 export then passes all
  64 groups, 141 requests, the open rocket console and strict Options.
  S2–S45 are complete on W604. S27 verifies normal 2,000-FE terminal
  charging and Earth-orbit survey registration. Later cases use the
  same survey ID and exact immediate exports. The original S36 checker
  rejected the intended 2240×1260 resize; an independent review confirms
  the actual viewport, three groups, five requests and unchanged 74-file
  export. S37–S45 pass their original per-case sizes after the
  independent C6 time handoff, and S45 closes without an export.
  S46–S63 pass offline production/JEI preflight on their separate
  S8 source. The initial S46 pilot stops before Java because the
  legacy queue lacks its private S8 manifest. With the same 98
  files and metadata in the expected layout, a fresh S46 pilot
  passes 15 authored groups and 26 requests, with the genuine
  JEI recipe confirmed in the native capture. The K13 scale-2
  Precision Assembler long-text layout fails: the title overflows
  and resource labels overlap. See
  [R1277](../work/v1.8.0-root-queue/records/W601.md#r1277-verify-the-native-s46-result-and-retain-the-long-text-defect).
  [W608](../work/v1.8.0-root-queue/TASK-W608-PRECISION-ASSEMBLER-LONG-TEXT.md)
  bounds those labels and restores the full text on hover on a
  separate candidate branch. The independently verified hosted build
  passes 6,768 unit tests and both DataGen inventories are clean.
  All 1,888 hosted GameTests pass. The native W608 S46 replay
  passes 15 groups and 26 requests; S47 and S49 each pass their
  7-group and 11-request prefixes. The S51 case that previously
  stopped before join succeeds on a fresh runtime (Chinese scale 4,
  7 groups and 11 requests), as do both default-language controls
  (8 groups and 12 requests each). The six planned label captures
  are reviewed; abbreviated labels reveal their full text. The
  W608 progress-hover and JEI tooltip still overlap. [W609](../work/v1.8.0-root-queue/records/W609.md)
  combines them on a separate branch. The hosted build passes
  6,770 tests and both DataGen runs. All three native controls
  confirm the single tooltip and FE boundary; real JEI navigation
  works with JEI, and numeric progress is readable without it.
  The exact hosted GameTest union also passes all 1,888 cases.
  W609 integration remains open. The separate recipe-card caption
  fix [W610](../work/v1.8.0-root-queue/TASK-W610-PRECISION-JEI-COST-CAPTION.md)
  passes its separate hosted build, including 6,773 unit tests,
  both DataGen runs and all 1,888 GameTests. The three scoped
  real-GPU controls confirm that the K13 scale-4 caption fits
  and reveals the complete translation on hover, while default
  English and Chinese fit without a redundant tooltip. W610
  integration and complete I08 acceptance remain open.
  [R1345](../work/v1.8.0-root-queue/records/W601.md#r1345-admit-the-remaining-full-i08-production-cases-on-w610)
  admits the 17 full S47–S63 production cases on that
  JAR. All original fixed requests match. The separate
  [R1346](../work/v1.8.0-root-queue/records/W601.md#r1346-guard-the-unexecuted-i08-production-dispatch)
  dispatcher checks pass offline. [R1352–R1353](../work/v1.8.0-root-queue/records/W601.md#r1352-run-the-original-w610-production-route-for-s47)
  verify a clean time-only handoff and correct the S48 pre-Java
  refusal by checking the new private S8 copy separately.
  [R1354](../work/v1.8.0-root-queue/records/W601.md#r1354-pass-s48-and-review-the-first-two-full-production-captures)
  and [R1355](../work/v1.8.0-root-queue/records/W601.md#r1355-review-the-first-three-full-chinese-production-cases)
  verify S47–S51.
  [R1356](../work/v1.8.0-root-queue/records/W601.md#r1356-verify-the-two-resized-english-sessions-and-retain-the-s54-interruption)
  and [R1357](../work/v1.8.0-root-queue/records/W601.md#r1357-verify-s54-from-the-original-inputs-after-the-interruption)
  cover the independent S54 after external interference.
  [R1358](../work/v1.8.0-root-queue/records/W601.md#r1358-complete-the-resized-chinese-production-cases)
  covers S55–S57.
  [R1359](../work/v1.8.0-root-queue/records/W601.md#r1359-review-the-english-fullscreen-cases-at-the-actual-task-size)
  and [R1361](../work/v1.8.0-root-queue/records/W601.md#r1361-verify-the-last-fullscreen-cases-and-the-complete-w610-request-set)
  close the fullscreen cases and verify all 17 original routes:
  454 fixed requests and 119 reviewed task frames. The English
  warp actions show partial words. The receiver instruction
  crosses inventory slots or the dim HUD hotbar, and the
  Chinese Laser Etcher still says `ticks` on W610.
  [W611](../work/v1.8.0-root-queue/TASK-W611-LABEL-COMPATIBILITY.md)
  resolves three client conflicts between W517 and W610 on
  a separate branch. Hosted checks pass all 6,862 unit tests,
  both DataGen passes and all 1,888 GameTests.
  [W612](../work/v1.8.0-root-queue/TASK-W612-CLASSIC-JEI-COST.md)
  adds localized classic costs. All 6,865 hosted unit tests
  and two DataGen checks pass, as do all 1,888 GameTests.
  The [five W612 controls](../work/v1.8.0-root-queue/records/W601.md#r1362-review-the-five-w612-controls-on-the-combined-client)
  verify 132 fixed requests and 69 native task frames. Long
  costs expand on hover, the Chinese Laser Etcher uses localized
  units and the English warp actions show complete first words.
  The W612 receiver notice still overlaps headings or background UI.
  [W613](../work/v1.8.0-root-queue/TASK-W613-TERMINAL-NOTICE.md)
  verifies 6,869 unit tests, two DataGen passes, 1,888 GameTests
  and [five native controls](../work/v1.8.0-root-queue/records/W601.md#r1367-review-the-satellite-terminal-status-on-w613).
  The mirrored status stays off the titles, hotbar and JEI
  buttons. Full I08 acceptance and integration remain open.
  [W614](../work/v1.8.0-root-queue/TASK-W614-PACKAGE-COMPATIBILITY.md)
  combines W607 and W613 for testing only. The exact two-parent
  tree and 24 target digests match.
  The hosted JAR matches all 6,703 intended members. All
  6,875 unit tests, two DataGen runs and 1,888 GameTests
  verified, including 6,000 vent passes. The 16 server-overload
  warnings are retained; this is not performance acceptance.
  There is no visual verdict for this combined JAR.
  [W615](../work/v1.8.0-root-queue/TASK-W615-SATELLITE-INVALID-CONTROL.md)
  confirmed result 18, a clear hotbar and full status hover
  text on W614 without JEI. The two input series cover English
  and Simplified Chinese at 1280×720, GUI scales 2 and 3. These
  56 frames do not change the C6 verdict or cover the suit
  workstation.
  [W616](../work/v1.8.0-root-queue/TASK-W616-WORKSTATION-INSTALL-FEEDBACK.md)
  at `093964a89` on W614 has 6,876 unit tests, two clean
  DataGen runs, 1,889 GameTests and six reviewed sessions.
  Four show a repeated empty-module message. The client
  change in [W619](../work/v1.8.0-root-queue/TASK-W619-WORKSTATION-NOTICE.md)
  at `cf1375d85` has 6,879 verified unit tests, two clean
  DataGen runs and the same 1,889 GameTests. All six native
  comparisons and 54 reviewed frames are sealed. Matching
  W616 and W619 foreground masks confirm the same text.
  One instruction is visible in each W619 refusal, clear
  of the menu and hotbar. This is branch evidence only.
  [W620](../work/v1.8.0-root-queue/TASK-W620-ROLLING-JEI-COST.md)
  on W619 bounds the Rolling Machine cost at `157ddd412`.
  Its hosted run verified 6,882 unit tests, two clean
  DataGen runs and 1,889 GameTests. After a prejoin
  timeout, all five fresh controls completed. Default
  costs fit and K13 expands. The scale-4 upper cost
  already had a tooltip on entry. Console progress and
  the JEI shortcut overlap in four of the five profiles.
  [W621](../work/v1.8.0-root-queue/TASK-W621-ROLLING-PROGRESS-TOOLTIP.md#five-profile-review)
  at `0c8b9e9e2` passed 51 focused and 6,884 hosted unit
  tests, two clean DataGen runs and 1,889 GameTests.
  The five console views show one tooltip each. The
  scale-4 first card is unobstructed before hover. The
  [right edge](../work/v1.8.0-root-queue/TASK-W622-ROLLING-TOOLTIP-EDGE.md#five-profile-review-and-log-comparison)
  correction at `89fb172c5` passed 53 focused and
  6,886 hosted unit tests, two clean DataGen runs
  and 1,889 GameTests. Five profiles and 15 F2 frames
  verify the correction on this branch. The scale-4
  frame is fully visible with the original text mask.
  Integration and release review remain separate.
  [W618](../work/v1.8.0-root-queue/TASK-W618-VENT-CHAT-CONTROL.md)
  isolated the scale-3 overlap from [W617](../work/v1.8.0-root-queue/TASK-W617-VENT-HAND-REVIEW.md).
  Without test chat the vent refusals are readable in both languages.

  **J14 on C6.** The clean replay from the original fixture, with no
  observer, passes all eight scoped stock groups, including the
  pickup at `mine-308`, the unchanged `mine-309` and the previous
  `mine-348` stop with its qualified 0.35-second input. The run then
  stops at `mine-349`: the original 0.20-second shovel click does
  not satisfy the original air predicate, before the stock check.
  The report stops at 357/846 authored groups and 716/1,692 wire
  requests, with no export and no r17. Four disposable same-aim
  comparisons then pass both 0.20 and 0.35 seconds on light and dark
  turf; they do not reproduce or explain the continuous failure.
  The natural target, original air/stock assertions and wait remain
  strict. The new full test, with only the five qualified longer
  inputs, stops sooner at `mine-309` (317/846 authored; 636/1,692
  verified wire): the air check passes but slot 15 remains at 16
  cobblestone instead of 17, with a cobblestone drop still present.
  That run does not reach the five changed inputs, exports nothing
  and does not start r17. The two separate native pickup trials pass:
  the matched drop stays uncollected at the original stance, and the
  three real movement inputs collect it; the natural-break arm independently
  satisfies the original 17-cobblestone check. The full q604 run starts
  from the original fixture with only the nine witnessed movement and
  readback operations inserted at `mine-309`, preserving the five
  previously bound pulses. The native replay passes the `mine-309`
  pickup, the unchanged `mine-310` and the previous `mine-349` stop.
  It stops at the original `mine-350` post-break air check. Its
  modeled aim is correct. The isolated C6 diagnostic then passes
  `mine-350` at the original 0.7-second hold, with the native START,
  STOP, BREAK and original stock receipt. The continuous stop's cause
  remains open; neither run produces a qualified export or r17. A
  fresh full replay verifies identical q604 inputs, with the original
  ore and stock assertions and no observer. The first waiter stops
  without launching C6 after the S46 pre-Java stop. The successful
  S46 retry releases time only. The fresh full C6 replay starts
  on the original K16/v2 world but times out before the player
  joins. The separate C6 entry-only check then passes the original
  identity ticket without running quarry actions. The unchanged
  q606 full replay joins and verifies 276 groups and 554 requests
  before `mine-268`: stone breaks and the post-break wait passes,
  but the expected stock is not confirmed. Its actual inventory and
  the cause remain open; it never reaches `mine-350` or supplies r17.
  The q607 retry passes that same `mine-268` inventory check without
  triggering the failure probe, passes `mine-309`, and then stops at
  the same `mine-350` air check as q604 (358 groups, 718 requests).
  It has no export and does not start r17. The separate passive
  diagnostic stops earlier at `mine-268` and observes one
  nearby cobblestone entity with slot 13 still at 43. It does
  not reach `mine-350`. The matched short controls preserve the original
  break and wait. `m268d` stops at the short control's 43-stock readiness
  check. `m268e` stops before join. In `m268f` the same readiness check
  stops the route, and read-only native observations see 44 in slot 13,
  all 15 original stock predicates matching, and no nearby item. This is
  not a detour result: no climb or authored final stock request runs.
  No short control exports, supplies r17 or changes the continuous input.
  The later short controls hold the original block face and checks but
  break from two blocks back. `m268g` witnesses an uncollected drop and
  the standing climb stop; `m268h` lands on y=14 with a crouched ascent
  but stops while descending. `m268i` witnesses an actual upper-pocket
  drop, all four waypoints and the exact final 44-stock guard with the
  item gone. `m268j` independently verifies the two-pulse approach from
  the original stance to the climb base, with the stone and all initial
  stock unchanged. The new continuous diagnostic `m350d` confirms
  natural pickup at `mine-268` without moving, then reproduces the
  `mine-350` air failure. It observes the correct START and a later
  ABORT on the same tin ore, not STOP or BREAK. The subsequent stock
  predicate does not run. Short `m350v` then passes the original air
  and stock with a 0.82-second hold and read-only checks of the stone
  exposed after the break. Continuous `m350w` passes all 724 requests
  on the same 0.82-second input, including the original stock and both
  stone reads. Only the intended tin is dug in the observed window.
  The input result is sealed. The clean `q608` complete quarry
  verifies 724 fixed requests through `mine-350` and its final stone
  read on the original K16/v2 source, without the diagnostic Forge
  observer. It then stops at the original post-air stock assertion
  on `mine-376` after 775 fixed requests. No world was exported and
  r17 did not start. Short `m376a` breaks the original stone and
  passes the 14-cobblestone stock naturally, without movement.
  Separate `m376b` measures one scoped walking input on the empty
  post-break corridor. It does not prove pickup after movement.
  Both are sealed without an export; the original full stop's
  actual shortfall is still unknown. `q609` starts on the same
  original fixture and passes the natural `mine-268` pickup,
  `mine-309` and the guarded tin window. It stops at the original
  post-air `mine-375` stock assertion after 773 fixed requests,
  without reaching the new lower `mine-376` guard. Neither full
  run exports or starts r17. Short `m375a` reproduces the upper
  failure and measures 12 in slot 16, with the other 16 predicates
  matching and one nearby dropped item. The lower stone stays
  intact. `m375b` passes natural upper stock without a pulse;
  `m375c` measures the empty-shelf stopping position with the
  lower stone and prior stock unchanged. Pickup after movement
  remains unobserved. `q610` passes both original shelf stock
  checks naturally, then stops at the original `mine-444` air
  assertion after 913 passing fixed requests. It does not export.
  Matched short `m444t` verifies the 0.82-second click on the
  single vertical tin target, the unchanged air and stock checks,
  and the intact stone below. Full `q611r2` verifies the same
  changed click and both stone guards, then stops at the original
  `mine-505` stock assertion after 1,037 passing fixed requests.
  The air check and wait pass; the full run's actual failed slot
  is unknown. The matched short original stance passes naturally.
  Separate setback and opposite-stance controls record reciprocal
  uncollected drops with the original stock failure. The paired
  model rules out either fixed stance as the repair. Short `m505e`
  and `m505f` verify one guarded move to the low and high sides,
  respectively, natural pickup of the observed stone, the original
  inventory assertion, and the unchanged next cut. Neither exports.
  Full `q612` verifies the guarded tin cuts and natural shelf
  pickups on the original K16 fixture, then stops after 995 passing
  fixed requests at the original `mine-484` inventory assertion.
  The target break and wait are confirmed; the failed predicate
  and item state are not observed. The matched `m484b` short
  verifies natural pickup with the lower stone intact. New
  setback controls measure two landing areas, but have not
  qualified the recovery movement. Full `q613` uses
  the same fixed input and a wider failure-only observation
  scope, with no `mine-484` movement. It passes the guarded
  `mine-350` tin cut and the natural `mine-375` pickup, then stops
  after 777 passing fixed requests at the original `mine-376`
  inventory assertion. The readback finds 13 rather than 14
  cobblestone in slot 16 and one drop west of the pickup guard;
  no movement is issued. A private controlled drop verifies one
  guarded approach and pickup in that western cell. The original-dig
  short `m376e` observes a second western drop outside the calibrated
  radius and retains the stock failure without moving. A second
  controlled run `m376f4` passes the north-edge pickup with the
  same movement and stock checks. The original-dig short `m376g`
  passes with the supported-cell branch and independently replays
  the actual western pickup. The fresh `q614r1` comparison uses
  that verified change without altering the fixed parent or r17
  requests. Both shelf pickups are natural. The original 484,
  505 and 506 stock checks pass without a recovery move.
  The parent stops at `mine-521` after 1,071 of 1,703 fixed
  requests. The target is air. Slot 18 has 23 rather than 24
  cobblestone, and no item appears within three blocks. The
  snapshot refusal and cleanup error are retained. A matched
  private cut passes with 24 cobblestone and intact lower tin.
  Neither nearby shaft is a confirmed landing. The
  [guarded controls](../work/v1.8.0-root-queue/records/W601.md#r1365-verify-the-guarded-natural-mine-521-cut-without-movement)
  verify one movement per supported shaft and a separate
  natural pickup without movement. There is no export or r17 queue.
  The [q615 comparison](../work/v1.8.0-root-queue/records/W601.md#r1370-trace-the-q615-stop-at-mine-222-to-an-occupied-stock-slot)
  stopped at mine-222 after 462 fixed requests. Slot 13 held a
  helmet instead of one cobblestone. The charged suit already
  showed 3/4 before mining. The failed snapshot was refused;
  the cleanup exception remains recorded. No export exists.
  The [private suit check](../work/v1.8.0-root-queue/records/W601.md#r1371-verify-helmet-restoration-before-mining)
  verifies 13 requests and all five new readbacks. It does not
  attempt the dig.
  The [q616 parent](../work/v1.8.0-root-queue/records/W601.md#r1375-stop-q616-at-mine-427-without-a-restart)
  confirmed the original mine-222 stock, then stopped at
  mine-427 after 879 fixed requests. Slot 16 lacked one
  cobblestone. One nearby entity matched; its origin is
  unknown. The cleanup error remains recorded. There is no
  restart snapshot.
  [The two private controls](../work/v1.8.0-root-queue/records/W601.md#r1377-verify-one-west-pickup-and-prepare-the-original-dig)
  each verified 63 cobblestone. Only the controlled west
  drop required a move. The natural cut did not.
  [The q617 parent](../work/v1.8.0-root-queue/records/W601.md#r1384-trace-q617-to-the-mine-484-stock-failure)
  verified the suit and mine-427, then stopped at mine-484
  after 999 passing fixed requests. Slot 17 lacked one
  cobblestone. A single nearby item was seen west of the
  target. The cleanup error remains recorded. No snapshot
  or r17 exists.
  The [mine-484 controls](../work/v1.8.0-root-queue/records/W601.md#r1385-verify-the-west-pickup-beside-the-mine-484-lower-stone)
  verify the west pickup and the unassisted original cut on
  separate copies. The [q618 parent](../work/v1.8.0-root-queue/records/W601.md#r1391-stop-q618-at-the-northern-edge-of-the-mine-376-floor)
  passed 777 fixed requests and stopped at mine-376. Slot 16
  lacked one cobblestone. The observed item straddled two
  columns outside the previously verified landing band.
  There is no export. [Separate controls](../work/v1.8.0-root-queue/records/W601.md#r1393-verify-a-drop-across-two-columns-and-the-original-mine-376-cut)
  verified 14 in slot 16 both after a single step for a
  grounded seam drop and after an unassisted original cut.
  [The new q619 comparison](../work/v1.8.0-root-queue/records/W601.md#r1394-bind-the-two-column-option-to-a-fresh-quarry-input)
  verified the join and all five suit markers. [The prefix
  through mine-521](../work/v1.8.0-root-queue/records/W601.md#r1398-verify-the-original-stock-and-empty-ground-through-mine-521)
  and the mine-505 replay were verified. [The terminal](../work/v1.8.0-root-queue/records/W601.md#r1399-stop-q619-at-the-air-check-for-the-vertical-aluminum-ore)
  records 1,111 passing requests. The vertical aluminum
  click at mine-535 missed the air predicate before the
  stock check. The cleanup error remains recorded. No
  restart or successor is admitted. A [private aluminum
  control](../work/v1.8.0-root-queue/records/W601.md#r1401-verify-the-vertical-aluminum-click-and-preserve-the-ore-below)
  verified the new hold, four raw aluminum and an intact
  lower ore. The [fresh input](../work/v1.8.0-root-queue/records/W601.md#r1402-bind-one-vertical-aluminum-change-to-the-continuous-quarry)
  has 16 offline checks and a dispatch qualification.
  [The first controller](../work/v1.8.0-root-queue/records/W601.md#r1403-preserve-the-desktop-refusal-before-the-first-quarry-request)
  stopped at the desktop check. No Java process, game
  queue or input resulted. Its interval has expired.
  [The q621 comparison](../work/v1.8.0-root-queue/records/W601.md#r1409-stop-q621-at-the-upper-stone-inventory-check)
  stopped at mine 375 after 774 passing requests.
  Slot 16 held 12 of 13 cobblestone. The observed item
  was beyond the east pickup face. No movement or export
  occurred. Cleanup reported an error before the input copy
  was removed. The [private west control](../work/v1.8.0-root-queue/records/W601.md#r1416-collect-one-controlled-item-west-of-the-retained-lower-stone)
  passed for a player drop. The [fresh natural cut](../work/v1.8.0-root-queue/records/W601.md#r1419-verify-the-original-cut-without-a-stance-change)
  passed without movement in that copy. The
  [q633 floor response](../work/v1.8.0-root-queue/records/W601.md#r1502-verify-the-floor-response-and-isolate-the-mine-454-stock-stop)
  later verified a west pickup at 375. The separate
  [narrow rim selection](../work/v1.8.0-root-queue/records/W601.md#r1493-measure-west-collection-of-a-grounded-item-on-the-upper-rim)
  still has offline coverage only. The
  [q634 west-cell approach](../work/v1.8.0-root-queue/records/W601.md#r1508-close-q634-at-mine-411-and-locate-the-upper-west-ledge)
  at 376 does not establish live recovery at the
  [X boundary](../work/v1.8.0-root-queue/records/W601.md#r1446-collect-a-player-drop-across-the-x-boundary) or the
  [southern control](../work/v1.8.0-root-queue/records/W601.md#r1488-verify-the-separate-southern-x-pickup-with-a-controlled-player-drop).
  The [q628 terminal](../work/v1.8.0-root-queue/records/W601.md#r1473-verify-the-continuous-lower-aluminum-cut-and-close-q628-at-mine-538)
  verified both vertical aluminum cuts, superseding
  the open continuous mine-536 check. It failed the
  air check at mine-538. The cause of the
  [q625 lower air failure](../work/v1.8.0-root-queue/records/W601.md#r1454-close-q625-at-the-second-aluminum-cut)
  remains unknown. The [private feedback test](../work/v1.8.0-root-queue/records/W601.md#r1476-verify-the-bounded-release-on-fifteen-cuts-and-isolate-the-mine-551-stock-failure)
  verified 15 breaks but failed stock at 551.
  [The controlled pickups](../work/v1.8.0-root-queue/records/W601.md#r1478-verify-both-pickup-policies-and-correct-the-half-block-offset-at-mine-551)
  do not identify either that item or the missing
  [earlier mine-548 stock](../work/v1.8.0-root-queue/records/W601.md#r1474-distinguish-aluminum-breaks-from-stone-follow-through-and-the-mine-548-stock-miss).
  Earlier [ledge setup observations](../work/v1.8.0-root-queue/records/W601.md#r1462-verify-the-decimal-placement-before-checking-old-stock)
  and the independent elapsed time across the
  [mine-438 clock adjustment](../work/v1.8.0-root-queue/records/W601.md#r1467-reconcile-the-q626-wall-clock-gap-with-windows-time-steps)
  remain unverified. The entry failures in
  [q622](../work/v1.8.0-root-queue/records/W601.md#r1428-separate-the-q622-login-timeout-from-the-upper-cut),
  [m399b](../work/v1.8.0-root-queue/records/W601.md#r1438-separate-the-prejoin-timeout-from-the-original-dig) and
  [m454a](../work/v1.8.0-root-queue/records/W601.md#r1503-separate-the-m454a-entry-timeout-from-the-unplayed-south-pickup)
  remain unexplained. The m454a server recorded
  a disconnect. The [W601 record](../work/v1.8.0-root-queue/records/W601.md)
  retains the original stops and separate private
  controls. None of those stops supplies a world.
  [The pocket comparison](../work/v1.8.0-root-queue/records/W601.md#r1513-compare-all-upper-stone-cuts-against-three-measured-neighborhoods)
  found no duplicate of any of the three measured
  neighborhoods among the upper stone cuts.
  [The continuous q635 prefix](../work/v1.8.0-root-queue/records/W601.md#r1514-verify-the-three-stock-splits-and-fifteen-guarded-breaks-in-one-continuous-quarry)
  verified the three stock checks at 411, 454 and
  470 in place, both vertical aluminum cuts and
  all 15 bounded breaks through 551. Conditional
  pickup at 411, 454 and 470 retains separate
  control coverage only.
  [The q635 stop](../work/v1.8.0-root-queue/records/W601.md#r1515-close-q635-at-the-first-unverified-vertical-rutile-break)
  verified 1,229 fixed requests. The oblique
  mine-562 cut passed. The mine-563 vertical
  air predicate failed before inventory. The
  cause is open. No export or r17 exists.
  [The private mine-563 control](../work/v1.8.0-root-queue/records/W601.md#r1516-verify-one-vertical-rutile-break-and-the-intact-stone-floor)
  verified both rutile breaks and the intact stone
  floor with a 0.82 s vertical hold. A complete
  quarry result is still required.
  [The q636 login timeout](../work/v1.8.0-root-queue/records/W601.md#r1519-separate-the-q636-login-timeout-from-an-independent-successful-entry)
  remains unexplained. The separate login control
  and q637 joined with the original timing.
  [The q637 terminal](../work/v1.8.0-root-queue/records/W601.md#r1522-close-q637-at-the-mine-462-stock-check-and-locate-the-west-passage)
  verified 975 fixed requests. At mine-462 one
  cobblestone was beyond pickup range and slot 17
  held 29/30. Its origin and readiness are unknown.
  No restart was exported.
  The unchanged 16-session successor schedule is
  unbound. A live prefix cannot authorize r17.
  [The private mine-462 checks](../work/v1.8.0-root-queue/records/W601.md#r1523-verify-west-collection-and-the-original-mine-462-dig-in-separate-worlds)
  separately verified the west pickup and the
  original cut. These results do not establish a
  continuous inventory or identify the original
  dropped item.
  [The mine-462 projection](../work/v1.8.0-root-queue/records/W601.md#r1524-project-the-mine-462-stock-split-without-transferring-the-mine-470-guard)
  preserved the original stock requirement and
  confirmed that neither west guard can substitute
  for the other. [The q638 deployment](../work/v1.8.0-root-queue/records/W601.md#r1525-verify-the-deployed-q638-passage-and-independent-stock-credits)
  verified the actual transport and independent
  reader offline. [The q638 entry](../work/v1.8.0-root-queue/records/W601.md#r1526-check-the-q638-live-entry-and-reject-unbound-restart-operations)
  verified the original source and suit readbacks.
  [The q638 terminal](../work/v1.8.0-root-queue/records/W601.md#r1527-close-q638-after-the-mine-485-stock-failure-and-locate-the-southern-floor)
  verified separate natural pickups at 462 and
  470, then stopped at mine-485 with 52 of 53
  cobblestone in slot 17. The observed item lay
  south of the pickup box. Its provenance and
  readiness are unknown. The 272 later inventory
  projections are offline only. No export or
  restart is available.
  [Two mine-485 controls](../work/v1.8.0-root-queue/records/W601.md#r1528-confirm-the-southern-mine-485-pickup-separately-from-the-original-dig)
  verified the original stock requirement
  separately with and without a move. Neither
  control supplies a restart.
  [The q639 deployment](../work/v1.8.0-root-queue/records/W601.md#r1529-deploy-the-mine-485-floor-check-and-verify-independent-stock-receipts)
  preserves six distinct stock checks and the
  original r17. [The q639 entry](../work/v1.8.0-root-queue/records/W601.md#r1530-verify-the-q639-entry-and-refuse-incomplete-restart-bindings)
  verified the source, suit and first 86 fixed
  requests. [The q639 terminal](../work/v1.8.0-root-queue/records/W601.md#r1531-close-q639-at-the-mine-484-stock-check-with-the-lower-stone-intact)
  stopped at mine-484 with 51 of 52 in slot 17.
  A grounded item was south of the retained
  lower stone. The west rule did not move the
  actor. Mine-485 was not reached. No export
  or restart is available.
  [The separate south control](../work/v1.8.0-root-queue/records/W601.md#r1532-verify-the-supported-south-pickup-around-the-intact-mine-484-lower-stone)
  reached 52 with one guarded stance change.
  It verifies a player drop, not a continuous
  dig or restart.
  [The q640 deployment](../work/v1.8.0-root-queue/records/W601.md#r1533-deploy-the-optional-mine-484-south-stance-without-changing-either-fixed-wire)
  retains the west option and checks a separate
  south stance. Both fixed wires are unchanged.
  [The q640 entry](../work/v1.8.0-root-queue/records/W601.md#r1534-verify-the-q640-entry-and-keep-the-two-southern-stock-receipts-separate)
  verified 86 fixed requests. The binding tests
  reject repeated drop identities at the two
  stones. No successor was mounted.
  [The q640 terminal](../work/v1.8.0-root-queue/records/W601.md#r1535-verify-both-guarded-stones-and-close-q640-at-the-mine-522-tin-inventory)
  verified both natural stone pickups and
  mine-521. Mine-522 stopped with 18 of 19 raw
  tin. Neither shaft bottom was within the
  three-block observation. There is no export.
  [The private west stop](../work/v1.8.0-root-queue/records/W601.md#r1536-separate-the-mine-522-server-item-key-refusal-from-the-tin-inventory-stop)
  preceded any movement. Two corrected controls
  recognize the actual server item key offline.
  [Both controlled drops](../work/v1.8.0-root-queue/records/W601.md#r1537-verify-both-mine-522-shaft-controls-and-the-pinned-west-admission)
  reached 19 raw tin. The first corrected north
  input failed preflight and was retired without
  dispatch. Neither fixture was a natural dig.
  [The isolated original dig](../work/v1.8.0-root-queue/records/W601.md#r1538-verify-the-natural-tin-pickup-and-qualify-the-mine-522-split-for-q641)
  reached 19 tin without movement. The q641
  input keeps 848 groups and 1,791 fixed
  requests. Its restart wire is unchanged.
  [The q641 entry](../work/v1.8.0-root-queue/records/W601.md#r1539-verify-the-q641-entry-and-distinguish-tin-from-its-support-at-restart)
  verified 86 fixed requests. A single UUID
  cannot credit both mine-521 and mine-522.
  [The continuous q641 prefix](../work/v1.8.0-root-queue/records/W601.md#r1540-verify-the-continuous-q641-tin-and-rutile-stocks-through-mine-563)
  verified 1,244 fixed requests through the
  lower stone at mine-563. All three earlier
  inventory stops passed in this parent.
  [The q641 stop](../work/v1.8.0-root-queue/records/W601.md#r1541-close-q641-at-the-new-mine-588-stack-and-locate-the-west-floor)
  followed 1,293 passing fixed requests. At
  mine-588 the required new stack in slot 21
  was absent. A cobblestone was observed west
  of the target. No world was exported.
  [The private west pickup](../work/v1.8.0-root-queue/records/W601.md#r1542-verify-the-west-pickup-and-separate-the-mine-588-login-refusal-from-the-dig)
  succeeded. The first natural attempt stopped
  before login. The disconnect cause remains open.
  [A new private entry](../work/v1.8.0-root-queue/records/W601.md#r1543-verify-the-mine-588-original-click-and-qualify-the-new-stack-guard-for-q642) passed the original
  dig without a move. The q642 full input is
  qualified offline. [The live entry](../work/v1.8.0-root-queue/records/W601.md#r1544-verify-q642-entry-and-enforce-the-new-stack-evidence-before-restart)
  passed through mine-35. The restart still
  requires a complete parent. [The r17 furnace inputs](../work/v1.8.0-root-queue/records/W601.md#r1545-balance-the-r17-furnace-clicks-from-the-aluminum-stock-to-the-wafer-inventory)
  balance offline. Native processing
  and the actual observation budget remain open.
  [The q642 terminal](../work/v1.8.0-root-queue/records/W601.md#r1546-close-q642-at-mine-481-and-check-the-next-authored-stance-against-the-west-landing) stopped at mine-481
  with 48 of 49 cobblestones. The new mine-588
  rule was not reached. No restart is authorized.
  [The mine-481 controlled pickup](../work/v1.8.0-root-queue/records/W601.md#r1547-verify-the-mine-481-next-stance-and-identify-a-second-prelogin-refusal) passed.
  A second login refusal in m481c remains
  unexplained. [The private dig](../work/v1.8.0-root-queue/records/W601.md#r1548-verify-the-mine-481-natural-dig-and-qualify-the-next-stance-for-q643) passed on
  fresh entry. [The q643 entry](../work/v1.8.0-root-queue/records/W601.md#r1549-check-the-q643-native-entry-and-the-binding-of-adjacent-guarded-stances) passed
  through mine-35. [The q643 prefix](../work/v1.8.0-root-queue/records/W601.md#r1551-verify-the-five-original-stock-stops-together-through-the-first-mine-588-stack) now
  verifies all five stock stops from q638–q642
  through mine-588. [Both late ore pairs](../work/v1.8.0-root-queue/records/W601.md#r1550-distinguish-the-two-late-dilithium-columns-and-the-floors-under-each-pair)
  are modeled only. [The q643 terminal](../work/v1.8.0-root-queue/records/W601.md#r1552-close-q643-at-mine-614-and-check-both-cells-under-the-southern-cobblestone)
  stopped at mine-614 after 1,353 passing fixed
  requests. Slot 21 held 23 of 24 cobblestones.
  The southern drop spans two cells. No export
  or r17 exists. [The private controls](../work/v1.8.0-root-queue/records/W601.md#r1553-verify-the-southern-mine-614-control-and-the-separate-original-click)
  reached 24 separately. [The q644 input](../work/v1.8.0-root-queue/records/W601.md#r1554-deploy-the-two-cell-south-guard-for-q644-and-qualify-the-exact-dispatch)
  is qualified offline. [Entry](../work/v1.8.0-root-queue/records/W601.md#r1555-verify-q644-entry-and-require-the-southern-pickup-evidence-before-binding) passed
  through mine-35. [The q644 terminal](../work/v1.8.0-root-queue/records/W601.md#r1556-close-q644-at-the-supported-upper-rim-of-mine-588)
  stopped at mine-588 after 1,300 passing fixed
  requests. A ready item remained on the upper
  rim, not on the earlier west floor. [A private
  control](../work/v1.8.0-root-queue/records/W601.md#r1557-recover-the-supported-rim-drop-privately-and-retire-the-contradictory-q645-check) recovered the upper drop.
  The q645 comparison refused before dispatch.
  [The q646 input](../work/v1.8.0-root-queue/records/W601.md#r1558-require-separate-mine-588-rim-and-floor-receipts-on-the-unchanged-q646-wires) distinguishes the
  two support heights. [The q646 entry](../work/v1.8.0-root-queue/records/W601.md#r1559-bind-q646-entry-to-its-admission-and-launch-instead-of-the-inherited-reader-caption)
  passed through mine-35. Identify the run by
  admission and launch, not the inherited q644
  caption. [The q646 stop](../work/v1.8.0-root-queue/records/W601.md#r1560-close-q646-at-the-mine-411-seam-between-two-supported-stones) at mine-411
  held 46 of 47 cobblestones. [The controlled
  seam pickup](../work/v1.8.0-root-queue/records/W601.md#r1561-recover-the-controlled-mine-411-seam-and-retire-the-unlaunched-q647-calendar) reached 47. The q647
  interval expired without launch. [The q648
  deployment](../work/v1.8.0-root-queue/records/W601.md#r1562-carry-the-q647-checks-into-the-noon-q648-calendar-without-rerunning-them) retains both fixed wires.
  [The entry](../work/v1.8.0-root-queue/records/W601.md#r1563-check-q648-entry-and-require-distinct-ledge-and-seam-evidence-before-restart) passed through mine-35.
  [The terminal](../work/v1.8.0-root-queue/records/W601.md#r1564-close-q648-at-the-first-missing-stock-after-the-mine-381-support-placement) stopped at mine-381 with
  17 of 18 cobblestones. The [support observer](../work/v1.8.0-root-queue/records/W601.md#r1389-qualify-an-offline-stock-observer-for-support-placements)
  saw one item after failure but did not prove
  its origin or grounding. [Both private controls](../work/v1.8.0-root-queue/records/W601.md#r1565-verify-the-mine-381-support-and-stock-with-and-without-a-northwest-move)
  reached 18. Only the Q drop needed a move.
  [Two offline attempts](../work/v1.8.0-root-queue/records/W601.md#r1566-retire-the-two-offline-comparisons-at-the-support-split-and-the-shifted-rutile-guard) refused before
  launch. [The q651 dispatch](../work/v1.8.0-root-queue/records/W601.md#r1567-qualify-q651-at-the-unique-rutile-cut-after-the-mine-381-support-split) verifies the
  shifted mine-563 triplet. [The q651 entry](../work/v1.8.0-root-queue/records/W601.md#r1568-verify-the-q651-entry-and-bind-the-supported-pickup-separately-at-restart)
  passed through mine-35. [The q651 parent](../work/v1.8.0-root-queue/records/W601.md#r1569-pass-both-mine-381-and-mine-411-stocks-in-the-continuous-q651-parent)
  then passed the mine-381 and mine-411 stock
  checks without moving. [It stopped at mine-452](../work/v1.8.0-root-queue/records/W601.md#r1570-close-q651-at-mine-452-and-separate-hud-testing-from-the-quarry)
  with 20/21 in slot 17. No export. Further quarry
  dispatch is paused; isolated HUD observations
  cannot replace a continuous parent.
  The [16 later J14 sessions](../work/v1.8.0-root-queue/records/W601.md#r1406-prepare-the-evening-continuation-without-mounting-a-world)
  remain unbound. The q621 binder is ineligible.
  See
  [R1245–R1246](../work/v1.8.0-root-queue/records/W601.md#r1245-pass-mine-348-in-the-clean-continuous-c6-replay),
  [R1280–R1283](../work/v1.8.0-root-queue/records/W601.md#r1280-separate-q606s-mine-268-inventory-stop-from-its-successful-entry),
  [R1286–R1288](../work/v1.8.0-root-queue/records/W601.md#r1286-run-the-matched-mine-268-control-without-changing-c6),
  [R1289–R1292](../work/v1.8.0-root-queue/records/W601.md#r1289-leave-a-natural-mine-268-drop-and-locate-the-climb-collision),
  [R1294–R1302](../work/v1.8.0-root-queue/records/W601.md#r1294-trace-the-continuous-mine-350-abort),
  [R1303–R1310](../work/v1.8.0-root-queue/records/W601.md#r1303-verify-the-original-mine-376-pickup-on-a-disposable-matched-world),
  [R1311–R1312](../work/v1.8.0-root-queue/records/W601.md#r1311-verify-the-live-tin-checkpoint-and-stage-the-exact-r17-successors),
  [R1313–R1319](../work/v1.8.0-root-queue/records/W601.md#r1313-retain-the-new-original-air-stop-at-mine-444)
  [R1320–R1323](../work/v1.8.0-root-queue/records/W601.md#r1320-retain-an-unrecognized-center-landing-without-moving-the-actor),
  [R1325–R1326](../work/v1.8.0-root-queue/records/W601.md#r1325-verify-natural-pickup-and-the-guarded-tin-cut-in-the-live-q612-quarry),
  [R1327–R1328](../work/v1.8.0-root-queue/records/W601.md#r1327-verify-the-unchanged-mine-484-input-on-a-matched-private-copy)
  [R1329–R1333](../work/v1.8.0-root-queue/records/W601.md#r1329-observe-an-uncollected-mine-484-drop-from-the-setback)
  [R1334–R1336](../work/v1.8.0-root-queue/records/W601.md#r1334-bind-the-original-restart-follow-ups-to-q613-without-launching-them)
  [R1337](../work/v1.8.0-root-queue/records/W601.md#r1337-close-q613-at-the-unchanged-mine-376-stock-assertion)
  [R1338](../work/v1.8.0-root-queue/records/W601.md#r1338-verify-a-controlled-player-drop-in-the-measured-western-shelf)
  [R1339](../work/v1.8.0-root-queue/records/W601.md#r1339-retain-a-second-western-landing-outside-the-calibrated-radius)
  [R1340](../work/v1.8.0-root-queue/records/W601.md#r1340-preserve-the-pre-input-windows-refusal-and-stage-a-focus-checked-retry)
  [R1341](../work/v1.8.0-root-queue/records/W601.md#r1341-renew-the-expired-slot-and-verify-the-north-edge-pickup)
  [R1342](../work/v1.8.0-root-queue/records/W601.md#r1342-verify-the-supported-western-cell-on-the-original-dig)
  [R1343](../work/v1.8.0-root-queue/records/W601.md#r1343-bind-the-verified-western-pickup-into-the-original-full-comparison)
  [R1344](../work/v1.8.0-root-queue/records/W601.md#r1344-renew-the-successor-calendar-without-binding-a-world),
  [R1347](../work/v1.8.0-root-queue/records/W601.md#r1347-verify-the-original-shelf-and-vertical-tin-in-q614r1)
  [R1348](../work/v1.8.0-root-queue/records/W601.md#r1348-pass-the-original-484-and-505-stock-checks-in-the-same-quarry)
  [R1349](../work/v1.8.0-root-queue/records/W601.md#r1349-preserve-the-original-mine-521-stock-stop)
  [R1350](../work/v1.8.0-root-queue/records/W601.md#r1350-model-the-mine-521-support-and-two-open-shafts)
  and [R1351](../work/v1.8.0-root-queue/records/W601.md#r1351-verify-the-original-mine-521-cut-in-a-private-copy).

  Earlier intermittent [menu](../work/v1.8.0-root-queue/records/W601.md#r1141-compare-the-two-native-mine-54-outcomes-and-qualify-observation),
  [foreground](../work/v1.8.0-root-queue/records/W601.md#r1152-seal-the-new-c6-stop-at-the-mine-149-input-guard)
  and [stock](../work/v1.8.0-root-queue/records/W601.md#r1189-record-the-full-c6-mine-302-stock-stop)
  stops remain in the evidence, with no asserted cause. The earlier
  observed `mine-348` short-click abort is recorded separately in
  [R1239](../work/v1.8.0-root-queue/records/W601.md#r1239-observe-the-mine-348-abort-on-the-continuous-route).
  No whole row, score, or Required Gate changed.

The hosted regression checks the exact pushed commit with a clean build and unit tests,
the artifact audit, two clean-tree `runData` runs, every GameTest and the GameTest log checker.
It does not run the full Python suite, strict repository validator, dedicated server,
restart or real client; those need their own evidence.

## Open items

### Release, content and owner decisions

- **Acceptance and release.** The inherited v1.0 cursor and v1.8's G0-G9 remain open under
  [ADR-060](../decisions/ADR-060-V180-DEVELOPMENT-BASELINE-EXCEPTION.md) and the
  [v1.8 version requirements](../versions/V1.8.0-CLASSIC-CONTENT-COMPLETION.md);
  development implementation and CI do not settle inherited adjacent-chunk, expiry, storage-ordering
  or candidate-acceptance gaps. Close only with the required evidence and owner approval,
  including the [release evidence](../releases/v1.8.0/RELEASE-EVIDENCE.md), final
  [PORTING_MATRIX](../PORTING_MATRIX.md) and content-ledger closure.
- **Ledger and switch dispositions.** Under R682 all six production admission switches stay off in
  v1.8 (the bay, the four cargo kinds and the fuel loader). [ADR-062 revision 8](../decisions/ADR-062-CLASSIC-CONTENT-DISPOSITIONS-AND-BATCHES.md),
  drafted by W457, moves the propulsion batch C17a's item/fluid cargo loaders and unloaders and the
  orbital-equipment batch C17c's satellite bay to `DEFERRED` with plan v1.9.0; the ledger closure check
  passes with no PLANNED unit, and KNOWN-ISSUES carries KI-V180-ADMISSION-01.
- **Residual-risk signatures.** W473 drafted a signing text for each remaining scope
  ([RESIDUAL-RISK-SIGNOFF-DRAFTS](../work/v1.8.0-root-queue/records/RESIDUAL-RISK-SIGNOFF-DRAFTS.md)). Under the
  [owner's 2026-11-24 delegation](../work/v1.8.0-root-queue/records/OWNER-DECISIONS-20261124.md) Root signed four
  on 2026-11-25 (R691), after publishing KI-V180-GUARD-01 and KI-V180-HOLD-01: R-039, R-042, and R-044's
  unsupported fuel-loader root and shared 256-coordinate denial pool. R-021, R-030, R-035, R-040, R-041 and
  R-043 wait for named campaign rows and reference-node results; W203's question 4 (W203-Q4) and D14 stay
  open for them. The owner's 2026-10-26 R-035 acceptance covers only its named UNKNOWN settlement-loss
  accounting, capacities and P1-F8 crash windows with W83/W90 prerequisites. With every switch off in v1.8
  (R682), no switch scope needs acceptance.
- **Downgrade limit.** R-044's downgrade residual is accepted with
  [R044-SIGNOFF-DRAFT section 5](../work/v1.8.0-root-queue/records/R044-SIGNOFF-DRAFT.md) unchanged (R679, signed by Root on the
  owner's behalf): transfer-journal schema 3 and ledger root 3, complete-world-backup recovery and
  `ARCE-BETA-2001` refusal despite exit code 0. The backup and downgrade instruction is in
  [KNOWN-ISSUES](../releases/v1.8.0/KNOWN-ISSUES.md) (KI-V180-DOWNGRADE-01), the CHANGELOG and the
  [endgame operator guide](../ENDGAME-OPERATOR-GUIDE.md). C6's three downgrade families stay FAILED;
  the acceptance converts no failed row into a pass.
- **Operator guidance and upgrade limits.** KI-V180-UPGRADE-01, the interrupted upgrade's staging
  files and backup folder, is accepted without a migration change (R680) and published in
  KNOWN-ISSUES and the operator guide. The [X03-D whole-world repair](../work/v1.8.0-root-queue/records/X03-D-OPERATOR-GUIDANCE.md)
  is approved for C6's build and published in the operator guide (R681), after C6's rerun passed
  both world origins. Neither is a general refund, reconstruction or fuel-repair permission.
- **Provenance and excluded authorship.** P12 is closed (R683, R685): all 62 records carry `APPROVED`
  review blocks naming Root as the reviewer under the owner's delegation, after Root's by-eye review of W414's 26
  comparison sheets and [W470](../work/v1.8.0-root-queue/records/W470.md)'s checks on C6 (hashes, license fields, and section 4.8's pixel measures
  with all 154 NEW textures `CLEAR`); the four c17a records' shared language entries were judged by their new keys.
  The review is an AI agent's, not a human's. [W279](../work/v1.8.0-root-queue/records/W279.md)'s AR 16x authorship question separately remains
  unsettled until a sourced attribution is obtained, since exclusion does not establish authorship.
- **Campaign resources and reserved steps.** Under the
  [owner's 2026-11-24 delegation](../work/v1.8.0-root-queue/records/OWNER-DECISIONS-20261124.md), Root decides the packet and the
  owner supplies external resources. R684 takes O4, O7 and O8; O5 and O9 to O12 wait for the owner's
  resources: the two accounts' UUIDs, a reference-node login, the second machine with the other GPU
  class, a second person for one phase-4 session, and time slots. The tag, the `main` merge, a
  published release and marking the Gates and version as passed get the owner's one confirmation
  at P11.
- **Final campaign phase 2.** Rounds 1 and 2 ([W471](../work/v1.8.0-root-queue/records/W471.md), W472;
  R686 to R688) ran 43 real-GPU sessions on C6 in launch mode with an isolated offline client, and R690 moved
  scoring to each step's own oracle. After W474 and W476 authored full-row scenarios by day, the round-04 and
  round-05 nights ([W479](../work/v1.8.0-root-queue/records/W479.md), [W480](../work/v1.8.0-root-queue/records/W480.md);
  R699 to R701) completed 23 row queues in 119 live sessions. Every failed first attempt was an operator or
  staging fault rerun on a fresh copy. Round 06's first night
  ([W488](../work/v1.8.0-root-queue/records/W488.md), R713) reached 23 of its 34 rows in 107 native sessions, and round 07
  ([W492](../work/v1.8.0-root-queue/records/W492.md), R731) reached all 17 of its rows in 106 native attempts. After the independent visual
  judgments of the frames ([W482](../work/v1.8.0-root-queue/records/W482.md), [W485](../work/v1.8.0-root-queue/records/W485.md), [W490](../work/v1.8.0-root-queue/records/W490.md),
  [W505](../work/v1.8.0-root-queue/records/W505.md), [W514](../work/v1.8.0-root-queue/records/W514.md), [W526](../work/v1.8.0-root-queue/records/W526.md), [W528](../work/v1.8.0-root-queue/records/W528.md), W564, [W576](../work/v1.8.0-root-queue/records/W576.md), W592, [W599](../work/v1.8.0-root-queue/records/W599.md); R703 to R765, R773, R830, R832, R838, R849, R892, R909), the 394 steps score 111 PASS, 10 FAIL,
  27 STILL_PENDING (a frame, readback or record to recapture, or a required display cell not yet captured), 167 NOT_RUN
  and 79 NOT_COVERED (41 need
  the owner's account in attach mode, 15 a human listener, 12 two signed-in clients, 4 the
  second GPU, 2 the reference node and 1 the owner's own play, and 4 cannot be reached on C6: D03's
  rejected-provider steps and J18's callback controls). W599 converted A13 step 5 from STILL_PENDING to
  FAIL after confirming W487 P07 at windowed scale 3 in both languages on C6. Its existing unmerged fix
  still needs native recaptures. D04 is the first row whose every step passes: W564's independent judgment passed its restart frames and Root's run of W534's comparator found both restart pairs within their bounds (R830, R832). W573 traced round 13's two readback failures, A02 step 9 and E01 step 3, to round 13's own inputs, so they stay NOT_RUN. It also found that C6's fuel loader is not tagged as pickaxe-mineable, finding candidate F-W573-01 (R838). W576's judgment of round 13 passed nine more A02 steps and failed C04 step 7, whose hull is drawn beside the formed structure like step 1's (R849). Four failures are product findings F-W482-01 to F-W482-04, among them
  the precision assembler's hull drawn beside its structure and a data-pack test body shown as a raw
  identifier; round 06 shows F-W482-02 again. Round 08 adds two visual failures, long strings drawn over the labels beside them (C06 step 6) and the Station Orientation Controller's clipped button signs (I08 step 5), and C07 steps 4 and 5, where the precision assembler's second input did not arrive and no operator cause is proved, though [W518](../work/v1.8.0-root-queue/records/W518.md) found a likely race between the operator's posted clicks and the real pointer (R747, R748, R751). [W487](../work/v1.8.0-root-queue/records/W487.md) (R709) traced them and nine more product defects to
  C6's code with fix sketches, and found that all six formed hulls mismatch their redesigned patterns
  (finding F-W487-01). `src/` stays frozen at C6 (R600), so the fixes wait on unmerged branches for one candidate
  decision after phase 2's first full pass (R716): W493 fixed P01 to P11 (P12 and P13 need no change, as W487
  advises), [W497](../work/v1.8.0-root-queue/records/W497.md) reviewed them and W493 applied its five corrections (R719, R721); W504 stops the
  oxygen panel calling Venus's atmosphere a vacuum (R729, R730); and W507 fixes round 07's four new defects, JEI's
  Centrifuge layout, fluid slots and Precision Assembler title and the unformed Observatory's survey buttons,
  reviewed by [W511](../work/v1.8.0-root-queue/records/W511.md) (R732, R736 to R738); and W517 fixes round 08's two text defects, the orientation buttons' signs and one rule for labels wider than their space, which W519 corrected after W518's review found that it also cut text that fitted (R749 to R751, R754); [W522](../work/v1.8.0-root-queue/records/W522.md)'s review found that the corrected rule still shrinks lines it could shorten, so W523 settled it and replaced the button wrapper's reflection; [W524](../work/v1.8.0-root-queue/records/W524.md) found that Chinese values after '：' and punctuated first words still need a fix, which W525 fixed on the same branch (R756, R757, R759, R761, R767), and W521 removed the escrow fixtures' re-entrant write request on the same branch (R754, R755). Full local builds and all 1,886 GameTests passed on each
  branch's fixes. Twenty-three first-connection timeouts, seven in rounds 01 to 05, six each in rounds 06 and 07 and two in each of round 09's nights, match KI-V180-CONNECT-01 and
  stay pending findings; round 10's preparation investigates the client's join readiness (R761). W484's harness fix (R707) stops a rejected command from satisfying a check. W489 and
  [W506](../work/v1.8.0-root-queue/records/W506.md) found that the other failures of rounds 06 and 07 were the test scenes' own faults (R715,
  R733). Round 08 ran from 17:30 on 2026-11-28, when the owner freed the desktop early ([W508](../work/v1.8.0-root-queue/records/W508.md), R741, R744), and reached all 13 of its segments in 60 native sessions: [W500](../work/v1.8.0-root-queue/records/W500.md) and W506 had prepared a smoke launch of
  the empty baseline clients, D03's unsupported-container fixture, the six fullscreen cells with
  [W494](../work/v1.8.0-root-queue/records/W494.md)'s pointer gate and the five hull scenes, followed by round 07's carry-over with W506's
  corrections (R723, R724, R733). Its baseline smoke failed a scene check, so no frame-time capture is qualified yet. [W513](../work/v1.8.0-root-queue/records/W513.md) used the rest of that night for round 09's recaptures (R742, R743): J18 and I04's two cells completed, and A14 and J19 met connection timeouts. [W515](../work/v1.8.0-root-queue/records/W515.md) prepared round 09's second night (R746, R748): the smoke's grass check moves to the flat world's real height and the smoke becomes round 09's first segment, so captures wait for Root's qualification of it; I07's held item and I06's ray to the altitude controller are fixed; and A14 and J19 get fresh labels. [W516](../work/v1.8.0-root-queue/records/W516.md) ran it from 12:00 on 2026-11-29 to 03:32 the next morning, after the owner said tests need not wait for the night (R758, R761). Root qualified the smoke, so frame-time captures ran: in 71 native sessions I07, I06, A14 and J19's carry-overs completed, and 40 ten-minute PresentMon captures covered A12's baselines, I09's all-model and 64-block rocket scenes, E06's six traces and H06's first. I06 step 4's log census passed. A12 and I09 each met a third operator fault, A12's video capture dropping frames and I09's JEI scene closing a nested screen with one ESC, so under R713's cap A12's ten remaining segments, I09's fourteen JEI segments and the three rocket scenes that need A12's baselines wait for round 10. Root verified round 09's seal (45,658 files), and W526's independent judgment passed J19 step 1: all 96 frames are readable and match the server's menu data (R763). W526 also found that an unformed Astrobody Data Processor still draws Claim analysis as active, which W507's button rule leaves enabled; it waits for the candidate decision. [W527](../work/v1.8.0-root-queue/records/W527.md) prepared round 10 from round 09's open segments (R762, R767): A12 and I09 as whole rows with their paired baselines, A12's video encoded in memory with its gap checks unchanged, and every nested screen closed one asserted step at a time; C07 stays out because no operator cause is proved. In all 23 first-connection timeouts the server sent the Forge handshake and the client logged no receipt before the server dropped it about 31 seconds later; the cause is unproved, and round 10 records the handshake passively. W528 qualified round 09's 40 frame-time captures against their steps (R764, R765): the paired baselines pass I09 step 1 and the candidates hold the baselines' cadence with stalls only on teleports, reloads and full-screen switches, but five steps still need a client memory and cache record or the captures the caps stopped, so [W529](../work/v1.8.0-root-queue/records/W529.md) added them to round 10: client memory, cache classes and release probes read outside the timed spans, PresentMon's time base with markers, and seat readbacks (R767, R768). [W531](../work/v1.8.0-root-queue/records/W531.md) authored H06's device operations for a later round (R769, R770): four devices run together in one view, but the black-hole generator needs a station orbiting Cygnus and runs separately, and its baselines still need provisioned worlds. [W530](../work/v1.8.0-root-queue/records/W530.md) ran round 10 from 11:00 on 2026-11-30 (R771, R777). Root qualified its smoke at 11:09, and five segments completed: A12's six display baselines, the 64-block display, two flight baselines and the 64-block flight, in 13 sessions with no connection timeout. At 13:55 Windows refused to bring the empty-Forge baseline's window to the front while it typed a command. W530 stopped and sealed the round, and Root verified the seal (113,214 files). A12 and I09 stay NOT_RUN, so the score does not change. [W537](../work/v1.8.0-root-queue/TASK-W537-HARNESS-FOCUS-WAIT.md) makes the harness wait out a refused foreground for up to 30 seconds and name the window that holds it. Round 10's unreached segments join a later round. [W532](../work/v1.8.0-root-queue/records/W532.md) mapped the 202 open steps outside A12 and I09 (R772, R773): 38 need only rebinding, 123 need authoring in 37 one-session tasks, 33 need a harness observer or action that Root must scope, and the forecast is about nine daily windows. [W533](../work/v1.8.0-root-queue/records/W533.md) prepared round 11's first block (R773, R775): the smoke and A14, C04 and I04 as whole rows, 248 minutes, which [W535](../work/v1.8.0-root-queue/records/W535.md) ran from 16:30 on 2026-11-30 after [W538](../work/v1.8.0-root-queue/records/W538.md) moved its window (R777, R781, R782). Root qualified the smoke at 16:46, and A14 completed all its inputs. C04's continuous collision video then reached the harness's 45 MiB file bound after 14.4 seconds, so W535 stopped and sealed the round (118,237 files, verified by Root), and I04 was not reached. [W542](../work/v1.8.0-root-queue/TASK-W542-C04-VIDEO-PARTS-ROUND13.md) split such videos into consecutive parts below the unchanged bound, with continuity checked at every join, and prepared round 13, C04 and I04 from 22:00 on 2026-12-01 (R783). [W534](../work/v1.8.0-root-queue/records/W534.md) and [W536](../work/v1.8.0-root-queue/records/W536.md) authored D04's and D06's same-copy restarts and A13's and B06's interfaces and destination pack (R776, R779). [W539](../work/v1.8.0-root-queue/records/W539.md) prepared round 12 (R780): those four rows, then A12 and I09 as whole rows again, which [W540](../work/v1.8.0-root-queue/TASK-W540-PHASE2-ROUND12-RUN.md) ran from 18:30 on 2026-11-30 after [W541](../work/v1.8.0-root-queue/TASK-W541-ROUND12-WINDOW-EARLIER.md) moved its start (R782), with no scored result. Round 14 ([W548](../work/v1.8.0-root-queue/records/W548.md)) completed D04. Round 15 ([W553](../work/v1.8.0-root-queue/records/W553.md), R815) and round 13 (W543, R829) stopped A13, B06, A12, I04, A02 and E01. Most of these stops came when a click right after a teleport opened no screen, and [W566](../work/v1.8.0-root-queue/records/W566.md) could not prove why (R818). W573 found no general timing cause across 3,114 such clicks, while E01's crafting table was simply never placed (R838). Steps whose action never completed keep their earlier result (R832). [W567](../work/v1.8.0-root-queue/records/W567.md) makes round 16 record the click target when that happens; round 16 ran without a qualified smoke and ended QUALIFICATION_ABSENT (R821, R831). Round 17 ([W570](../work/v1.8.0-root-queue/records/W570.md), R826, R858) stopped A12 and I09 on two screens that did not open, and [W583](../work/v1.8.0-root-queue/records/W583.md) proved both causes lie in the request inputs: fuelling the 512-block rocket leaves empty gas canisters in the boarding hand, and a second Escape closes the inventory (R865). W583 also found F-W583-01: holding any fluid container, even an empty gas canister, replaces the rocket console with a refusal, a minor candidate finding for the candidate decision. Round 18 ([W577](../work/v1.8.0-root-queue/records/W577.md), R863) ran only its smoke, because J19 needs inputs from two genuinely signed-in clients (F-W577-02), and rounds 19 and 19b ([W580](../work/v1.8.0-root-queue/records/W580.md), R867, R869) stopped before Java: J14's, I06's and I08's sessions were never made executable (F-W580-05), so those rows stay NOT_RUN until a later task makes them executable. Round 20 ([W584](../work/v1.8.0-root-queue/records/W584.md), R866, R868, R870) runs every other unrun row with W583's corrections. The 12 PresentMon steps run in rounds 09 and 10 (R728) with
  [W491](../work/v1.8.0-root-queue/records/W491.md)'s captures, [W503](../work/v1.8.0-root-queue/records/W503.md)'s player-launched flights, all-model scene and split JEI
  sessions, and the harness's baseline launches ([W498](../work/v1.8.0-root-queue/records/W498.md), [W501](../work/v1.8.0-root-queue/records/W501.md); R722, R727), which pair a
  vanilla world with five of the seven candidate worlds and add a JEI-only client. [W509](../work/v1.8.0-root-queue/records/W509.md)'s recaptures
  of four open steps join them, as amended after [W510](../work/v1.8.0-root-queue/records/W510.md)'s review (R734, R735).

### Campaign coverage and performance

Here S1 means packaged dedicated-server validation and S2 means forced-stop/recovery validation;
V1 means a real-GPU client and V2 means two real clients.
The reference node (REF) is the owner's Debian 12 machine with 4 vCPU and 8 GiB, governed by
[docs/17 section 4](../17-V1PLUS-QUALITY-BUDGETS.md#4-参考服务器预算).

- **Native and named-test coverage.** The C6 native results replace the old wait for a
  candidate run, not the remaining NOT_COVERED rows. [W466](../work/v1.8.0-root-queue/records/W466.md)/R671 maps all 89
  named hosted GameTest rows of the C6 report to C6's per-shard results (hosted A1 PASS, 86 distinct methods),
  correcting W455/R651's reading that only an aggregate existed; hosted A1 is not native, client, reference-node
  or soak evidence. [FUEL-ADMISSION-REPORT F22/F23](../work/v1.8.0-root-queue/records/FUEL-ADMISSION-REPORT.md) retains older
  unselected loader cuts. Close the rest with exact candidate-bound named evidence and required
  S1/S2 integration/restart coverage, preserving failed and structurally unreachable rows
  rather than treating fixture evidence from an earlier JAR as acceptance.
- **Partial packages and checklist integration.** K02's eight UNKNOWN native cuts that failed in W447
  pass on C6 with the exact UNKNOWN log expectation ([W461](../work/v1.8.0-root-queue/records/W461.md), R664), so every
  sealed native row has a passing C6 attempt. With the rocket's chunk kept loaded at both ends, as a
  requesting player would ([W465](../work/v1.8.0-root-queue/records/W465.md), R666, R667), K02's flight matrix has 7 PASS and
  3 FAIL; the three failures (DESTINATION_SPAWNED, PASSENGERS_TRANSFERRED and SOURCE_REMOVED) are
  NOT_REACHABLE_ON_C6 under [W462](../work/v1.8.0-root-queue/records/W462.md) and need a new checkpoint hook and candidate,
  which Root recommends for v1.9; W447's and W463's counted results stay as recorded, and
  [QUEUE](../work/v1.8.0-root-queue/QUEUE.md) keeps the chain from R661 to R667. [W458](../work/v1.8.0-root-queue/records/W458.md) wrote K02's and K12's
  deliveries into checklists A to J (R669, closing the final audit's M9); K12's J05, J08, J09, J10, J11 and J17 gaps
  remain as accepted under [W454/R655](../work/v1.8.0-root-queue/records/W454.md). Close only when the campaign has evidence
  for the covered steps and explicitly retains the uncovered steps, including K02's three unreachable checkpoints,
  its passenger and client steps, the reference-node flush bracket and external-stop recipes.
- **Off-switch client gaps.** [W453/R647](../work/v1.8.0-root-queue/records/W453.md) leaves the connected-safe fuel
  controller, arbitrary-owner cap rows and listed J24/J27/J29 steps NOT_COVERED, while the
  held rocket, seat pins and account-owned package setup require campaign clients.
  Close only with the stated live-client evidence, or the owner's explicit off-switch
  disposition; a controller/probe change would require a new candidate, not silent
  fixture NBT edits.
- **V1, V2 and compatibility.** No slice has final real-GPU or two-client evidence;
  [W269](../work/v1.8.0-root-queue/records/W269.md) supplies the marked-world gate but is not an executed campaign, and
  the earlier single-player rounds are development findings rather than candidate acceptance.
  Close with C6-bound [campaign checklists](../work/v1.8.0-root-queue/records/CAMPAIGN-PREP-BREAKDOWN.md), including the
  bay passenger exit, menus, seat positions, sky/landing appearance, resource reload,
  Forge-by-JEI compatibility and real progression recording; software rendering is not V1/V2.
- **Reference workload and soak.** The docs/17 workload, reference-node measurements
  and joint four-hour soak remain unqualified, and K10's short Windows railgun windows
  were below [ADR-054](../decisions/ADR-054-ENDGAME-AUTHORITY-PROTECTION-AND-AUDIT.md)'s
  requirement under R635. Close with reference-node results and the retained budgets,
  with a repair or owner-approved ADR disposition if the throughput deficit persists;
  A09's per-tick distribution requires R648's separate hooks-only run.
- **Journal completion and storage availability.** [W208](../work/v1.8.0-root-queue/records/W208.md) and [W210](../work/v1.8.0-root-queue/records/W210.md)
  improve scoped near-bound measurements but leave interrupted/traffic/UNKNOWN/expiry,
  sustained storage-fault, stuck-I/O, watchdog, power-loss and shutdown availability
  unqualified, with the retained sealed transaction (U in W208's matrix) able to remain
  held without a time bound.
  Close with those measured workloads and the R-040 disposition; low request cost,
  safe rollback and off-thread writing alone are not completion guarantees.
- **Governed-destination first use.** [W215](../work/v1.8.0-root-queue/records/W215.md) still fails the full-observation
  new-strip and generated-contained first-checkpoint budgets, and its unconditional
  startup initialization/fatal missing-class policy remains in R-035 after
  [W217](../work/v1.8.0-root-queue/records/W217.md). Close with the missing budget/reference qualification and scoped
  disposition; timing-only results and the dependency guard do not erase those failures.
- **Survey fallback and restore costs.** [W216](../work/v1.8.0-root-queue/records/W216.md) and [W218](../work/v1.8.0-root-queue/records/W218.md)
  retain R-030's unknown-size whole-root fallback, eager restore cost and unqualified
  fallback frequency, per-tick concurrency, native startup, reference load and long-soak
  effects. Close with that qualification and disposition, not isolated START medians.
- **Shared-chain evidence boundaries.** [W204](../work/v1.8.0-root-queue/records/W204.md) proves request-driven old-pad
  claim reconciliation, not an automatic sweep or replay of a lost return-completion
  callback; offline-crew waits, unsupported-storage R5(c), external saves/playerdata
  limits and liveness under continuous external saves remain in
  [FUEL-ADMISSION-REPORT](../work/v1.8.0-root-queue/records/FUEL-ADMISSION-REPORT.md). Close with the required targeted
  evidence or scoped owner disposition; uncrewed/already-loaded fixtures do not establish
  physical-pad, maximum-resource or real-player coverage.
- **Loader recovery limits.** [W211](../work/v1.8.0-root-queue/records/W211.md)'s ordinary F9/P1-F8/N2 forms are
  structurally unreachable for loader-bound rockets, not passes, and its first BI O-veto
  attempt, failed downgrade rows and unobservable in-process E4 failures keep their
  verdicts; governed publication/pad analogues have successor evidence in W220/W221.
  Close only the remaining acceptance scope with the exact covered variants and
  residual disposition, preserving fixture-owned persisted-phase and test-seam limits.
- **Bay protection and exit risks.** [W327's audit](../work/v1.8.0-root-queue/TASK-W327-ADMISSION-RISK-AUDIT.md) and the
  [risk register](../11-RISK-REGISTER.md) retain the session-wide NOT_LOADED
  launch hold when file presence cannot be proved, released/REPAIR receipts occupying
  shared pending slots until offline repair, the shared coordinate pool and estimated
  deployment-step D6 wait bounds. Close through the relevant measured campaign coverage and owner
  disposition, including the safe passenger exit's V2 session, not from the already
  decided neutral-source/exit/per-owner-limit design choices.
- **Crash/fault residuals.** [W451/R641](../work/v1.8.0-root-queue/records/W451.md) leaves X01's late-loss outcomes failed
  and the next cargo load/unload, disassembly or launch untested; that next-operation
  test is a precondition for later enablement, not additional v1.8 implementation.
  [C6-SWITCH-REPORT section 13](../work/v1.8.0-root-queue/records/C6-SWITCH-REPORT.md) retains X02's original bay-image
  diagnostic omission, satellite retry/oracle mismatch, ledger STALE rollback and
  uncovered stores; close only with applicable evidence and explicit scoped
  disposition, without claiming application-level simulation proves real power-loss safety.

### Intermittent tests and observations

Each item below remains open: a merged fix or a passing rerun is not an explicit closure of
the stated recurrence condition, and historical failed attempts remain failed.
[W467](../work/v1.8.0-root-queue/records/W467.md) surveyed the 346 hosted regression runs from 2026-11-02 to 2026-11-23
under R672's rule (R674): the 18 items that met it are closed in the implementation log.
[W469](../work/v1.8.0-root-queue/records/W469.md) then ran C6's full GameTest inventory three times locally, once
unloaded and twice under CPU load, with no failure (R676): the five items whose condition named local or loaded
full runs and that had no hosted recurrence after their fix are closed in the implementation log. The adapter
component, bay deployment matrix and bay exit FIFO items are closed there too (R677): their only hosted failures
after their fixes were the source failures of four other items that were fixed afterwards and closed by R674, and
all their tests passed in W469's three runs. The items below keep their conditions.

- **Escrow proof and monitor timing.** [W94](../work/v1.8.0-root-queue/records/W94.md), [W94B's follow-up](../work/v1.8.0-root-queue/QUEUE.md),
  [W111](../work/v1.8.0-root-queue/records/W111.md) and [W209](../work/v1.8.0-root-queue/records/W209.md) corrected the supersession/fixture-generation
  and pre-PREPARED autosave windows, but a second natural supersession can still exhaust
  the existing proof budget and arbitrary explicit saves/I/O stalls are not prevented.
  Close only with the remaining proof-budget/recurrence evidence, not W209's scoped
  reproduction fix.
- **Terminal-journal unit acknowledgement (2026-11-17).** [QUEUE's W372D/W372R
  observations](../work/v1.8.0-root-queue/QUEUE.md) retain the single failure without its XML, followed by
  isolated and complete passing runs; Root's slow-write reading is not a reproduced cause.
  The observation remains open, and a recurrence requires a diagnostic task.
- **Light transmission (2026-11-21).** [QUEUE's W433/R602](../work/v1.8.0-root-queue/QUEUE.md) retains run
  44861941486's opaque-control failures and the isolated branch's passing run 44886451261.
  It stays open until W433 merges after the C6 freeze and shared runs pass.

- **Bay mission matrix (2026-11-23).** Run 45190217982 on `codex/v1.8.0-w463`, whose `src/main` equals C6,
  failed attempt 1 in `BayMissionRowGameTests.initialMissionProofReplayAndPromotionMatrix` (variant
  NONE/REGISTERED_REMOVED_DATA), the method behind C6-SWITCH-REPORT rows F2.2 to F2.7 and F5.7.
  [W468](../work/v1.8.0-root-queue/records/W468.md) classifies it as a test timing failure (R673): the real satellite
  scheduler can complete the captured mission inside the observed window, and the fixture fix waits for v1.9 or a
  later candidate because `src/main` is frozen. It stays open until later runs show no recurrence.
- **Escrow writer re-entry in settlement fixtures (2026-11-29).** Run 46192966330 on `codex/v1.8.0-w517`, whose
  escrow and GameTest code equal C6, crashed shard 2's GameTest server in `rocket_settlement_idle` with `Stale or
  foreign writer callback`. [W520](../work/v1.8.0-root-queue/records/W520.md) classifies it as a test failure (R753): the fixture's L1
  callback requests a ledger write inside the writer's tick, which captures it twice when L1 is acknowledged ten
  or more ticks late; two other settlement fixtures share the pattern. No ordinary C6 server builds this writer,
  because every production admission switch is off; the writer's re-entrant capture is recorded in R-035 and must
  be fixed before any switch is turned on. The fixture fix joins the unmerged fix branches; the item stays open
  until later runs show no recurrence.
- **Transfer recovery GameTest, reopened (2026-11-29).** W521's local full run on `codex/v1.8.0-w517`, whose
  transfer and recovery code equal C6, failed `transferRecoveryReconcilesAllEntityPresenceCases` with
  `RETRY_LATER` and a retirement superseded by a save (`SUPERSEDING_SAVE`). A world save ran one second into the
  batch, and W381's fixture (R492) fails on any second attempt by design. Root's reading from the log (R755): a
  test timing failure. The item closed by R492 is reopened; a fixture fix for a later candidate starts the
  recovery outside a world save. It stays open until later runs show no recurrence.

Only the owner marks a Gate or the version as passed.
