# TASK W592: judge the P_PENDING steps of round 20

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w512`, branch `codex/v1.8.0-w592` that Root created from the shared commit named in QUEUE row W592 |
| Decision | Root decision R888 (QUEUE row W592), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Method | Exactly the verdicts and the "How to judge" steps of [TASK W482](TASK-W482-PHASE2-VISUAL-JUDGMENT.md), with the additions of [TASK W526](TASK-W526-JUDGE-ROUND9-J19.md), [TASK W564](TASK-W564-JUDGE-ROUNDS11-14.md) and [TASK W576](TASK-W576-JUDGE-ROUND13.md) |
| Sources | The checklists `records/CAMPAIGN-CHECKLISTS-*.md`; [W585](records/W585.md) and sealed round 20 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w584/round-20/`, with its per-step results `w585/per-step-results.json`, review media `w585/review-media.json` and contact sheets `w585/contact-sheets.json`; [W587](records/W587.md) and [W588](records/W588.md) for the causes of round 20's stops; the latest earlier judgments of these rows ([W576](records/W576.md), [W564](records/W564.md) and earlier) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/judgment-r20/`, sealed with its own `SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W592.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **19:00** local time on 2026-12-02 |

## Why

Round 20 captured native frames for eight steps whose visual oracles a machine cannot judge (P_PENDING): A02 step 1,
E01 steps 1 and 3, G06 step 1, and I04 steps 1, 3, 4 and 5. You did not capture them, so your reading is independent.
Root decides each step from your verdict (R888).

## How to judge

Follow TASK W576's "How to judge" steps 1 to 3 for round 20, with its seal `SHA256SUMS.txt` (manifest SHA-256
`b0923b3408ff400a04a68827721a6b4c4dc8a5fc62fa326340107ab5a0bb4cd4`). If the P_PENDING list differs from the eight steps
above, stop and report the difference. A02's, E01's and G06's first sessions stopped later (W587, W588): judge each
step only on the frames it actually has.

## Outputs

- `judgment-r20/visual-judgments.json`, with the fields TASK W482 lists, one entry per step.
- `judgment-r20/SHA256SUMS.txt` over your outputs.
- The record:
  - each verdict with the frames and readbacks it rests on;
  - every disagreement with an earlier verdict;
  - the commands you ran;
  - the `Summary:` line of `python -B scripts/validate_repository.py`, which must show `0 failed`.

## Rules

- Read only. Never write inside a round folder or another judgment or analysis package. Start no game, server or JVM.
- Never close, change or block a program you did not start. Round 21 runs on this machine now, so keep your commands
  light and never touch its worker or processes.
- Run Python only as `python -B <script file>`. Never pipe a heredoc into `python -`, and leave no process running when
  you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
