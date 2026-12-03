# W601: restore the stopped round-23 session chains

Status: **in progress**. Root: Codex. Version: v1.8.0.
Execution and evidence: [W601 record](records/W601.md).
Depends on [W600](records/W600.md) and the sealed [W597 round](records/W597.md).
Keep C6 frozen. Write only in a fresh external successor-input package and
the assigned task record. Use a dedicated worktree for any tracked test-tool
change; declare its baseline and exact scope first.

1. Apply the W600 travel-ordering correction to the matching J14 and I08
   mining groups and the W600 aim correction to the matching I06 placement.
   Verify against the delivered operations and native receipts, including
   cloned/retry IDs, scenario copies and observer references. Leave other
   poses alone unless their actual geometry and dependencies are checked.
2. Rebuild any generated prechecks and bind each existing guard between
   its required travel and first protected read/write. Retain the required
   support, inventory and placement checks, positive/negative controls,
   originally allowed windows and timeouts, and clean-stop parent graph.
   Show exact authorized before/after deltas. In particular, a W600 copy
   must not serve as a production or restart parent.
3. Run the real full-session admission, command and target checks. Only
   after the fresh smoke is qualified and the heavy-JVM lock is available,
   start with the three formerly stopped **complete sessions**, not their
   short diagnostic prefixes. Preserve required restart parents only from clean stops.
   A downstream case runs only from its bound parent; stop and record a
   new failure rather than overwriting the old seal or relaxing an oracle.

Deliver the before/after manifest, command results, actual row/session
statuses and any new findings or unrun children. No new product or
candidate, switch change, version/Gate approval or release is included.
