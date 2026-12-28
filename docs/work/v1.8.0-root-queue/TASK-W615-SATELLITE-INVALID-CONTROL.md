# W615 — Compare the invalid-components banner with the original A13 controls

Version: v1.8.0. Root: Codex. Status: isolated comparisons reviewed.

[W599](records/W599.md) found that the satellite mission
terminal's refusal banner covers the hotbar at windowed GUI
scale 3 on C6. The [W613 checks](TASK-W613-TERMINAL-NOTICE.md)
use a different denial (result 16), JEI and a different world.
They do not resolve this case.

## Scope

Use only the isolated [W614 build](TASK-W614-PACKAGE-COMPATIBILITY.md)
at `2a7f5f44025dbd301a09b1fb2c90fb78e5b2415d`. Write a
private comparison in
`D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes` under
`w615-a13-invalid` and its W615 scripts. Update the Root
task, queue, log and handoff. No product, C6 verdict, approved
ledger, original world, sealed evidence or shared build changes.

## Controls

- Preserve the original round-22 effective options, satellite
  setup, first open, valid action, invalid action and native
  hovers. Use the original K16/v2 fixture with fresh copies,
  Forge 47.4.10 without JEI, 1280×720, English and Simplified
  Chinese, scale 3 and the scale-2 controls.
- Compare each actual request to its sealed input and require
  the complete sequence of server replies. A successful build
  spends 1,000 energy. The refusal must report result 18,
  leave 9,000 energy and retain the single output package.
- Verify both copies of the mod, the native profile, display
  settings and actual images. Inspect the slot row, feedback,
  titles and tooltip in each refusal. A server receipt does
  not establish visibility. Treat visual and input findings
  separately.
- Do not overlap another native session. No control can export
  a world or authorize the later J14 sessions. This is a
  development comparison, not a release or Gate decision.

## Offline qualification

The round-22 manifest is
`dbf9e28085d65b4284cb7903ff01fb839fc8e91bed0bc540f41c4b9deb2285ac`.
Only the selected records were read. All 72 requests match
their archived payloads and order within each case, including
the generated staging and loaded checks. The four sessions
use separate copies of the same original 64-file K16 fixture.
The original clicks, timings, assertions and hovers are unchanged.
The client and server mod copies must both match the W614 digest
`3d5078a9e964e6c8830454b04eb9616009be7c5d5b98466160b5af7dc0172993`.

The first preflight stopped before Java because the J14
settings helper requires a nonempty scene override. A13 has
no such override. The rejection and inputs are retained under
`w615-a13-rejected-settings` with seal
`a7cc14e40676e95d2c86f64347558909e050581715c38009daf1a150111ffe7d`.
The unadmitted runtime copy was removed. The replacement in
`w615-a13-invalid-r1` verifies the plain profile by running both
real settings binders on a harmless copy. It requires no
preset receipt, no extra file and byte-identical TOML. It
retains the original fixture, predecessor, baseline and
runtime checks. No J14 settings check changed.

- `prepare_w615_a13.py --prepare`: 24 authored groups, 72
  fixed requests and 580 command checks. Input:
  `600df4dd4f3e73e0df6ccbde3c6cfcff15b99d6825ffd3bdc3cf8b2e644d7ab1`.
  Offline seal: `ed59dfc05e07338856ed1d4ffc32643609f254c3e8e0ffbb369f680db9352552`.
- `test_w615_a13.py --seal`: 17 checks, including the deployed
  driver with the selected historical replies as reader inputs
  and rejection of wrong results, slots and actions. Seal:
  `d24071fce371018ae83fd79ac29377b0ab9a3db7dba1aef17f4ea748fa064b2e`.
- `test_w615_dispatch.py`: 14 checks on order, custody, timing,
  settings and refusal. Seal:
  `937c0146f19223c4a8214d7a43ee31fa6067b283a91061b4ef39aad1636e4fb3`.

The original native order is R1, R4, R0, R3. The first
time receipt is the independent q616 terminal seal. Later
controls require the preceding terminal and a 90-second
interval. No world transfers.

## Image review protocol

Each control must supply seven specific F2 frames: the final
display identity, the open terminal, the energy hover, the
loaded components, the built package, the refusal and the
refusal hover. `audit_w615_a13.py` checks the exact action
names, client resolution, native screenshot source, raw
hashes, GPU log and corresponding server responses before
binding the observations to the terminal seal.

`test_w615_review.py` passed seven new reader tests. The
archived inputs exercise the reader only. There were 28
distinct target frames across the four controls, not 28
new observations in those tests. Byte changes, non-native sources, swapped
or missing frames and disconnected notes are rejected.
The reader test seal is
`8b5284f6685650b746134f1c66ef050b2a6ebc55f3f52837e5adef3fc4fb0196`.

