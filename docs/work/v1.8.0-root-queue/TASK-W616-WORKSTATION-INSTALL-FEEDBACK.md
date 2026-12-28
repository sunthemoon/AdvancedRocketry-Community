# W616 — Explain an empty workstation install

Version: v1.8.0. Root: Codex. Status: hosted regression verified; six native controls prepared.

[W536](records/W536.md) and [W599](records/W599.md) distinguish
the missing workstation explanation from the satellite refusal.
A13 step 4 installs a pressure tank, reopens the suit workstation
and presses Install with the module slot empty. The original
server inventory check alone cannot establish player feedback.

## Scope

Work in `D:/GitHub/arce-v180-w616` on
`codex/v1.8.0-w616-workstation-feedback`, starting at the
[W614 combination](TASK-W614-PACKAGE-COMPATIBILITY.md)
`2a7f5f44025dbd301a09b1fb2c90fb78e5b2415d`. Limit changes to
the workstation's existing server-side install handling, the
equipment translations, their generated language entries and
focused tests. Root maintains this task, queue, log, status
and handoff. Keep evidence under
`D:/GitHub/ARCE-Task-Evidence/root-queue/W616-workstation-feedback`
or the dedicated external comparison directory.

Use existing player feedback on the server's validated button
intent. Do not infer an install result on the client, consume
items on refusal, report another failure as a missing component,
send messages to bystanders or change cooldown, menu validity
or return values. Do not change protocol, persistence, remove
actions, vent interactions, the frozen product or an existing
evidence package. This is not a candidate or release decision.

## Checks

Cover the empty module case after installation, successful
installation and unrelated input. Check both languages and
preserve the preceding installed tank and remaining inventory.
Use the isolated branch's hosted regression for clean build,
DataGen and GameTest. Keep the original C6 results; record
new native evidence for the changed feedback and any layout
problem separately. A13 step 4 also references the vent's
actual hand interaction. The workstation check does not
authorize a new vent screen or close the entire step.

## Development implementation

Branch commit `093964a898277b219193905faa8c4eff2ffc732f`
adds the existing server action-bar notification only after a
validated install returns no edit with armor present and the
module slot empty. The server still returns false. No change to
the button IDs, input filtering, menu, saving, transfers or
network protocol is needed. Both generated translations match
the equipment language source. Restoring the generated files'
original EOF format leaves a single added key per language.

The new GameTest installs one pressure tank, checks the ignored
same-tick click, reopens the menu, sends an unknown button and
checks the refusal, exactly one localized overlay and unchanged
stacks and inventory. The client unit checks the English and
Chinese strings and the notice bounds at scales 2 and 3. This
layout estimate does not replace a native frame.

[Hosted regression](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52357424830)
targets this exact commit. Keep execution, artifact verification
and the visual comparison separate.

## Hosted build and runtime

The build for commit `093964a89` passed 6,876 tests in 1,231
suites, with no failures, errors or skips, plus two clean
DataGen runs. The packaged JAR contains 6,703 members. The
provenance and runtime bundle both identify that exact JAR.
The build and runtime seals do not prove GameTest execution.

The initial five-member comparison against W614 stopped on
two additional changed class files. Inspection accounted for
both before sealing the build. The workstation GameTest's
synthetic switch class differs only in the line number of
the same statement, 41 to 43. The source of `MissionPayload`
is unchanged. Only its last six bytes differ in order: the
three permitted class references are 9, 13, 11 rather than
13, 9, 11. The verifier requires both exact hash pairs,
byte ranges and source comparisons. The other changes are
the three expected classes and one key per language. No
JAR member was added or removed.

Evidence: `D:/GitHub/ARCE-Task-Evidence/root-queue/W616-workstation-feedback-hosted-52357424830`.

- JAR: `358b4bb3e12255145768ba7d9b275f43e467eb854f2304d4ff6ac56cf82ca21c`.
- `verify_w616_hosted.py --build`: `3e708941cd042c0bb8e73eb8436218211f94cb20ac6ebf03aec36718e45d06a8`.
- `verify_w616_game_tests.py --runtime`: `4a633fe922309c6eedeee11086718fdf441cb1b6659f5447267e72adc1813881`.

## GameTest union

`verify_w616_game_tests.py --union` checked the [same hosted
run](https://github.com/sunthemoon/AdvancedRocketry-Community/actions/runs/52357424830)
against the verified runtime and W614 roster. An earlier
download attempt encountered the API quota. After the reset
the existing artifacts were available without a rerun.

All 1,889 tests in 826 batches are accounted for.
The four shards ran 406, 647, 407 and 429 tests. The only
addition was the workstation refusal on shard 2, with one
attempt and one required success. Replaying the original
logs verified the per-shard and aggregate limits, including
12 server-overload warnings (3, 5, 1 and 3). All 16 vents were
ready by tick 2. After 90 warmup ticks the 6,000 measured
passes required no more inspections. The peak was 112.

`verified-native-union` seal:
`d55345dfca94c2132c35796e400ceabc6eeb687f2f6a52f74b32431ff032a58c`.

## A13 comparison inputs

`prepare_w616_a13.py --prepare` projected the six original
workstation profiles, in order 1, 4, 0, 3, 2 and 5. The 46
authored groups give 100 fixed requests with 612 command
checks. Keep all six fresh K16/v2 copies separate, without
JEI or world export. The two scale-4 cases must enter native
fullscreen and return to the launch resolution.

The first offline test attempt selected a loaded-area guard
instead of the install group in three negative cases. The
tests now locate that group by its exact request ID.
`test_w616_a13.py --seal`, `test_w616_dispatch.py` and
`test_w616_review.py` passed 20, 14 and 7 tests respectively.
Adjacent groups require a screen close. Its synthetic reply
is for unit input only; the actual close, inventory and
feedback must be verified in each new session.

Directory: `D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes/w616-a13-workstation`.

- Admission: `b19346214c58ec98519c7262c0213101dc795e6e13c250264a6c84caff57cc03`.
- Offline: `08bc190a1d923e65ce41c0c83bf325e6576ce0e9201c9b09d0636768fe4b6ba0`.
- Control tests: `9ec7ffd80b5a1a6936e22aa9b53ccd87d96ece33bb6e696c03ab693c7d26e93f`.
- Dispatch tests: `0cace0ec25a804e24225d22e42dd28902469b541fd8b0a5f7c64d5a87e59b912`.
- Frame reader tests: `adf25beaf901cc38340b847758f64c94f3ad30c10d15b20e9ca65911ac7ecea9`.

The first launch requires the independent terminal of
`phase2/q618` and the release of both owners. No native case
or client verdict is included in these offline receipts.
