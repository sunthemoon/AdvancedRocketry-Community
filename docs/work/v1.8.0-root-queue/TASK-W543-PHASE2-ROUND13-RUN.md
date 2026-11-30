# TASK W543: run round 13 from 22:00 on 2026-12-01 from W542's inputs

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w505`, on the new branch `codex/v1.8.0-w543` that Root creates there from W542's commit `0a60578c0`, which contains W537's focus wait. Round 13's tools are bound to this path; do not rebind them |
| Branch note | Read this task at its absolute path `D:/GitHub/AdvancedRocketry-Community/docs/work/v1.8.0-root-queue/TASK-W543-PHASE2-ROUND13-RUN.md`. In your record, link only to files that exist on your branch, and name this task as a code span |
| Decision | Root decisions R782 and R783 (QUEUE rows W542 and W543), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W540](TASK-W540-PHASE2-ROUND12-RUN.md) applies, except where this task changes it |
| Sources | W542's record on your branch, [W535](records/W535.md), [W533](records/W533.md) and round 13 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w542/round-13/`, identified by `w542/delivery-inputs.json` (SHA-256 `734e57d824e05e65c750737a4f3732cf078aef4c7280a765af894b88626990b3`); read `w542/OPERATOR-RUNBOOK.md` before starting |
| Outputs | Outside Git: the round's evidence in `round-13/`, with your notes in `round-13/w543/`, sealed at the end with `round-13/SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W543.md` |
| Window | Segments start from **22:00 on 2026-12-01** and not at or after 22:00 on 2026-12-02. The input deadline is 22:13; stop everything by 22:15 |

## What is different from W540

- **The package is W542's.** C04's continuous video now continues into consecutive part files below the unchanged
  45 MiB bound, with a manifest that the checker verifies at every join. Rerunning the dry checks regenerates their
  diagnostics, and those are the only expected differences. Change nothing before the first segment.
- **Round 12 runs before you.** W540 runs round 12 on this machine until about 20:03 on 2026-12-01 and then seals
  it. Before any Java, wait until no Java runs and `D:/GitHub/ARCE-Task-Evidence/locks/heavy-jvm` is absent. Check
  every minute for up to 180 minutes, then stop and report. Never touch round 12, W540's files or its processes.
- **The order (R782).** The order has three segments, projected at 224 minutes:
  - the baseline smoke, Vanilla then empty Forge;
  - C04 as a whole row, with the parted video;
  - I04 as a whole row, with its four cells, both same-copy restarts and W509's after-reload recaptures.

  C04 step 1 stays FAIL. Do not reorder, skip or shorten segments.
- **Videos.** If a part or the whole capture fails a check, stop as W535 did. Never raise a bound or drop frames.

## What to do

1. **Before Java:**
   - Verify every file of `round-13/` against `w542/delivery-inputs.json` with a script of your own.
   - Check the JAR hash and the fixture seals with the runbook's preflight, check that free space is above 10 GB on C
     and on D, then wait for the machine as above.
   - Run W542's prescribed checks: the dry validator (exit 2, structural PASS), the 364 operator tests, its 16 new and
     32 regression tests, the three dry checks and the 246 harness tests. W542 got exactly these results.
2. **Run the smoke** alone. If it is before 22:00, wait and run the same command once more. Then wait for Root's
   qualification, checking every five minutes for up to 90 minutes, or end the round with `QUALIFICATION_ABSENT`.
3. **Run the rest** from C04 with a new tag, with R713's cap, one retry per pre-join timeout and focus refusals
   recorded with their holder.
4. **Score, collect, record and seal** as TASK W540 steps 4 to 6 say, for round 13.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`. No owner
  account, launcher profile or credential. No production admission switch. Never close, change or block a program you
  did not start.
- Never create `baseline-qualification.json`; only Root writes it.
- Do not edit rounds 01 to 12, the other authoring folders or the planning, analysis and judgment packages.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
