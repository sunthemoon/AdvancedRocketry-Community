# TASK W546: prepare round 14 (round 12's rows again) with D04's readback fixed, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w546` that Root created there from the shared commit named in QUEUE row W546, which contains W537's focus wait. Bind round 14's tools to this path |
| Decision | Root decision R787 (QUEUE row W546), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W539](TASK-W539-PHASE2-ROUND12-PREPARATION.md) applies, except where this task changes it |
| Sources | Round 12 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w539/round-12/`. Read its inputs through `w541/delivery-inputs.json` (SHA-256 `12d4c542ab34aeda45d8a1a1878f249f12b2efbd469f95822e3f99c8543b2d7c`). Read its native evidence (the sessions `d04-w539-s0` and `d04-w540-s0`, `w540/` and `events.jsonl`) only after `round-12/SHA256SUMS.txt` exists, because W540 is sealing it now; until then, wait and check every five minutes. The tracked harness's `require` in `scripts/campaign_client/` (read only); [W534](records/W534.md), [W536](records/W536.md) and W539's and W541's records |
| Outputs | Outside Git: round 14 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w546/round-14/`, with your notes in `round-14/w546/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W546.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **20:30** local time on 2026-11-30 |

## Why

Round 12 started its captures at 18:48. D04's steps 1 to 6 completed, but its step-7 readback required the literal
text `data packs` after `datapack list enabled`. Minecraft prints `There is 1 data pack enabled` when one pack is
enabled. W540's correction used a regular expression, but `require` matches literal text, so the retry failed the
same way. R713's one rerun for that fault was spent, the task forbade skipping a row, and round 12 ended with
D06, A13, B06, A12 and I09 not run. This is the third round that one fault in one row has stopped (R787).

## What to do, in this order

1. **Verify first.** Check every round-12 input you copy against W541's inventory, and every native file you read
   against round 12's seal.
2. **Fix D04's readback.** Read round 12's two D04 attempts to see the exact server reply. Change D04's step-7
   readback so that it matches that reply, and every reply C6 and vanilla 1.20.1 can give for the same state, as
   literal text. For example, `data pack` matches both the singular and the plural. Test it through the real
   `require` matcher of `scripts/campaign_client/`, not a copy of its logic, using the reply lines from round 12's
   logs.
3. **Audit every imported receipt.** Check every `require` and every expected command reply in W534's and W536's
   rows (D04, D06, A13 and B06) for the same two faults: regular-expression syntax in a literal matcher, and
   singular or plural, count or ordering text that vanilla or C6 prints differently. List each one with its source
   line or the vanilla command's message key, and fix the faulty ones with tests through the real matcher. Never
   weaken what a readback proves: a fix may only match the same state's real wording.
4. **Continue past a stopped row, safely.** In round 14's runner, when a row stops after R713's corrections for it
   are spent, record the row with its completed and NOT_RUN steps. Continue with the next row only if all of these
   hold:
   - the stopped session's cleanup finished with no cleanup error;
   - no Java process remains;
   - the heavy-JVM lock is released;
   - the next row does not depend on the stopped row.

   I09's 512, 2,048 and multi-rocket scenes depend on A12's paired baselines. A dependent row stays NOT_RUN with the
   reason `BLOCKED_BY_<row>`. If any condition fails, stop the round as before. Write tests for each branch: continue,
   dependent blocked, and stop on cleanup error, lock or Java.
5. **Build round 14** from round 12's inputs as W539 built round 12:
   - Fresh labels, with the original labels kept as aliases.
   - Gates rebound to `round-14/baseline-qualification.json` with round 14's own smoke proof. Never create that file.
   - Window: first start 2026-11-30 20:45; last start 2026-12-01 21:30, exclusive; deadline 21:43; stop 21:45. Every
     minute inside it is allowed. Set it in both guards, keeping CRLF, with every pin and date test updated.
6. **Order:** the smoke, D04, D06, A13, B06, A12, I09, each as a whole row as in round 12. Show the estimate against the
   window with the runner's dry check, without Java.
7. **Check** at idle priority:
   - the dry validator;
   - the 364 operator tests;
   - W534's, W536's and round 12's tests;
   - your new tests;
   - the three dry checks;
   - the 246 harness tests.
8. **Inventory and record.** Write `w546/delivery-inputs.json` listing every file of `round-14/`, with every changed
   file and its reason. In the record, list the D04 fix, the audit table, the continue rule with its tests, the order
   with its estimate, the commands you ran and `python -B scripts/validate_repository.py` (`Summary:` with
   `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). A readback fix must match the same
  state's real wording, never accept a different state. Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside rounds 01 to 13, the other authoring folders, the planning, analysis or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
