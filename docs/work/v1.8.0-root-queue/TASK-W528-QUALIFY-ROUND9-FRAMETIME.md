# TASK W528: qualify round 09's frame-time captures against their steps' oracles

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w514`, branch `codex/v1.8.0-w528` from the shared branch |
| Decision | Root decision R764 (QUEUE row W528), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Budgets | Section 8 of [docs/17](../../17-V1PLUS-QUALITY-BUDGETS.md): the judgment is a same-machine baseline comparison plus unacceptable spikes plus correctness, never an absolute FPS floor; it records average FPS, 1% low, the first stall, client memory and structure caches, and cache release after a resource reload and after a dimension change |
| Sources | [W516](records/W516.md), [W491](records/W491.md), [W503](records/W503.md), [W498](records/W498.md), [W501](records/W501.md) and [W526](records/W526.md); the checklists `records/CAMPAIGN-CHECKLISTS-*.md`; round 09 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w512/round-09/`, sealed by its `SHA256SUMS.txt`, above all `w516/frametime-index.json`, `w516/step-summary.json`, `step-results/`, `tools/rows/`, each session's `evidence/frametime/` and `evidence/video/`, and `w516/FINDINGS.md` |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/analysis-r09-frametime/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W528.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **10:00** local time |

## Why

Round 09 recorded 40 complete ten-minute PresentMon captures with paired Vanilla and Forge baselines, but every step
they serve stays NOT_RUN: the step results say the captures are integrated while "the original compound workload,
memory/cache, native judgment and baseline comparison obligations remain unqualified". No one has yet said what each
of those obligations means for each step, which of them round 09's evidence already meets, and what round 10 must
add. You did not capture or analyse these sessions, so your reading is independent of the Codex sessions that did.
Root decides the step results from your proposals (R764).

## Which steps

Every step whose round-09 reason in `step-results/*.json` begins "Authoring incomplete: W491 captures are
integrated". There should be eleven: A12 steps 1, 2, 3, 4 and 8; E06 step 18; H06 step 4; I09 steps 1, 2, 6 and 7. If
your count differs, stop and report the difference. Read each step's `original` text in `tools/rows/<row>.json`.

## What to do

1. **Verify.** Check `round-09/SHA256SUMS.txt` (SHA-256
   `59d81e76a818bf2ae465c3fca0969670fa818c093ef6a66a9226b393798f0e8a`) for every member you read.
2. **Method.** For each step, split its oracle into its obligations (workload, metrics, memory or cache, first stall,
   baseline comparison, correctness). Define each obligation as a check on recorded evidence: which capture, which
   paired baseline, which statistic computed how from the raw `presentmon.csv`, and what counts as an unacceptable
   spike or first stall. Ground every definition in the step text and docs/17 section 8; never invent an absolute FPS
   limit. Write it as `analysis-r09-frametime/METHOD.md`.
3. **Metrics.** With your own script, recompute from each complete raw capture the frame count, duration, average
   FPS, 1% low, percentiles, the longest frame, every frame above your stall threshold with its time, and the first
   stall, and compare them with the session's own `analysis.json`; say where they differ. Pair each candidate with
   the baselines its plan names. Do not use incomplete or cancelled spans as measurements.
4. **Correctness.** Where a step also asks for correct models, textures, orientation, block counts, seats or
   passenger positions, judge the session's native frames with the verdicts and steps of
   [TASK W482](TASK-W482-PHASE2-VISUAL-JUDGMENT.md), citing each frame's SHA-256.
5. **Proposal per step:** PASS, FAIL, STILL_PENDING (evidence exists but an obligation is not yet recorded) or
   NOT_RUN (the workload was not captured), with every obligation's status and the evidence it rests on.
6. **Round 10.** List what round 10 must record to settle each obligation that round 09 cannot, for example a client
   memory or cache observer, a reload or dimension-change release check, or a first-stall marker. Say for each whether
   it needs a product change (it must not: `src/` is frozen at C6), a harness change or only a scene change.

## Outputs

- `analysis-r09-frametime/METHOD.md`, `metrics.json` (one entry per capture with its raw file's SHA-256),
  `pairs.json`, `proposals.json` and `round10-needs.json`, plus your scripts under `analysis-r09-frametime/tools/`.
- `analysis-r09-frametime/SHA256SUMS.txt` over these files, with LF line ends.
- The record: the method in short; the counts per proposal; every FAIL and STILL_PENDING with its reason; every
  difference from the sessions' own analyses; the round 10 list; the result of
  `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Read the rounds only. Never write inside rounds 01 to 09, the authoring folders or the judgment packages.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Never close, change or block a
  program you did not start.
- Your proposals are proposals. Do not mark any step, row or Gate as passed anywhere.
- Run Python only as `python -B <script file>`. Never pipe a heredoc into `python -`, and leave no process running
  when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
