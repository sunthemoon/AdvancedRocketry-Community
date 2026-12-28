# W618 — Isolate chat interference in the vent feedback

Version: v1.8.0. Root: Codex. Status: comparison scoped.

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