## Original controls on W614

`run_w615_a13.py` and `audit_w615_a13.py --review` verified
all 24 authored groups, 72 fixed requests and 28 task frames
on the RTX 3070 Laptop GPU. All four sessions closed cleanly.
The successful action left 9,000 FE and one package. The
subsequent refusal reported result 18 and retained both.

| Profile | Language | GUI | Terminal |
|---|---|---:|---|
| R1 | en_us | 3 | `136aaa91298e9ed27e41a90850271d571d16c9a05fd64b3bb1b773d2fd7a58db` |
| R4 | zh_cn | 3 | `59b182dbbbdeab34bc6308da7ec2c10e39549053b46bd33c2673f3bb9d7d1e70` |
| R0 | en_us | 2 | `9ff7f3bc2013e0331c87823b1e275367eb120885655a7c1c945b71d79a29f11c` |
| R3 | zh_cn | 2 | `f8176bb74df74b55ad96df9122661fed4dd8fdd916a7fc70cf176af6d66a20e9` |

In both languages at scale 3, the red inline reason is
shortened and retains `[INVALID_COMPONENTS]`. There is no
second strip. The headings, six actions and all nine hotbar
cells remain visible. At scale 2 a separate strip above
the panel lists all four components. These are visual
observations, not click tests. They do not change W599's
finding on C6.

The four input findings in `visual-review-evidence` refer
to one issue across the four profiles: the original S04
move is above the status. The energy hover works, but the
S04 screenshots cannot establish full-text status hover.
Review seal: `d269db76cc15a3f0cca53043112c46728ca0fdb72a9c9363f5ec21b9ec45091b`.

## Additional status hover

Use `w615-a13-status` with fresh copies only. The panel
height is 234 GUI units. The status begins at 94 from the
top of the panel. Preserve X and aim four units below that
edge. Only the last pointer Y changes, from 231 to 303 at
scale 3 and from 274 to 322 at scale 2. The preparer
compares every other field against the original W615
inputs and recomputes the staging plan. This experiment
does not replace an original frame or rerun its judgment.

- `prepare_w615_status.py --prepare`: 580 command checks;
  admission `2664eae8dc0c859d66a2f897c98bb464aad819ea7baa149a8659bfc02a7d7ae0`,
  offline seal `17e2d716308c56845e061c821bef18b2cfbf683c4a624b806af4eb16410ec03b`.
- `test_w615_status.py --seal`: 20 tests,
  `41f5dec404e0297e993dfe3c11879be90209948398327e993928a9405fda33fc`.
- `test_w615_status_dispatch.py`: 14 tests,
  `d8c17c4a2f0e7929295bc07dcb38f517e88b0d7c154ca2af2ada354f4c43eab1`.
- `test_w615_status_review.py`: eight reader tests,
  `bc03f6b9ac5aa4887a35960ef05f2393c3c8bd8226e1bac1387bb90fc0734d54`.

## Status hover results

The follow-up completed all 72 fixed requests on fresh copies
using the same W614 JAR, still without JEI. Each control
retained one output and 9,000 FE after server result 18.
The 28 additional F2 observations are independent of the
original pointer series.

| Profile | Last move | Tooltip | Terminal |
|---|---|---|---|
| R1 | 561, 303 | Two lines | `ce451001ed0eab24bbabc8a1b05f520803a4c2f0351020f745ca8ccde304dbc6` |
| R4 | 561, 303 | Two lines | `23ea6ca584db70dd87e5a7bd8db6374c2ff399c59fa690598a0d6bfcfc64d87f` |
| R0 | 588, 322 | Two lines | `803c57b5a60410b52cae1d3b695fd6a94027d36508a281dec98faade9bf28dd4` |
| R3 | 588, 322 | One line | `e466c9f789e008837dde8f3cfbcd15af0063afe392408cbc6dfe243a596fda18` |

The instruction and `[INVALID_COMPONENTS]` are complete on
hover in both languages at both scales. The transient box
crosses the end of the inline status, and in the two-line
cases reaches the top edge of Cancel. It does not cover
the hotbar. The non-hover frames show all actions and slots.
This does not establish the behavior of a click through a
tooltip, any other display size or the suit workstation.

`audit_w615_status.py --review w615-status-notes.json`
binds the images, exact effective actions, display profiles,
device logs and server readbacks. The review under
`w615-a13-status/visual-review-evidence` is sealed as
`2a845e31d9b89463d689dc3531f8df2f476b284210cab479094f2e0846e68124`.
R3 released at 02:10:05 Taipei on December 29. Both owners
exited normally. No world transferred and no Gate changed.
