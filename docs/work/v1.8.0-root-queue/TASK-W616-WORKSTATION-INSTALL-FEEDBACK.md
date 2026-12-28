# W616 — Explain an empty workstation install

Version: v1.8.0. Root: Codex. Status: hosted build verified; GameTests and native comparison open.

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
