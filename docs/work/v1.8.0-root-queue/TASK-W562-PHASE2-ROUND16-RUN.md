# TASK W562: run round 16 from 22:00 on 2026-12-01 from W561's inputs

Root: Claude. Date: 2026-12-01, last updated the same day for W567's observer and W568's earlier start (R823). Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w562` that Root creates there from W568's commit `8339b74a8`. Round 16's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W562-PHASE2-ROUND16-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decisions R810, R811, R819, R821, R822 and R823 (QUEUE rows W561, W562, W567 and W568), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W553](TASK-W553-PHASE2-ROUND15-RUN.md) applies, except where this task changes it |
| Sources | W561's, W567's and W568's records on your branch, [W556](records/W556.md), [W560](records/W560.md), [W566](records/W566.md) and round 16 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w561/round-16/`, identified by `w568/delivery-inputs.json` (SHA-256 `d6443c8e746697fa463f2b707322b7afdc870f181b5c05d902001df7f5c5420f`); read the runbook and the notes in `w561/`, `w567/` and `w568/` before starting |
| Outputs | Outside Git: the round's evidence in `round-16/`, with your notes in `round-16/w562/`, sealed at the end with `round-16/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W562.md` |
| Window | Segments start from **22:00 on 2026-12-01** and not at or after 14:30 on 2026-12-03. The input deadline is 14:43 on 2026-12-03; stop everything by 14:45 |

## What is different from W553

- **The package is W561's with W567's observer.** The order is the smoke, then J19, A13 and B06 as whole rows: 33
  sessions, projected at 714 minutes. It carries round 15's continue rule and refusal exception, with dispositions in
  `w561/row-dispositions/`, W557's command check and W558's midnight-rollover correction. Rerunning the dry checks
  regenerates their diagnostics, and those are the only expected differences.
- **Round 13 runs before you.** W543 runs round 13 on this machine until about 22:45 on 2026-12-01 and then seals it.
  Before any Java, wait until no Java runs, the heavy-JVM lock is absent and `round-13/SHA256SUMS.txt` exists. Check
  every minute for up to 180 minutes, then stop and report. Never touch round 13 or W543's processes.
- **J19 (R810).** Step 3 is judged on its four reachable pauses. The sustained UNLOADED case is a source finding
  (F-W560-UNLOAD), excluded from native requests, and never counts as a pass.
- **Screen failures (R818, R821).** When a request fails because a screen is not open, W567's observer records an F3
  frame and read-only readbacks before the usual failure capture. Keep its receipt with the session's evidence and index
  it in your record. It is evidence for Root, never a retry and never a pass.
- **Known open items.** A13 step 4 stays incomplete. B06 steps 6 and 8 stay FAIL. B06 step 7's missing screen has no
  proved cause, so if it recurs, follow the stopped-row procedure.

## What to do

1. **Before Java:**
   - Verify every file of `round-16/` against `w568/delivery-inputs.json`.
   - Check the JAR hash and the fixture seals, free space above 10 GB on C and on D, and the machine as above.
   - Run W568's prescribed checks: the dry validator (exit 2, structural PASS, zero rejected commands), the tests W568
     lists including W567's 18 observer tests, `w567/run_rollover.py` for round 13's capture file, the three dry
     checks and the 246 harness tests. W568 got exactly these results.
2. **Run the smoke** alone. If it is before 22:00 on 2026-12-01, wait and run the same command once more. Then wait for
   Root's qualification, checking every five minutes for up to 90 minutes, or end the round with
   `QUALIFICATION_ABSENT`.
3. **Run the rest** from J19 with a new tag, applying the stopped-row procedure, one retry per pre-join timeout and
   recording each focus refusal's holder.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 16. Record every disposition, accepted
   refusal, blocked row and observer receipt.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- Do not edit any other round folder, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
