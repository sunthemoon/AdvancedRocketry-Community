# TASK W548: run round 14 from 20:45 on 2026-11-30 from W546's inputs

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w548` that Root created there from W546's commit `7a7219836`, which contains W537's focus wait. Round 14's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W548-PHASE2-ROUND14-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decisions R787 and R791 (QUEUE rows W546 and W548), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W540](TASK-W540-PHASE2-ROUND12-RUN.md) applies, except where this task changes it |
| Sources | W546's record on your branch, [W540](records/W540.md), [W534](records/W534.md), [W536](records/W536.md) and round 14 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w546/round-14/`, identified by `w546/delivery-inputs.json` (SHA-256 `f4a33828002b17588170ed0a59d06c813c87cc95d73b70fbcb42d4c62b492e20`); read W546's runbook and notes in `w546/` before starting |
| Outputs | Outside Git: the round's evidence in `round-14/`, with your notes in `round-14/w548/`, sealed at the end with `round-14/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W548.md` |
| Window | Segments start from **20:45 on 2026-11-30** and not at or after 21:30 on 2026-12-01. The input deadline is 21:43; stop everything by 21:45 |

## What is different from W540

- **The package is W546's.** D04's and B06's enabled-pack readbacks now match vanilla's real reply, `There are N data
  pack(s) enabled: ...`, as the literal ` enabled:`. All 2,284 imported readbacks were audited. Rerunning the dry
  checks regenerates their diagnostics, and those are the only expected differences. Change nothing before the first
  segment.
- **Round 12 is sealed.** Never touch it. Before any Java, check that no Java runs and that
  `D:/GitHub/ARCE-Task-Evidence/locks/heavy-jvm` is absent. If either is held, check every minute for up to 30
  minutes, then stop and report.
- **The order (R787).** Smoke, D04, D06, A13 and B06, then A12 and I09 as whole rows. 41 segments, projected at 1,533
  minutes against 1,485. The last two I09 JEI segments may stay NOT_RUN. Do not reorder, skip or shorten segments.
- **A stopped row no longer has to end the round (R787).** W546's runner still stops at the first failure. When a
  row stops:
  1. Apply TASK W488 step 3 with R713's cap first: one fresh rerun per distinct operator fault, each with its own
     test, and at most two operator corrections per logical row in this round. A test of a `require` must use the
     real matcher of `scripts/campaign_client/` (W540's correction failed because its test did not).
  2. Only when the row's corrections are spent, or no correction is proved, write that row's disposition file exactly
     as W546's runbook describes (`w546/` notes; `row-dispositions/<ROW>.json`), binding every stopped attempt's final
     summary hash.
  3. Then resume the runner from the next queue position.

  The runner itself checks that cleanup finished, that no Java remains and that the lock is released, and it blocks
  dependent rows. A stop in A12 blocks I09 as `BLOCKED_BY_A12`. If the runner refuses to continue, the round ends.
  Never write a disposition for a row that can still be corrected, and never edit a summary or result.
- **Known findings.** A13 step 4 stays incomplete. B06 steps 6 and 8 stay FAIL. Do not judge frames yourself, and do
  not run W534's or W536's comparators; Root runs both on the results.

## What to do

1. **Before Java:**
   - Verify every file of `round-14/` against `w546/delivery-inputs.json` with a script of your own.
   - Check the JAR hash and the fixture seals with the runbook's preflight, check that free space is above 10 GB on C
     and on D, then check the machine as above.
   - Run W546's prescribed checks: the dry validator (exit 2, structural PASS), the 683 tests W546 lists, the three
     dry checks and the 246 harness tests. W546 got exactly these results.
2. **Run the smoke** alone. If it is before 20:45, wait and run the same command once more. Then wait for Root's
   qualification, checking every five minutes for up to 90 minutes, or end the round with `QUALIFICATION_ABSENT`.
3. **Run the rest** from D04 with a new tag, applying the stopped-row procedure above, one retry per pre-join timeout
   and recording each focus refusal's holder.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 14. Also record every disposition file
   you wrote, with its reason, and every row the runner blocked.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- Do not edit rounds 01 to 13, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
