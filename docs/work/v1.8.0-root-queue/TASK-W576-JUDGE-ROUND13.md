# TASK W576: judge the P_PENDING steps of round 13

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w514`, branch `codex/v1.8.0-w576` that Root created from the shared branch |
| Decision | Root decision R843 (QUEUE row W576), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Method | Exactly the verdicts and the "How to judge" steps of [TASK W482](TASK-W482-PHASE2-VISUAL-JUDGMENT.md), with the additions of [TASK W526](TASK-W526-JUDGE-ROUND9-J19.md) and [TASK W564](TASK-W564-JUDGE-ROUNDS11-14.md) |
| Sources | The checklists `records/CAMPAIGN-CHECKLISTS-*.md`; [W543](records/W543.md) and sealed round 13 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w542/round-13/`, with its effective record `w543/effective-step-results.json`; [W573](records/W573.md) for the causes of round 13's stops; the latest earlier judgments of these rows ([W564](records/W564.md), [W514](records/W514.md) and earlier) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/judgment-r13/`, sealed with its own `SHA256SUMS.txt`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W576.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **17:30** local time on 2026-12-01 |

## Why

Round 13 captured native frames for 18 steps whose visual oracles a machine cannot judge (P_PENDING):
- C04: 6 steps;
- I04: 1 step;
- A02: 10 steps;
- E01: 1 step.

You did not capture them, so your reading is independent. Root decides each step from your verdict (R843).

## How to judge

1. **Verify** the seal and every frame and readback you use against it. If the P_PENDING list differs from the counts
   above, stop and report the difference.
2. **For each step,** read its oracle in round 13's row descriptor and its frames and readbacks in the round's step
   results. Follow TASK W482's steps 1 to 7.
   - Compare what each frame shows with its readbacks, and say where they agree or differ. A value the screen does not
     show is not a match.
   - Judge every cell the oracle needs; a missing or unreadable cell makes the step STILL_PENDING.
   - A step whose frames come from a session that later stopped is judged only on the frames it actually has. Never
     assume a missing action.
3. **Say** whether your verdicts change any earlier verdict on these steps, and why.

## Outputs

- `judgment-r13/visual-judgments.json`, with the fields TASK W482 lists, one entry per step.
- `judgment-r13/SHA256SUMS.txt` over your outputs.
- The record:
  - each verdict with the frames and readbacks it rests on;
  - every disagreement;
  - the commands you ran;
  - the `Summary:` line of `python -B scripts/validate_repository.py`, which must show `0 failed`.

## Rules

- Read only. Never write inside a round folder or another judgment or analysis package. Start no game, server or JVM.
- Never close, change or block a program you did not start. A native round runs on this machine now, so keep your
  commands light.
- Run Python only as `python -B <script file>`. Never pipe a heredoc into `python -`, and leave no process running when
  you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
