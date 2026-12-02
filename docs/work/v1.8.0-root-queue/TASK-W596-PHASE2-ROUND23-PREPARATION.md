# TASK W596: prepare round 23 to rerun J14, I06 and I08 with W594's corrections, without starting the game

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w596` that Root created there from the shared commit named in QUEUE row W596. It contains W590's client fix. Bind round 23's tools to this path |
| Decision | Root decision R899 (QUEUE row W596), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W593](TASK-W593-PHASE2-ROUND22-PREPARATION.md) applies, except where this task changes it. Run at idle priority and open no window: round 22 runs on this machine during your task |
| Sources | Round 21, sealed under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w586/round-21/` (`SHA256SUMS.txt` SHA-256 `8ab288903dd8566341e7dbd694135da93bcbe49dd6f68025b6a012276f51ecd4`): its inputs only, never its session folders, at their sealed bytes, which include W591's R884 count change and R886 restorations; `phase2/analysis-w594/` (sealed) with its corrected J14, I06 and I08 copies; the records of [W586](records/W586.md), [W588](records/W588.md), [W589](records/W589.md), W591 (branch `codex/v1.8.0-w591`) and W594 (branch `codex/v1.8.0-w594`) |
| Outputs | Outside Git: round 23 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w596/round-23/`, with your notes in `round-23/w596/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W596.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **01:00** local time on 2026-12-03 |

## What to do

1. **Build round 23 from round 21's sealed inputs**, as W593 built round 22, with fresh labels, the gates bound to
   `round-23/baseline-qualification.json` and the tools bound to this worktree.
2. **Apply W594's corrections** to J14, I06 and I08, recording each before and after hash, and nothing else to
   gameplay inputs. Its moved loaded checks must still run before the group step that needs them.
3. **Order:** the smoke, then J14, I06 and I08, each as a whole row.
4. **Admission and byte pins** exactly as TASK W593 says: the real loader and scheduler accept the whole plan, with
   the negative control; no genuine pair; no compaction or rewrite of any file a pin, inventory or hash check names.
5. **Window:** first start 2026-12-02 12:00; last start 2026-12-16 00:00, exclusive; input deadline 00:13; stop 00:15,
   in every `night_window.py` copy, guard, test and derived count. Before any Java, the run waits for round 22's seal,
   `phase2/authoring-w593/round-22/SHA256SUMS.txt`.
6. **Runbook, checks, inventory and record** as TASK W593 says, with `round-23/w596/OPERATOR-RUNBOOK.md`, every suite
   W586, W588, W589 and W594 ran, the three dry checks and the 256 harness tests, and `w596/delivery-inputs.json`. The
   runbook must give the run worker standing stopped-row authority (R891) and must not ask it to wait for Root.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside any other round folder, the other authoring folders, the planning, analysis or judgment packages.
  Never touch round 22, its worker's processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
