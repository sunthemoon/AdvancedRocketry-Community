# TASK W543: run round 13 from 07:00 on 2026-12-01 from W542's inputs

Root: Claude. Date: 2026-11-30, last updated 2026-12-01 for W565's earlier start (R820). Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w505`, on the new branch `codex/v1.8.0-w543` that Root created there from W565's commit `b1eed0980`, which contains W537's focus wait. Round 13's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W543-PHASE2-ROUND13-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decisions R782, R783, R786, R789, R792, R793, R802, R806, R807, R816 and R820 (QUEUE rows W542 to W545, W547, W549, W554, W557, W558 and W565), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W540](TASK-W540-PHASE2-ROUND12-RUN.md) applies, except where this task changes it |
| Sources | W542's, W545's, W549's, W554's, W557's, W558's and W565's records on your branch, [W544](records/W544.md), [W535](records/W535.md), [W533](records/W533.md) and round 13 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w542/round-13/`, identified by `w565/delivery-inputs.json` (SHA-256 `0f3747374d63332f2d296356070ddebef9920544e10d023d5273802dabe225a3`); read `w542/OPERATOR-RUNBOOK.md`, `w549/OPERATOR-RUNBOOK.md` and the notes in `w545/`, `w549/`, `w554/`, `w557/`, `w558/` and `w565/` before starting |
| Outputs | Outside Git: the round's evidence in `round-13/`, with your notes in `round-13/w543/`, sealed at the end with `round-13/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W543.md` |
| Window | Segments start from **07:00 on 2026-12-01** and not at or after 22:00 on 2026-12-02. The input deadline is 22:13 on 2026-12-02; stop everything by 22:15 |

## What is different from W540

- **The package is W542's with W545's A02.** C04's continuous video, and A02's four 90-second flight spans, continue
  into consecutive part files below the unchanged 45 MiB bound, with a manifest that the checker verifies at every
  join. Rerunning the dry checks regenerates their diagnostics, and those are the only expected differences. Change
  nothing before the first segment.
- **Rounds 14 and 15 are sealed.** Before any Java, still check that no Java runs and that
  `D:/GitHub/ARCE-Task-Evidence/locks/heavy-jvm` is absent. Check every minute for up to 30 minutes, then stop and
  report. Never touch another round.
- **Rocket screens.** W566 found that 3 of 161 requests that right-click a rocket and wait for its screen failed, with
  causes unknown. Fourteen A02 and E01 requests have that shape. If one fails, handle it like any other failure under
  R713 and the continue rule. Never change a pose, hand, wait or guard to get past it.
- **The order (R782, R786, R792).** The order is projected at 944 minutes:
  - the baseline smoke, Vanilla then empty Forge;
  - C04 as a whole row, with the parted video;
  - I04 as a whole row, with its four cells, both same-copy restarts and W509's after-reload recaptures;
  - A02 as a whole row, W544's continuous core flow;
  - E01 as a whole row, W547's research and Mars-Venus route.

  C04 step 1 stays FAIL. A02 steps 20 and 21 stay NOT_RUN: their partial requests may run but are never scored as the
  station oracles. Do not reorder, skip or shorten segments.
- **Videos.** If a part or the whole capture fails a check, stop as W535 did. Never raise a bound or drop frames.

## What to do

1. **Before Java:**
   - Verify every file of `round-13/` against `w565/delivery-inputs.json` with a script of your own.
   - Check the JAR hash and the fixture seals with the runbook's preflight, check that free space is above 10 GB on C
     and on D, then wait for the machine as above.
   - Run W565's prescribed checks: the dry validator (exit 2, structural PASS, with the round's command check rejecting
     zero commands), the 3,179 tests W565 lists, the three dry checks and the 246 harness tests. W565 got exactly
     these results.
   - Round 13 may cross midnight. W558's correction lets the post-capture identity check use the pinned client's console
     and debug logs when Forge has rolled `latest.log`, with every identity check kept (R807).
2. **Run the smoke** alone. If it is before 07:00, wait and run the same command once more. Then wait for Root's
   qualification, checking every five minutes for up to 90 minutes, or end the round with `QUALIFICATION_ABSENT`.
3. **Run the rest** from C04 with a new tag, with R713's cap, one retry per pre-join timeout and focus refusals
   recorded with their holder. Round 13 has the continue rule (R787, R793) with round 15's provable snapshot-refusal
   exception (R796, R802). Follow it exactly as TASK W553 describes, with dispositions in `w554/row-dispositions/`:
   - apply R713's cap first, with any `require` test using the real matcher;
   - only when the row's corrections are spent, write its disposition file bound to every stopped summary hash;
   - then resume at the next queue position.

   The runner accepts the single `Temporary cleanup: RuntimeError` only with its `restart-snapshot-refused` event, the
   refused copy removed, no Java and the lock released. Its own checks decide whether the round continues.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 13.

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
