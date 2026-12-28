# W617 — Review the archived A13 oxygen vent interaction

Version: v1.8.0. Root: Codex. Status: partial actions reviewed; capture obstruction recorded.

## Question and scope

[W536](records/W536.md) distinguishes the suit workstation from
the oxygen vent. Identify what the original production vent
displays when empty-handed, after a single fill and after a
refused fill. Compare the native evidence with the corresponding
server receipts in the six [A13 cells](records/CAMPAIGN-CHECKLISTS-A.md#a13---core-screens-at-supported-scales).
Report effective display size, language, legibility, any overlap
and the limits of each observation. Keep the action bar and
the screen requirements distinct.

Read only the relevant members of [round 22](records/W595.md)
and their manifest. [W599](records/W599.md) judged the
satellite terminal, not these partial vent actions. Do not
repeat the archive-wide audit or launch a client. No change
to the scorer, prior judgments, candidate, workstation branch,
vent or acceptance criteria is in scope.

Root writes the review to
`D:/GitHub/ARCE-Task-Evidence/root-queue/W617-vent-hand-review`
and maintains this record, queue, status, handoff and
implementation log. Report the original frame locations and
hashes instead of copying source media.

## Findings

The six C6 sessions recorded a right click with an empty
hand on the vent at (48, 150, 34). No screen opened.
The first canister click moved the vent from 0 to 1,000
units. Slot 0 then held four canisters after starting with
five. In the capacity control the test supplied a new stack
of four. After three clicks the vent held 4,000 units.
After the last click it still held 4,000 and slot 0 held
one canister. These are separate controls, not a continuous
inventory trace. None of these server receipts establishes
that the messages were readable.

| Cells | Effective display | Refusal observation |
|---|---|---|
| r0, r3 | 1280 × 720, scale 2 | Both complete messages fit, including 4,000. The chat background darkens the first words. |
| r1, r4 | 1280 × 720, scale 3 | The test's `W575_TARGET_PRESENT` line crosses the beginning of the message in both languages. The number is visible, but the entire refusal cannot be certified. |
| r2, r5 | 2560 × 1440, scale 4 | Both complete messages fit without a crossing line. F11 entered native fullscreen from 1920 × 1080 and restored it afterwards. |

The English status text also crosses a game-mode message,
and both scale-3 fills overlap screenshot notifications.
These are capture obstructions, not evidence that the
production vent clips its own text. [W618](TASK-W618-VENT-CHAT-CONTROL.md)
isolates the chat effect. A13 step 4 remains incomplete.
No vent screen was introduced or credited.

## Evidence

Under the review directory above, `receipts/review.json`
identifies all 18 native F2 frames, the six display receipts,
their original names, sizes, times and SHA-256 values.
`observations/frames.json` pairs the native-resolution visual
notes with the frame digests. Only selected members of the
round-22 archive were read. The screenshots remain in place.

- `w617_vent_frames.py --collect`: six sessions and three
  actions each; seal `d3d53c5615aac29b1cfc02d0dfdf85c88cab3b5ba85f0cc8814013e3c747412a`.
- `w617_vent_review.py`: 18 observations and eight negative
  tests covering commands, readbacks, viewport, media and
  order. Seal `99d88490f7cc6fecb33c817b22bcd9e908716c37069e3c99dacc8967fa1d8667`.
