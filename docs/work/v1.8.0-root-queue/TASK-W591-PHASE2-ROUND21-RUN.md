# TASK W591: run round 21 from W586's, W588's and W589's inputs with W590's client fix

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w591` that Root creates there from the shared commit named in QUEUE row W591. That commit contains W590's fix to `scripts/campaign_client/input.py`. Round 21's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W591-PHASE2-ROUND21-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decision R884 (QUEUE row W591), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W585](TASK-W585-PHASE2-ROUND20-RUN.md) applies, except its first-start change and where this task changes it |
| Sources | The records of [W586](records/W586.md), [W588](records/W588.md), [W589](records/W589.md) and [W590](records/W590.md); round 21 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w586/round-21/`, identified by W589's whole-round inventory `w589/delivery-inputs.json` (SHA-256 `b793d884279f7f1d42e9f9b704a9cd69c9bc72ff7fa4dec2c32d69c1474abaf0`). Read the runbook `round-21/w586/OPERATOR-RUNBOOK.md` before starting |
| Outputs | Outside Git: the round's evidence in `round-21/`, with your notes in `round-21/w591/`, sealed at the end with `round-21/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W591.md` |
| Window | Segments start from 12:00 on 2026-12-02 and not at or after 00:00 on 2026-12-12, as prepared. Do not change the window |

## What is different from W585

- **The package.** The order is the smoke, then J14, I06 and I08, each as a whole row, conservatively 3,147 minutes.
  It carries W588's corrected target readbacks and W589's vanilla crafting tables.
- **The client.** Round 21 runs with W590's client: each click posts its move again immediately before the button
  messages. Your checkout must contain W590's commit `74cfe1977`; confirm it before Java.
- **Predecessor.** Round 20 is sealed (`phase2/authoring-w584/round-20/SHA256SUMS.txt`). Before any Java, check that
  no Java runs, the heavy-JVM lock is absent and that seal exists. Never touch another round.
- **Admission.** Root's static check found all 108 sessions present and `execution_ready`, every estimate within
  bound and no session that needs a genuine pair, and W586's real-loader proof passes. If an entry still refuses
  before any session, stop and report without sealing. Never change an admission guard, flag or plan to get past it.

## What to do

1. **Before Java:**
   - Verify every file of `round-21/` against `w589/delivery-inputs.json`.
   - Check the JAR hash and the fixture seals, free space above 10 GB on C and on D, and the machine as above.
   - **Update the two places W590 named (R884),** and nothing else:
     - `round-21/w586/run_matrix.py` line 20: the expected harness test count from 246 to 256, because W590 added ten
       harness tests;
     - regenerate `w486/action-wait-accounting.json` with its own producer, `tools/authoring_costs.py` (and the
       `w563/tools/` copy if it produces one), because it records the hash of `scripts/campaign_client/input.py`.
     Keep each file's line endings. Keep the originals under `round-21/w591/r884-originals/` and record every before
     and after SHA-256 in `round-21/w591/r884-correction.json`.
   - Run W589's prescribed checks, as its record lists them, plus the 256 harness tests. If a check fails only
     because it pins the old harness count or the old `input.py` hash, apply the same rule to it and record it. If
     anything else fails, stop before Java without sealing and report.
2. **Run the smoke** alone. Then wait for Root's qualification, checking every five minutes for up to 90 minutes,
   or end the round with `QUALIFICATION_ABSENT`.
3. **Run the rest** with a new tag as the runbook says, applying the stopped-row procedure, one retry per pre-join
   timeout and recording each focus refusal's holder.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 21. Record every disposition,
   accepted refusal, blocked row, observer receipt, failed target readback and session that reached the limit.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- No seal without a native session: if the round stops before any native session runs, leave it unsealed and report.
- While your round runs, sleep at most 30 minutes at a time, so that a stopped row is handled within half an hour.
- If a removal of your own temporary copy is refused, try a plain `python -B` script once. If that is refused too,
  record the target with its file count and bytes, and stop before sealing; Root removes it and resumes you.
