# W600: isolate the round-23 native stops before the next full queue

Status: **verified at diagnostic scope**; see [W600 results](records/W600.md).
Root: Codex. Version: v1.8.0.
Input: frozen candidate C6 and [W597](records/W597.md)'s sealed round 23.
The round-22 overlay from [W598](records/W598.md) has a separate native
validation queue; it is not a replacement for the round-23 inputs.

Use a new external task directory under the campaign and, if tracked
changes are needed, a separately assigned worktree. Declare the exact
write scope and pinned baseline before dispatch. Do not write into
round 22, round 23, their parent fixtures, or the shared product tree.

1. **J14 and I08:** map the earliest Moon chunk read and write to their
   preceding travel, closed-screen state and actor position. Prepare the
   smallest isolated scene that exercises the original chunk check and
   required support read/write. Compare a staged and an unstaged attempt
   without replacing the check, adding persistent chunk tickets, changing
   exposure, or substituting a fixture for a campaign parent.
2. **I06:** reproduce the generator placement in a named copy with the
   original Survival and earned-item conditions. Record station safety
   events, actor pose, selected stack, hit block/face, target and adjacent
   blocks immediately around the click. Keep the placement and item-debit
   assertions, attempts and limits. Separate results for pose, safety return
   and inventory; do not infer the native hit from server position alone.
3. Run the actual loader dry check and the command checker before native
   work. Root approves the minimal case list, verifies the candidate/fixture
   hashes and acquires the heavy-JVM lock before running; use fresh copies,
   retain each failed attempt and verify cleanup. Small diagnostic successes
   do not count as full rows. Resume these rows only after each
   blocking prerequisite has a candidate-bound native result.

Deliver the command/result receipts, original and corrected file hashes,
limits, and an evidence-based disposition for each stop. No product patch,
publication, risk waiver, or version/Gate approval belongs in this task.
