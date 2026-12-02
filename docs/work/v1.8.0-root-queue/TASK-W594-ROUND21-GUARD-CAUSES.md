# TASK W594: find and correct round 21's generated-guard stops, without starting the game

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w594` that Root created there from the shared commit named in QUEUE row W594 |
| Decision | Root decision R894 (QUEUE row W594), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Sources | Round 21 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w586/round-21/` (read only; it may still be running, so read only finished session folders and the inputs W589's inventory `w589/delivery-inputs.json` lists, and hash every file you read); round 22 under `phase2/authoring-w593/round-22/` with its inventory `w593/delivery-inputs.json` (`dbd103d6be822a50d9ecb70fd8b09e472ddef4372723c5de1d242ff9b9f4b7fc`, read only); the records of [W586](records/W586.md), [W578](records/W578.md), [W571](records/W571.md), [W588](records/W588.md), [W589](records/W589.md) and W591 (branch `codex/v1.8.0-w591`); C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/analysis-w594/`, sealed with its own `SHA256SUMS.txt`, including corrected copies. Tracked: the record `docs/work/v1.8.0-root-queue/records/W594.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **23:00** local time on 2026-12-02 |

## Why

Round 21 stopped J14, I06 and I08 in their first sessions on guards the preparation generated or authored:

- **F-W591-01:** `w481-loaded-15184cc5ce288833` in `j14-w586-s0` and `w481-loaded-9b9b764f742bc882` in `i08-w586-s0`
  require `execute in advancedrocketrycommunity:moon if loaded 30 151 30` before the next authored group, after the
  player has returned to the Overworld, so the Moon chunk has unloaded.
- **I06:** `i06-w586-s1-s02-ordinary-generator-placement-g7` requires `30 127 29` in `advancedrocketrycommunity:space`
  to be air (`W578_GENERATOR_SUPPORT_EMPTY`), and it is not.

Round 22 runs next and may contain the same generated guard shape.

## What to do

1. **Find each cause** from the generator that writes the `w481-loaded-*` guards, the session's earlier groups, the
   saved-copy chain (`world_from`), the world fixture and C6's chunk and dimension code; and, for I06, what occupies
   `30 127 29` at that moment and why. State each cause as proven, likely or unknown, and whether it lies in the inputs,
   the generator or C6. A C6 defect is a finding, never something to work around.
2. **Round 22 risk, first:** list every guard in round 22's inputs with the same shape (a loaded check for a dimension
   the player has left, or the I06 support-empty pattern), with its session and position in the order. Report this list
   in the record's first section, so that Root can act before round 22 runs.
3. **Correct** where the cause is in the inputs or the generator: the corrected guard must still check what the next
   group actually needs, read only, with the same attempts, interval and timeout. Never remove a guard without
   replacing what it protected, and never change a pose, hand, wait or assertion. Write corrected copies of round 21's
   affected J14, I06 and I08 inputs, and of any affected round 22 inputs, in `analysis-w594/corrected/`, with every
   before and after hash, and check them with W556's command checker. Change neither round.
4. **Record:** each cause with its evidence, the round 22 risk list, each correction, the commands you ran and
   `python -B scripts/validate_repository.py` with `Summary:` showing `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Run Python at idle priority, because round 21 runs on this machine during your task. Never touch its worker or the
  heavy-JVM lock.
- Never write inside any round folder, the authoring folders, the planning folder or the judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
