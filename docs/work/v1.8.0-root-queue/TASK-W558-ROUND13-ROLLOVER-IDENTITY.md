# TASK W558: give round 13 W553's midnight-rollover identity correction, without starting the game

Root: Claude. Date: 2026-12-01. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w505`, on the new branch `codex/v1.8.0-w558` that Root created there from W557's commit `9bc761bfa`. Round 13's tools are bound to this path |
| Decision | Root decision R806 (QUEUE row W558), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W554](TASK-W554-ROUND13-REFUSAL-RULE.md) applies. Run at idle priority and open no window: W553 runs round 15 now |
| Sources | Round 13 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w542/round-13/`, identified by `w557/delivery-inputs.json` (SHA-256 `c82942a15043db373fa8d7e278e0427fe2653469ed75d7d7144946f0c9e11fe3`). From round 15 (`phase2/authoring-w551/round-15/`, still running), read only `tools/w491_capture.py` and `w553/tests/test_a12_rollover.py`, and hash both in your notes. Also read round 14's sealed `tools/w491_capture.py` (`phase2/authoring-w546/round-14/`, seal `round-14/SHA256SUMS.txt`) to see the version before W553's correction, apart from the window lines |
| Outputs | Round 13's changed files in place under `round-13/`, with your notes and a new full inventory in `round-13/w558/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W558.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **04:00** local time on 2026-12-01 |

## Why

At 00:01 on 2026-12-01, round 15's A12 baseline failed its post-capture identity check. Forge rolls the client's
`latest.log` daily, so after midnight it no longer held the startup player line. W553 corrected
`w491_capture.py` with tests. The check now accepts only an already-pinned live client whose current console and debug
logs both name the offline player, with the player, PID, creation time, window and size checks kept. Round 13 runs
from 22:00 on 2026-12-01 to 22:00 on 2026-12-02, across midnight (R806).

## What to do

1. **Verify first.** Check round 13 against W557's inventory and round 14's file against its seal.
2. **Find W553's change** by comparing round 15's current `w491_capture.py` with round 14's, ignoring the window and
   date lines. Write the exact change in `w558/CHANGE.md`.
3. **Apply the same change** to round 13's `tools/w491_capture.py`, keeping round 13's window lines and CRLF. Port
   W553's rollover tests and adapt only paths and labels. Add a test that reproduces round 15's failure (a `latest.log`
   without the startup player line after midnight), which must pass with the correction and fail without it. Update
   every pin that depends on the file.
4. **Check** at idle priority:
   - the dry validator, with W557's command check: exit 2, with structural PASS and zero rejected commands;
   - the 364 operator tests;
   - W557's 3,154 tests;
   - the ported and new tests;
   - the three dry checks;
   - the 246 harness tests.
5. **Inventory and record.** Write `w558/delivery-inputs.json`, listing every changed file with its reason. Record the
   change, the tests, the commands you ran and `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). The correction keeps every identity
  check; it only stops relying on one rolled log file. Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- In round 15, read only the two files named above. Never touch W553's files, processes or the heavy-JVM lock. Never
  write inside rounds 01 to 12, 14 or 15, the other authoring folders other than round 13, or the planning, analysis
  or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
