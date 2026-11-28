# TASK W514: judge round 08's pending visual steps and J18 step 8 of round 09's first night

Root: Claude. Date: 2026-11-29. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w514`, branch `codex/v1.8.0-w514` from the shared branch |
| Decision | Root decision R745 (QUEUE row W514), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Method | Exactly the verdicts and the "How to judge" steps of [TASK W482](TASK-W482-PHASE2-VISUAL-JUDGMENT.md) |
| Sources | [W508](records/W508.md), [W513](records/W513.md), the checklists `records/CAMPAIGN-CHECKLISTS-*.md`, and [W482](records/W482.md), [W485](records/W485.md), [W490](records/W490.md) and [W505](records/W505.md) for earlier verdicts. Round 08 is `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w500/round-08/`, sealed by its `SHA256SUMS.txt`. Round 09's first night is in `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w512/round-09/`, fixed by `w513/night-SHA256SUMS.txt`. Neither may change |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/judgment-r08/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W514.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **11:00** local time |

## Why

Round 08's night and round 09's first night captured native F2 frames on the real GPU for steps whose visual oracle
a machine cannot judge. The Codex sessions that captured them left them P_PENDING. You did not capture them, so your
reading is independent of those sessions. Root decides the step results from your verdicts (R745).

## Which steps

- In `round-08/w508/per-step-results.json`, every step whose result is `P_PENDING`. There should be 23: C06 steps 1
  to 7, E06 steps 13 to 15, I08 steps 4 and 5, D03 steps 1, 2 and 5, and D06 steps 1 to 8. Frames are indexed by
  that file's review media, with HTML row indexes and PNG pages in `w508/sheets/`.
- In `round-09/w513/step-summary.json`, J18 step 8, its only `P_PENDING` step. Frames are in its session evidence,
  with contact sheets in `w513/contact-sheets/`.

If your count differs from 24, stop and report the difference.

## How to judge

Follow steps 1 to 7 of TASK W482's "How to judge". In addition:
- For each step that has an earlier verdict in W482, W485, W490 or W505, say whether these frames change it, and why.
- Round 08 reran D06 after an operator correction (`w508/FINDINGS.md`). Judge only the frames of the attempt that
  `per-step-results.json` cites for each step, never frames of a failed earlier attempt.
- C06's fullscreen cells ran at 2560 by 1440 with the pointer captured. Judge what the frames show; do not judge the
  pointer instrument itself.
- Do not judge I04's or J19's partial frames from round 09; they are not P_PENDING.

## Outputs

- `judgment-r08/visual-judgments.json`, with the fields TASK W482 lists, written row by row as you go so that a long
  session can resume from it.
- `judgment-r08/visual-defects.json`.
- A check that every cited frame's SHA-256 matches the file on disk.
- `judgment-r08/SHA256SUMS.txt` over these files, with LF line ends.
- The record:
  - the method;
  - the counts per row and verdict;
  - every VISUAL_FAIL and STILL_PENDING step, with its reason and frames;
  - every changed earlier verdict;
  - the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Read the rounds only. Never write inside rounds 01 to 09, the authoring folders or the earlier judgment packages.
- Do not start any Minecraft client, server, Gradle task or other JVM. Never close, change or block a program you
  did not start.
- Your verdicts are proposals. Do not mark any step, row or Gate as passed anywhere.
- Run Python only as `python -B <script file>`. Never pipe a heredoc into `python -`, and leave no process running
  when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
