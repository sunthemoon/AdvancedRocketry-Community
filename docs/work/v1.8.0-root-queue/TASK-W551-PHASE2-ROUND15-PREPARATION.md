# TASK W551: prepare round 15 with a continue rule that can fire, and attribute D06, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w551` that Root created there from the shared commit named in QUEUE row W551. Bind round 15's tools to this path |
| Decision | Root decision R796 (QUEUE row W551), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W546](TASK-W546-PHASE2-ROUND14-PREPARATION.md) applies, except where this task changes it |
| Sources | Round 14 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w546/round-14/`. Read its inputs through `w546/delivery-inputs.json` (SHA-256 `f4a33828002b17588170ed0a59d06c813c87cc95d73b70fbcb42d4c62b492e20`). Read its native evidence (above all `d06-w546-s0/`, `w548/` and the runner's continuation result) only after `round-14/SHA256SUMS.txt` exists, because W548 is sealing it; until then, wait and check every five minutes. W546's and W548's records (W548's on branch `codex/v1.8.0-w548` once delivered); `scripts/campaign_client/session.py` (`cleanup`) and round 14's `tools/restart_copy.py` and `tools/row_continuation.py` (read only); C6's source under `src/` (read only) |
| Outputs | Outside Git: round 15 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w551/round-15/`, with your notes in `round-15/w551/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W551.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **22:15** local time on 2026-11-30 |

## Why

Round 14 completed D04 in all three sessions. D06's first session then stopped: its loader's `target_rocket_id` was
never set, and the blaze powder stayed in the chest. The continue rule refused with `CLEANUP_ERROR_OR_UNFINISHED`.
In a row with same-copy restarts, `restart_copy.install` deliberately raises `RuntimeError('No restart snapshot from
a failed session')` when the session failed. `Session.cleanup` therefore always records `Temporary cleanup:
RuntimeError` for such a failure, and the rule can never fire in the rows it was written for (R796).

## What to do, in this order

1. **Verify first.** Check every round-14 input you copy against W546's inventory, and every native file you read
   against round 14's seal.
2. **Make the refusal provable.** In round 15's `restart_copy.py`, record an event `restart-snapshot-refused` with
   the label, the target path and the summary's status, failed-request count and cleanup errors before raising. Keep
   the refusal itself: a failed world is never snapshotted.
3. **Let the rule accept only that refusal.** In round 15's `row_continuation.py`, a stopped session's cleanup counts
   as finished only if all of these hold:
   - its `cleanup_errors` list is exactly `["Temporary cleanup: RuntimeError"]`;
   - a matching `restart-snapshot-refused` event names that label;
   - the session's server copy no longer exists (the runner's own owned cleanup may remove it after the refusal, and
     must record that it did);
   - no Java remains and the heavy-JVM lock is released.

   Any other cleanup error, or that error without its event, stops the round as before. Write tests for each case:
   - the accepted refusal;
   - the refusal without its event;
   - an extra cleanup error;
   - a server copy that remains;
   - Java present;
   - the lock held.
4. **Attribute D06.** From round 14's sealed D06 evidence (frames, server and client logs, requests, readbacks) and
   C6's source for the fuel loader, the hopper and the chest, find why the blaze powder did not reach the loader.
   Write the cause in `w551/D06-ATTRIBUTION.md` with file and line references:
   - **Scene or operator cause:** if one is proved (for example the hopper's facing, a missing link, wrong
     coordinates or a locked hopper), fix it in round 15's D06 inputs with a test.
   - **C6 cause:** if the cause is in C6, describe it as a product finding and do not change the scene to avoid it.
   - **Unproved:** say so, and leave D06 out.
5. **Build round 15** from round 14's inputs as W546 built round 14:
   - Fresh labels, with the original labels kept as aliases.
   - Gates rebound to `round-15/baseline-qualification.json` with its own smoke proof. Never create that file.
   - Window: first start 2026-11-30 22:30; last start 2026-12-01 21:45, exclusive; deadline 21:58; stop 22:00, before
     round 13 starts at 22:00. Every minute inside it is allowed. Set it in both guards, keeping CRLF.
6. **Order:**
   - the smoke;
   - A13, B06, A12 and I09, each as a whole row;
   - then D06 as a whole row, only if step 4 proved and fixed a scene cause.

   D04 is not repeated. Show the estimate against the window with the runner's dry check, without Java.
7. **Check** at idle priority:
   - the dry validator;
   - the 364 operator tests;
   - round 14's tests;
   - your new tests;
   - the three dry checks;
   - the 246 harness tests.
8. **Inventory and record.** Write `w551/delivery-inputs.json`, listing every changed file with its reason. In the
   record, list the refusal event, the rule change with its tests, the D06 attribution, the order with its estimate,
   the commands you ran and `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). The rule change accepts exactly one
  proven, by-design refusal; it never accepts an unexplained cleanup error. Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside rounds 01 to 14, the other authoring folders, the planning, analysis or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
