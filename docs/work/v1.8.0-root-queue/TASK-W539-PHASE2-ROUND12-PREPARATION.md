# TASK W539: prepare round 12, without starting the game and at idle priority

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w539` that Root created there from the shared commit named in QUEUE row W539. That commit contains W537's focus wait. Bind round 12's tools to this path |
| Decision | Root decision R779 (QUEUE row W539), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W533](TASK-W533-PHASE2-ROUND11-FIRST-BLOCK.md) applies, including idle priority while another round's native sessions run |
| Sources | Round 11's inputs under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w533/round-11/`, only the files listed in `round-11/w538/delivery-inputs.json` (SHA-256 `855cbb9a08576fbba89638296f398faecd0500a5b442edea502e0a4768216c09`), never its session folders or other live output, because W535 is running round 11 now; [W534](records/W534.md)'s package `phase2/authoring-w534/` and W536's package `phase2/authoring-w536/` (record `docs/work/v1.8.0-root-queue/records/W536.md` on branch `codex/v1.8.0-w536`), each with its `INTEGRATION.md` and `delivery-inputs.json`; [W530](records/W530.md) and round 10's sealed `w530/queue-status.json` and `w530/SEGMENT-TIMINGS.md`; [W527](records/W527.md), [W529](records/W529.md), [W532](records/W532.md) |
| Outputs | Outside Git: round 12 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w539/round-12/`, with your notes in `round-12/w539/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W539.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **20:30** local time on 2026-11-30 |

## Why

Round 10 stopped at 13:55 (F-W530-01) before A12 finished and before I09 began. Its 64-block fragments cannot be
combined with new captures into a compound pass, so A12 and I09 run again as whole rows. W534 and W536 authored
D04, D06, A13 and B06 as additive whole rows (R776, R779). Round 11 runs its first block from 16:30 until about
20:38, and round 12 follows it.

## What to do, in this order

1. **Verify first.** Check every file you copy against its inventory: W538's for round 11, W534's and W536's for
   their packages. Save the result in `w539/`.
2. **Build round 12** from round 11's inputs, as W533 built round 11 from round 10's:
   - Rebind every path from round 11 to round 12, and bind the tools to this worktree.
   - Rebind every capture gate to `round-12/baseline-qualification.json`, hash-binding round 12's own smoke proof.
     Gates must refuse while that file is absent; never create it.
   - Give every session a fresh label that keeps its original label as an enumerated alias.
   - Import W534's and W536's rows exactly as their `INTEGRATION.md` names them, including W534's
     `compare_readbacks.py` for D04. Keep their findings, which are listed below.
3. **Window:** first start 2026-11-30 21:30; last start 2026-12-01 21:30, exclusive; input deadline 21:43; stop
   21:45. Set it in both guards, keeping CRLF. Make sure the daily last-start rule allows starts at every time of
   day inside that span. Update every dependent pin, date test and projection.
4. **Order:**
   - the baseline smoke (Vanilla, then empty Forge);
   - D04, as a whole row;
   - D06, as a whole row;
   - A13, as a whole row;
   - B06, as a whole row;
   - A12, as a whole row with its paired baselines, from its first segment, as round 10 had it;
   - I09, as a whole row with its paired baselines, including the 512, 2,048 and multi-rocket scenes and all 15 JEI
     sessions.

   Show each segment's estimate against the window with the runner's dry check, without Java. Use round 10's
   actual minutes where they exist. Segments not reached stay NOT_RUN; do not reorder, skip or shorten them.
5. **Known findings to keep:**
   - A13 step 4 stays incomplete: C6 has no vent screen and no workstation reason text.
   - B06 steps 6 and 8 stay FAIL.
   - D04's live oxygen and FE are compared by the bounded comparator, not by equality.
   - C04, C07 and the other rows are not in this round.
6. **Keep it runnable.** From this worktree, at idle priority while round 11 runs, run and record:
   - the dry validator;
   - the 364 operator tests;
   - the round's own tests and those imported from W534 and W536;
   - the three dry checks;
   - the harness tests (246).
7. **Inventory.** Write `w539/delivery-inputs.json` listing every file of `round-12/` with its size, SHA-256 and
   source.
8. **Record:**
   - the changed and imported files;
   - the order with its estimate;
   - the commands you ran;
   - the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Make no change under `src/` or
  `scripts/`.
- Never write inside rounds 01 to 11, the other authoring folders, the planning folder or the judgment packages.
  W535 is running round 11 now: never touch its files, processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
