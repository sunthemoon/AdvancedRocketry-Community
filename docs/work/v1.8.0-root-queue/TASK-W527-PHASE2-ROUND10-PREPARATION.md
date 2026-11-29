# TASK W527: prepare round 10 from round 09's open segments, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w512`, on the new branch `codex/v1.8.0-w527` that Root created there from W516's commit `0544bb337`. The tracked harness is the one W516 ran; it is identical to the shared branch's |
| Decision | Root decision R762 (QUEUE row W527), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in TASK W489 applies, above all R690's per-step scoring and the ban on starting any client, server or other JVM; R713's cap of two operator corrections per logical row in a round |
| Sources | [W516](records/W516.md), [W515](records/W515.md), [W512](records/W512.md) and [W518](records/W518.md); QUEUE rows W516 (R761), W515 (R748) and W518; round 09 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w512/round-09/`, sealed by its `SHA256SUMS.txt`, above all `w516/FINDINGS.md`, `w516/A12-CAP.md`, `w516/I09-CAP.md`, `w516/I09-DEPENDENCIES.md`, `w516/I09-CONNECT.md`, `w516/queue-status.json`, `w516/SEGMENT-TIMINGS.md` and `w512/OPERATOR-RUNBOOK.md`; round 08's C07 evidence under `phase2/authoring-w500/round-08/`; C6's source under `src/` (read only) |
| Outputs | Outside Git: round 10 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w527/round-10/`, with your notes in `round-10/w527/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W527.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **10:00** local time on 2026-11-30 |

## Why

Round 09 is sealed. Of its 54 queue positions, 29 did not complete. A12 stopped when its flight-64 candidate's GDI
video failed the unchanged missing-frame check, a third operator fault, so its ten remaining positions did not run.
I09's first JEI candidate closed a JEI page with the harness's single-ESC `close_screen`, which returned to the still
open inventory, I09's third operator fault, so its fourteen remaining JEI positions did not run. I09's 512, 2048 and
multi-rocket scenes refused because A12's paired baselines were absent. Two more first-connection timeouts bring
KI-V180-CONNECT-01 to 23. Round 10 runs these segments again with the faults fixed before the run. The owner allows
client tests at any time (R758), so round 10 can start as soon as Root accepts your inputs.

## What to do, in this order

1. **Verify first.** Check `round-09/SHA256SUMS.txt` (SHA-256
   `59d81e76a818bf2ae465c3fca0969670fa818c093ef6a66a9226b393798f0e8a`) and every round-09 member you read or copy.
   Save the result in `w527/`. Never write inside rounds 01 to 09 or any authoring folder other than
   `authoring-w527/`.
2. **Build round 10.** Copy round 09's inputs (tools, row descriptors, plan, step map, scenarios, requests and the
   fixture references) into `round-10/`, never its native evidence. Rebind every path from round 09 to round 10, and
   rebind every capture gate to `round-10/baseline-qualification.json`, hash-binding round 10's own smoke proof as W515
   did for round 09. Gates must refuse while that file is absent; never create it. Give every session a fresh label
   that keeps its original label as an enumerated alias, as W515 did. Set round 10's window to 2026-11-30 11:00 to
   2026-12-01 07:30 with the stop at 07:45 in both `night_window.py` and the inline guard in
   `w491_capture.require_night`, keeping the files' CRLF line ends, and update every pinned hash and test that
   depends on them.
3. **A12's video.** Find why `a12-w503-flight-64`'s GDI video had missing frames or gaps, from its metadata
   `evidence/video/a12-w503-flight-64-ride.json`, the AVI, the capture's own log, `native_video.py` and the session's
   timings. Write the cause in `w527/ATTRIBUTION.md`. Fix the capture instrument in round 10's inputs so that a
   complete video is recorded, with red and green tests, keeping `native_video.py`'s missing-frame and gap assertions
   exactly as they are. A native capture test may record only a window that your own test opens and closes, never the
   desktop or another program's window.
4. **I09's nested screens.** Wherever a request closes a screen opened from another screen (a JEI page over the
   inventory, or any other nested pair), author the close so that each step asserts the screen it expects: for
   example, one ESC that must leave the parent screen open, then `close_screen`. Do not change
   `scripts/campaign_client/` or loosen the single-screen guard. Check every scenario in round 10, not only I09's, and
   add a test that fails on round 09's I09 JEI inputs and passes on round 10's.
5. **Join readiness (KI-V180-CONNECT-01).** From the server and client logs of all 23 first-connection timeouts in
   rounds 06 to 09 and of the sessions that joined, find what the client waits for and what differs when it fails to
   join. Write the analysis in `w527/CONNECT.md` with log lines and paths. If a harness or operator cause is proved,
   fix it in round 10's inputs by waiting for a real readiness signal, with a test; never raise a timeout or an
   attempt count. If the cause stays unproved, say what evidence round 10 should record to settle it, and add that
   recording if it needs no product or harness change.
6. **C07.** Round 08's C07 steps 4 and 5 are FAIL: the precision assembler's second input did not arrive. W518
   found a likely race between the operator's posted clicks and the real pointer. Attribute it from round 08's
   evidence and C6's source in `w527/ATTRIBUTION.md`. Only if an operator cause is proved, fix the scene in round 10's
   inputs with a test and add C07 to round 10 as a whole row; otherwise leave C07 out and say why.
7. **Order.** Round 10's order is: the smoke (Vanilla and empty Forge, as in round 09); A12 as a whole row with its
   paired baselines; I09 as a whole row with its paired baselines, including the 512, 2048 and multi-rocket scenes;
   then C07 if step 6 adds it. Show it with each segment's estimate from `w516/SEGMENT-TIMINGS.md` against the window
   with the runner's dry check, without Java. Segments not reached stay NOT_RUN; do not reorder, skip or shorten them.
8. **Keep it runnable.** From this worktree, run and record: the dry validator; the operator tests; the three dry
   checks; the harness tests `python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q`.
9. **Inventory.** Write `w527/delivery-inputs.json` with every file of `round-10/`, its size and SHA-256, and every
   file that differs from its round-09 source with the reason.
10. **Record:** the attributions; every changed file; the order with its estimate; the commands; the result of
    `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Make no change under `src/`
  (frozen at C6, R600) or `scripts/campaign_client/`.
- Never write inside rounds 01 to 09, the other authoring folders or the judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
