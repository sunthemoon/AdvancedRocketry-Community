# TASK W581: complete I07 steps 8 and 9 and G06 step 5, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w512`, on the new branch `codex/v1.8.0-w581` that Root created there from the shared commit named in QUEUE row W581 |
| Decision | Root decision R852 (QUEUE row W581), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W578](TASK-W578-I06-I08-COMPLETION.md) applies |
| Sources | [W559](records/W559.md) and `phase2/authoring-w559/` (I07); [W550](records/W550.md) and `phase2/authoring-w550/` (G06); round 18's inputs under `phase2/authoring-w575/round-18/` through `w575/delivery-inputs.json` (SHA-256 `e20af8145df159a922e0d80cd3f1f653e931569fef6e5428eded63d59f5b1c05`, read only); the I07 and G06 step texts in `records/CAMPAIGN-CHECKLISTS-*.md`; C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w581/`, with rows, scenarios, requests, tests and an `INTEGRATION.md` for a later round. Tracked: the record `docs/work/v1.8.0-root-queue/records/W581.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **06:00** local time on 2026-12-02 |

## Why

I07 steps 8 and 9 (lighting) and G06 step 5 (ordinary expiry) are still unauthored. Their other open steps need a
second client (I07 step 5, G06 step 7) or a typed export projection Root has not scoped (G06 steps 2 and 4).

## What to do

1. **I07 steps 8 and 9:** read C6 for the lighting the steps name and author ordinary contexts that show it, with source
   lines, readbacks and every cell the step texts require.
2. **G06 step 5:** author the ordinary expiry of an AVAILABLE asteroid instance. W550 found the default TTL of 168,000
   running ticks, with pruning 1,200 ticks later. Sample it in ordinary running time, splitting sessions within the
   unchanged session limit. Use no debug clock, NBT edit or invented status.
3. **G06 steps 2 and 4:** do not author them. Write a short proposal in `authoring-w581/` for the smallest read-only
   projection that would link the selected instance's UUID and yield, with its C6 source lines.
4. **Check** at idle priority, because a native round runs on this machine:
   - the dry validator on the new rows, including round 18's target lint;
   - round 18's operator tests against your own copy;
   - your tests;
   - W556's checker.
   Then **inventory** `authoring-w581/delivery-inputs.json`, keep the package below 100 MiB, and remove your own
   temporary copies; if a removal is refused, record it.
5. **Record:**
   - each context with its source lines;
   - the expiry plan with its timing;
   - the proposal;
   - any finding;
   - the estimate;
   - the commands you ran;
   - `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Open no window and capture no
  screen. Make no change under `src/`, `scripts/campaign_client/` or `scripts/campaign_observe/`.
- Never write inside any round folder, the other authoring folders, the planning, analysis or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
