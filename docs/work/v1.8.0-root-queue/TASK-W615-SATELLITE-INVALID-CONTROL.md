# W615 — Compare the invalid-components banner with the original A13 controls

Version: v1.8.0. Root: Codex. Status: offline inputs verified.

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

The only native order is R1, R4, R0, R3. After the q616
controller exits and its final session is independently
verified, `run_w615_a13.py --run CASE PRIOR_SEAL DISPATCH_PROOF`
can start one control in the original test window (before
06:30 Taipei on December 29). The first prior seal is the
independent q616 terminal review, never a live prefix.
Subsequent controls require the immediately preceding control
terminal and a 90-second interval. Once the later J14
sequence starts, this desktop order is no longer available.
No W615 native capture or visual judgment is claimed.
