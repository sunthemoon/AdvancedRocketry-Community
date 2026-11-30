# TASK W563: author A02 steps 20 and 21 with a player who owns no station, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w563` that Root created there from the shared commit named in QUEUE row W563 |
| Decision | Root decision R812 (QUEUE row W563), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W559](TASK-W559-I07-MODEL-AUTHORING.md) applies: literal `require` gates tested through the real matcher, W556's command checker rejecting nothing, idle priority, no window and no JVM |
| Sources | [W544](records/W544.md) (findings F-W544-01 and F-W544-02) and its package `phase2/authoring-w544/`; round 13's corrected A02 inputs under `phase2/authoring-w542/round-13/` through `w558/delivery-inputs.json` (read only); the step texts in [CAMPAIGN-CHECKLISTS-A](records/CAMPAIGN-CHECKLISTS-A.md) (A02 steps 20 to 25); C6's source under `src/` (read only), above all the station controller, the deployment kit and the one-station-per-owner rule |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w563/`, with rows, scenarios, requests, tests and an `INTEGRATION.md` for a later round. Tracked: the record `docs/work/v1.8.0-root-queue/records/W563.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **06:30** local time on 2026-12-01 |

## Why

A02 step 20 ("Create a station through the station controls") and step 21 ("Travel to that station") stay NOT_RUN.
C6 creates a station only from a deployment kit and allows one owned station per player, and the K16 fixture already
gives the test player two stations (F-W544-01, F-W544-02).

## What to do

1. **Read C6** for the deployment kit's recipe and use, the station controller, the ownership limit and travel to an
   owned station, with files and lines.
2. **Choose an ordinary setting** in which the acting player owns no station, and justify it with source lines. For
   example, a fresh world in which the kit is crafted by its ordinary recipe and the travel uses an ordinarily
   assembled and fuelled rocket, or another offline player in a K16 copy, if no fixture ownership depends on the
   actor. Never edit fixture NBT, use a debug command or grant a mod item. Vanilla supplies may be given as
   explicit scene preparation.
3. **Author steps 20 and 21** as a continuous sub-chain, with readbacks of one owned station with a stable identity,
   then an authorized landing in the correct station environment. State how it joins A02's row (W544's steps 22 to 25
   keep their own sessions).
4. **Check** at idle priority (dry validator on the new rows, round 11's operator tests against your own copy, your
   tests, W556's checker) and **inventory** (`authoring-w563/delivery-inputs.json`).
5. **Record** the setting and its justification, the readbacks with their source lines, any finding, the estimate,
   the commands you ran and `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Open no window and capture no
  screen. Make no change under `src/`, `scripts/campaign_client/` or `scripts/campaign_observe/`.
- Never write inside any round folder, the other authoring folders, the planning, analysis or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
