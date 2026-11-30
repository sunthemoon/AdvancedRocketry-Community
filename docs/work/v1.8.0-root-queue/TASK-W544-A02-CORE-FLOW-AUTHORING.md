# TASK W544: author A02's core flow as one whole row, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w544` that Root created there from the shared commit named in QUEUE row W544 |
| Decision | Root decision R784 (QUEUE row W544), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W536](TASK-W536-A13-B06-AUTHORING.md) applies, including idle priority, no window and no JVM: W540 runs round 12's native sessions on this machine now |
| Sources | [W532](records/W532.md) with `planning-w532/STEP-MAP.json` (all A02 keys) and `planning-w532/ROUND11-PLAN.md` (tasks A01, A02 and A03); [W534](records/W534.md) and [W536](records/W536.md) as models of additive whole-row packages; the step texts in [CAMPAIGN-CHECKLISTS-A](records/CAMPAIGN-CHECKLISTS-A.md) (A02); the earlier rounds' A02 sessions, frames and judgments (round 09 under `phase2/authoring-w512/round-09/`, sealed); round 11's tools under `phase2/authoring-w533/round-11/tools/` (sealed by `round-11/SHA256SUMS.txt`, read and copy only); C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w544/`, with row files, scenarios, requests, scripts, tests and an `INTEGRATION.md` in round 11's formats, which Root will add to round 13. Tracked: the record `docs/work/v1.8.0-root-queue/records/W544.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **22:00** local time on 2026-11-30 |

## Why

A02 is the core player flow: craft, process, equip, survive vacuum, assemble, fuel, fly to the Moon and back, build a
station, travel to it and claim a satellite mission. Eighteen of its 25 steps are NOT_RUN and seven STILL_PENDING.
Earlier rounds ran fragments in separate staged scenes. W532 found that only one continuous chain on one copied world
can meet the row (tasks A01 to A03, R772).

## What to do, in this order

1. **Read C6 first.** For every step, find how a player does it through ordinary blocks, menus, items and hand
   actions, and which server state a readback can check. Cite files and lines in `authoring-w544/STATE.md`. Never
   plan to force a state with NBT, a debug command or a test hook. Vanilla supplies may be given as explicit scene
   preparation, never as mod-produced results.
2. **One continuous row, steps 1 to 25 in order, on one copied world**, across saved-copy sessions where a step needs
   a restart:
   - **Steps 1 to 3:** craft the core materials and the electrolyzer with exact recipe debits, then process one
     electrolyzer batch with readable GUI frames and exact debit and output readbacks.
   - **Steps 4 to 8:** equip the life-support equipment, enter vacuum, enter the supplied room, open the boundary and
     restore it. Compare server equipment, oxygen and room state with the HUD.
   - **Steps 9 to 13:** inspect the invalid rocket in the assembler (no block or item change), assemble the legal
     rocket (one authority), load legal fuel and refuse invalid fuel with exact ledgers, and board.
   - **Steps 14 to 19:** select the Moon with the server quote framed, launch with one debit, leave and board again
     with current seat state, refuel through the loader with a balanced ledger, and return to Earth.
   - **Steps 20 to 24:** create a station through its controls, travel to it, start the basic satellite mission
     through its powered terminal, claim it once, and repeat the claim with no second reward.
   - **Step 25:** keep every frame for the native review.
3. **Keep round 11's contracts.** Use round 11's request, screen-assertion, nested-close, qualification-gate,
   restart and video formats unchanged, with fresh labels only. If a clip is long, it uses W542's parted video in
   round 13, so note any clip over 14 seconds.
4. **Estimate** each segment's minutes from W532's `TIMING-BASIS.json` and the measured rounds 10 and 11.
5. **Check.** At idle priority, run the dry validator on the new row, round 11's operator tests against your own copy,
   and tests of your own. Write `authoring-w544/delivery-inputs.json` listing every file with its size and SHA-256.
6. **Record:**
   - the readbacks with their source lines;
   - the row and its sessions;
   - every finding, including any step C6 cannot reach by ordinary means;
   - the estimates;
   - the commands you ran;
   - `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

   Write paths outside Git as code spans, not links.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Open no window and capture no
  screen. Make no change under `src/`, `scripts/campaign_client/` or `scripts/campaign_observe/`.
- Never write inside rounds 01 to 13, the other authoring folders, the planning, analysis or judgment packages. W540
  runs round 12 now: never touch its files, processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
