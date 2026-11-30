# TASK W564: judge the P_PENDING steps of rounds 11 and 14

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w514`, branch `codex/v1.8.0-w564` that Root created from the shared branch |
| Decision | Root decision R814 (QUEUE row W564), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Method | Exactly the verdicts and the "How to judge" steps of [TASK W482](TASK-W482-PHASE2-VISUAL-JUDGMENT.md), with the additions of [TASK W526](TASK-W526-JUDGE-ROUND9-J19.md) |
| Sources | The checklists `records/CAMPAIGN-CHECKLISTS-*.md`; [W535](records/W535.md) and round 11 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w533/round-11/`, sealed by its `SHA256SUMS.txt`; [W548](records/W548.md) and round 14 under `phase2/authoring-w546/round-14/`, sealed by its `SHA256SUMS.txt`; the latest earlier judgments of these rows ([W526](records/W526.md), [W514](records/W514.md) and earlier) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/judgment-r11-r14/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W564.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **12:00** local time on 2026-12-01 |

## Why

Codex sessions captured these steps on the real GPU and left them P_PENDING:
- **Round 11:** A14 steps 1, 3 and 5, and C04 steps 2 and 3 (`round-11/w535/step-results.json`).
- **Round 14:** D04 steps 1 to 3 and 5 to 9 (`round-14/w548/step-summary.json`). D04 step 4 is already PASS.

You did not capture them, so your reading is independent. Root decides each step from your verdict (R814).

## How to judge

1. **Verify** both seals and every frame and readback you use against them. If a P_PENDING list differs from the one
   above, stop and report the difference.
2. **For each step,** read its oracle in the round's row descriptor and its frames and sidecar readbacks in the round's
   step results. Follow TASK W482's steps 1 to 7.
   - Compare what each frame shows with its readbacks, and say where they agree or differ. A value the screen does not
     show is not a match.
   - Judge every cell the oracle needs; a missing or unreadable cell makes the step STILL_PENDING.
3. **D04.** Steps 7 and 8 compare server state across two restarts. Root runs W534's bounded comparator
   `compare_readbacks.py` on those readbacks, so judge the frames and the readbacks you can read, and say what the
   comparator must confirm.
4. **Say** whether your verdicts change any earlier verdict on these steps, and why.

## Outputs

- `judgment-r11-r14/visual-judgments.json`, with the fields TASK W482 lists, one entry per step.
- `judgment-r11-r14/SHA256SUMS.txt` over your outputs.
- The record: each verdict with the frames and readbacks it rests on, every disagreement, the commands you ran and
  `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Read only. Never write inside a round folder or another judgment package. Start no game, server or JVM.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>`. Never pipe a heredoc into `python -`, and leave no process running when
  you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
