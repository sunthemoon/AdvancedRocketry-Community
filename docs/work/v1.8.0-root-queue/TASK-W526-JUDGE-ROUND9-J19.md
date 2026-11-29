# TASK W526: judge J19 step 1 of round 09's second night

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w514`, branch `codex/v1.8.0-w526` from the shared branch |
| Decision | Root decision R761 (QUEUE row W526), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Method | Exactly the verdicts and the "How to judge" steps of [TASK W482](TASK-W482-PHASE2-VISUAL-JUDGMENT.md) |
| Sources | [W516](records/W516.md), the checklists `records/CAMPAIGN-CHECKLISTS-*.md`, and [W514](records/W514.md) for the latest earlier judgment. Round 09 is `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w512/round-09/`, sealed by its `SHA256SUMS.txt`. It may not change |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/judgment-r09/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W526.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **10:00** local time |

## Why

Round 09's second night captured native F2 frames on the real GPU for J19 step 1, whose visual oracle a machine
cannot judge. The Codex session that captured them left the step P_PENDING. You did not capture them, so your
reading is independent of that session. Root decides the step result from your verdict (R761).

## Which step

In `round-09/w516/step-summary.json`, J19 step 1 is the only `P_PENDING` step. Its oracle is in
`round-09/tools/rows/J19.json`. Its frames are listed in `round-09/step-results/J19.json` under `review_media`,
review id `J19-1`. Every frame has a sidecar of three server readbacks beside it, indexed with hashes in
`round-09/w516/j19-readback-index.json`; contact sheets are in `round-09/w516/contact-sheets/`. The frames come
from the whole-row connection retry, sessions `j19-w515-s0-c1` to `j19-w515-s5-c1` (two languages at three GUI
scales). If you find a different count of `P_PENDING` steps, or the index does not list 96 frames, stop and report
the difference.

## How to judge

Follow steps 1 to 7 of TASK W482's "How to judge". In addition:
- Compare what each frame shows (status, phase, progress, FE, owner, selection and the missing-cell diagnostic) with
  that frame's readback sidecar, and say where they agree or differ. A value that the screen does not show is not a
  match.
- Judge every cell: a step whose oracle needs both languages and all three scales is VISUAL_PASS only if every cell
  shows it; a missing or unreadable cell makes it STILL_PENDING.
- Judge only frames of the `-c1` retry sessions. Never judge frames of the failed first attempt `j19-w515-s0` or of
  round 09's first night.
- Say whether these frames change W514's or an earlier verdict on any J19 step, and why.

## Outputs

- `judgment-r09/visual-judgments.json`, with the fields TASK W482 lists.
- `judgment-r09/visual-defects.json`.
- A check that every cited frame's and sidecar's SHA-256 matches the file on disk and the index.
- `judgment-r09/SHA256SUMS.txt` over these files, with LF line ends.
- The record:
  - the method;
  - the verdict, its reason and the frames it cites;
  - every readback that disagrees with its frame;
  - every visual defect you saw;
  - any changed earlier verdict;
  - the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Read the rounds only. Never write inside rounds 01 to 09, the authoring folders or the earlier judgment packages.
- Do not start any Minecraft client, server, Gradle task or other JVM. Never close, change or block a program you
  did not start.
- Your verdict is a proposal. Do not mark any step, row or Gate as passed anywhere.
- Run Python only as `python -B <script file>`. Never pipe a heredoc into `python -`, and leave no process running
  when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
