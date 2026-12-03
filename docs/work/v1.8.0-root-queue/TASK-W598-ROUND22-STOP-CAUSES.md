# TASK W598: find and correct the causes of round 22's stops, without starting the game

Root: Claude. Date: 2026-12-03. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w598` that Root created there from the shared commit named in QUEUE row W598 |
| Decision | Root decision R903 (QUEUE row W598), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Method | As [TASK W587](TASK-W587-ROUND20-STOP-CAUSES.md) and [TASK W594](TASK-W594-ROUND21-GUARD-CAUSES.md): each cause proven, likely or unknown, in the inputs, the generator or C6; a C6 defect is a finding, never worked around |
| Sources | Round 22, sealed under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w593/round-22/` (`SHA256SUMS.txt` SHA-256 `dbf9e28085d65b4284cb7903ff01fb839fc8e91bed0bc540f41c4b9deb2285ac`), with W595's record (branch `codex/v1.8.0-w595`) and its `w595/step-dispositions.json` and row dispositions; the records of [W587](records/W587.md), [W588](records/W588.md), [W589](records/W589.md), [W593](records/W593.md) and [W594](records/W594.md); round 23's inputs under `phase2/authoring-w596/round-23/` (read only; round 23 runs during your task); C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/analysis-w598/`, sealed with its own `SHA256SUMS.txt`, including corrected copies. Tracked: the record `docs/work/v1.8.0-root-queue/records/W598.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **16:00** local time on 2026-12-03 |

## Why

Round 22 completed A13, I04, A12's baselines, I09 and A12's flights, and stopped five rows later than round 20 did:

- **B06:** `b06-w593-s0-s07-return-leave` stopped on W587's guard `W587_ROCKET_AT_RETURN_SITE`: the rocket did not land
  at the assumed return site `10.5 151 50.5`. Find where it actually landed and why.
- **A02:** `a02-w593-s0-s08-s08-room-8` failed its target readback: Moon `34 152 36` was air.
- **E01:** `e01-w593-s0-s06-earth-mars-confirm` never saw the rocket's `flight_data.state` reach `COUNTDOWN` in eight
  attempts, and the scorer marked E01 step 4 FAIL with `Reply does not contain the declared field`. Decide for each
  whether it is an input or timing artifact or a C6 launch defect.
- **G06** and **I07:** read their stops from W595's dispositions and find their causes too.

## What to do

1. **Verify** every round 22 file you use against its seal.
2. **Find each cause** from the requests, results, logs, frames, observer receipts and C6's code, comparing with
   passing requests of the same shape. State each as proven, likely or unknown, and where it lies.
3. **Correct** causes in the inputs or a generator with corrected copies in `analysis-w598/corrected/`, keeping every
   guard, assertion, attempt count and timeout, with every before and after hash, checked with W556's command checker.
   A C6 defect becomes a finding with its evidence.
4. **List** every request in round 23's inputs that would meet the same causes. Change neither round.
5. **Record:** each cause with its evidence, each correction, each finding, the requests at risk, the commands you ran
   and `python -B scripts/validate_repository.py` with `Summary:` showing `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Run Python at idle priority, because round 23 runs on this machine during your task. Never touch its worker or the
  heavy-JVM lock.
- Never write inside any round folder, the authoring folders, the planning folder or the judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
