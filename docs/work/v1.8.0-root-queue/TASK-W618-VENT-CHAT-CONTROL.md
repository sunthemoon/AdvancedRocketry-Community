# W618 — Isolate chat interference in the vent feedback

Version: v1.8.0. Root: Codex. Status: two controls prepared; W616 frame review required before launch.

[W617](TASK-W617-VENT-HAND-REVIEW.md) found overlapping test
messages in both 1280 × 720 scale-3 vent refusal frames. Use
the development branch tested by [W616](TASK-W616-WORKSTATION-INSTALL-FEEDBACK.md)
once the hosted regression and the workstation controls are
verified. Compare the current in-world hand interaction in
English and Simplified Chinese. This is not a repeat of the
C6 sessions or a change to their results.

## Method

Use separate disposable copies of K16/v2 without JEI. Keep
round 22's display settings, source checks, staging, targets,
clicks, slot counts and oxygen readbacks. Use the client's
existing clear-chat shortcut after the last test broadcast
and before each measured click. Keep the original server
logs and native HUD. Verify that each request still contains
the original actions in order, then check the receipts and
inspect the native frames. Account for any movement, change
of view or residual overlay. Keep capture errors separate
from product findings.

Run only after both prior owners have exited, the 90-second
cooldown, a fresh desktop check and disk and lock checks.
This test owns no saved world, and it may not interrupt
a quarry, restart or successor session.

Root owns the scripts and records for this control under
`D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes` with the
`w618` identifier, plus this task, queue, status, handoff
and log. No product, menu, protocol, asset, unmodified
reference capture, score or Gate change is in scope.

## Offline controls

`prepare_w618_a13.py --prepare` verified 270 commands in 12
authored groups and 32 fixed requests across cases 1 and 4.
The original click commands and target guards are retained.
`test_w618_a13.py --seal` passed 19 tests. The first dispatch
test failed to create the parent of a temporary review
directory. After creating that fixture, `test_w618_dispatch.py`
passed 14 tests and `test_w618_review.py` passed seven.
Neither test suite supplies actual visual evidence.

Directory: `D:/GitHub/ARCE-Task-Evidence/w604-solar-recipes/w618-vent-chat-control`.

- Admission: `21e08dfefd201f04d7b4e48d959c12add955eb503a37c8c747ab88c75a57bbfd`.
- Offline: `f5561391a8409a7124cd51c25094dff9015f0c05caaba84fb1c069958e48ce10`.
- Control tests: `09cab0b5e6d27381e9f564bb9ff84e47b8b41817ef0ea7d8ce651f1fbc5c57ee`.
- Dispatch tests: `88462c063ab9f3affd7315cc2a1eb1e7fa20fdaef827347d041735b77bea6242`.
- Frame reader tests: `b9ea611af6a1d5a888887ef0cb76df2178ac0a54b47eda654a68f1a2704c92a9`.

Keep both launches behind the completed W616 frame review.
Check the hand, HUD text and remaining items in the native
frames before reaching a conclusion on the chat overlap.