- Do not edit any other round folder, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.

## R885 follow-up

You stopped before Java because the isolated producer `w563/tools/authoring_costs.py` needs a missing sibling input.
Root accepts your record. Your record also shows that round 21's inputs never contained `w486/action-wait-accounting.json`:
the main producer created it from nothing. So no round 21 input pins `input.py` through that file, and R884's
regeneration step was unnecessary. Root withdraws it:

1. Do not run either accounting producer. Remove the main `w486/action-wait-accounting.json` you created, so round 21
   is again as W589's inventory lists it apart from the `run_matrix.py` count, and record that in
   `round-21/w591/r885-correction.json`.
2. Keep the `w586/run_matrix.py` change (246 to 256).
3. Continue from step 1's remaining checks: run W589's prescribed checks and the 256 harness tests. If anything fails
   other than a pin of the old harness count, stop before Java without sealing and report.
4. Then run the smoke, wait for Root's qualification and run the rest exactly as the sections above say.

## R886 follow-up

The smoke entry refused because `profiles/vanilla-1.20.1/dependency-inventory.json` and
`w512/w501-dependency-inventory.json` no longer match their runtime pins. W586's whitespace compaction
(`round-21/w586/metadata-compaction.json`) rewrote both; their parsed values are unchanged but the pins bind bytes.
Sealed round 20 holds both files with exactly the pinned SHA-256 (`9cd63afab3fc50f46d6bc2d156c8917519417fe354a98dc01027d93e61c813b0`
and `8785d259e254268d0195afcff8a0b20e84ed6fa017a36ab8eb8c9a440e83e652`). Root decides:

1. Copy each of those two files from `phase2/authoring-w584/round-20/` over its round 21 counterpart, after checking
   that the round 20 copy's SHA-256 equals the pin and that its parsed JSON equals round 21's. Change nothing else.
   Record both before and after hashes in `round-21/w591/r886-correction.json`. Round 20 stays read only.
2. Before the next entry, compare every runtime pin the entry checks with the actual bytes. If any other pin
   mismatches, stop before Java without sealing and report it.
3. Then run the smoke, wait for Root's qualification and run the rest exactly as the sections above say.

## R890 review: J14's stop and continuation

Root reviewed J14's stop in `j14-w586-s0`. The generated guard `w481-loaded-15184cc5ce288833` requires a Moon chunk to
be loaded before the next authored group, after the player has returned to the Overworld and the Moon has unloaded.
That is an authoring defect in the generated cross-dimension load guard (finding F-W591-01), not a C6 defect, and no
permitted operator correction changes a guard. Root decides:

1. Write J14's final disposition: stopped on F-W591-01, no permitted correction, with the stopped summary hash.
2. Continue from I06 with a new tag, applying the stopped-row procedure, then I08.
3. If a later session stops on the same guard shape (a `w481-loaded` guard for a dimension the player has left),
   write the same disposition and continue without waiting for Root. Any other stop follows the runbook as before.
4. Score, collect, record and seal as the sections above say once the last row has a final disposition.

## R891: dispose and continue without waiting

I06's second session stopped on `W578_GENERATOR_SUPPORT_EMPTY`, and the round has waited for Root since 16:02. For the
rest of round 21, Root replaces the runbook's wait for review:

1. Write I06's final disposition: stopped on that authored guard, no permitted operator correction, with the stopped
   summary hash. Continue with I08 under a new tag.
2. For every later stop, apply the stopped-row procedure yourself: one retry per pre-join timeout, a permitted
   correction only where the procedure already allows it, otherwise the row's final disposition. Then continue with
   the next row without waiting for Root. Never change a guard, pose, hand, wait, assertion or timeout.
3. Record every disposition for Root's later review, then score, collect, record and seal once the last row has a
   final disposition.
