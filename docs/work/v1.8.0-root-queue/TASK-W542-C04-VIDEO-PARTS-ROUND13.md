# TASK W542: record C04's long clip in parts under the unchanged bound, and prepare round 13, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w505`, on the new branch `codex/v1.8.0-w542` that Root created there from the shared commit named in QUEUE row W542, which contains W537's focus wait. Bind round 13's tools to this path |
| Decision | Root decision R782 (QUEUE row W542), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W527](TASK-W527-PHASE2-ROUND10-PREPARATION.md) applies, above all its rule for capture-instrument fixes: keep every missing-frame and gap assertion exactly as it is. Run Python at idle priority, because round 12's native sessions run from 18:30 |
| Sources | Round 11's stop F-W535-01 in `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w533/round-11/w535/FAILURES.md` and `w535/c04-video-diagnostic.json`, and the retained AVI `c04-w533-s0/evidence/video/c04-formed-unformed-repaired-collision.avi`; round 11 as a whole is sealed by its `SHA256SUMS.txt` (SHA-256 `e3fbdfa14d38ee3c9fdd89d2fdfe33926f123076d48aa286c8dd561e2624cf35`), read only. Round 11's tools `mjpeg_avi.py`, `native_video.py`, `video_oracle.py`, `avi_check.py` and `w486_c04_video.py`, and its C04 and I04 descriptors, scenarios and requests; [W533](records/W533.md), [W538](records/W538.md), [W527](records/W527.md) and the C04 and I04 step texts in [CAMPAIGN-CHECKLISTS-C](records/CAMPAIGN-CHECKLISTS-C.md) and [CAMPAIGN-CHECKLISTS-I](records/CAMPAIGN-CHECKLISTS-I.md) |
| Outputs | Outside Git: round 13 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w542/round-13/`, with your notes in `round-13/w542/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W542.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **21:00** local time on 2026-11-30 |

## Why

C04 step 7 needs one continuous video. It shows the structure formed, broken, unformed and repaired, and both
collision approaches. At 1280 by 720 and 16 fps, the motion-JPEG writer reached its fixed 45 MiB file bound after 14.4
seconds and 230 frames, and round 11 stopped (R782). The bound keeps each evidence file below the 50 MB limit
(AGENTS.md section 9), so it stays. The capture must instead continue into consecutive part files, each below the
bound, with proof that no frame is missing or reordered at the joins.

## What to do, in this order

1. **Verify first.** Check every round-11 member you read or copy against round 11's `SHA256SUMS.txt`. Save the result
   in `w542/`. Never write inside rounds 01 to 12 or any folder other than `authoring-w542/`.
2. **Parts under the bound.** In round 13's copy of the capture tools:
   - when the next frame would exceed `MAX_BYTES`, close the current AVI and continue the same capture in the next part
     file, with no gap;
   - keep `MAX_BYTES`, the frame rate, the frame size, the JPEG encoding and every gap, missing-frame and lifecycle
     assertion exactly as they are;
   - write a manifest that lists every part, its SHA-256, size, first and last frame index and first and last
     monotonic time, and the whole capture's frame count;
   - make the checker and `video_oracle.py` accept a set of parts only if the frame indices run on without a gap or
     repeat across the joins, the time between the last frame of one part and the first of the next stays inside the
     existing gap bound, and every part passes the existing single-file checks.

   A single-part capture must behave exactly as before. Write red tests that fail on round 11's tools (for example a
   synthetic 46 MiB capture), green tests that pass on round 13's, and tests that reject a missing, repeated,
   reordered or oversized part.
3. **Build round 13** from round 11's inputs as W533 built round 11:
   - Rebind every path to round 13 and bind the tools to this worktree.
   - Rebind every capture gate to `round-13/baseline-qualification.json` with its own smoke proof. Never create that
     file.
   - Give every session a fresh label that keeps its original label as an alias.
   - The window is 2026-12-01 22:00 to 2026-12-02 22:00 (exclusive), with the input deadline at 22:13 and the stop at
     22:15. Allow every minute inside it. Set it in both guards, keeping CRLF, and update every pin and date test.
4. **Order:**
   - the baseline smoke;
   - C04, as a whole row with the parted video;
   - I04, as a whole row with its four cells, both same-copy restarts and W509's after-reload recaptures.

   Show the estimate against the window with the runner's dry check, without Java. Use round 11's actual C04 minutes
   where they exist. C04 step 1 stays FAIL.
5. **Keep it runnable.** At idle priority, run and record:
   - the dry validator;
   - the 364 operator tests;
   - your new tests;
   - the three dry checks;
   - the 246 harness tests.
6. **Inventory.** Write `w542/delivery-inputs.json` listing every file of `round-13/` with its size, SHA-256 and
   source, and every changed file with the reason.
7. **Record:**
   - the instrument change;
   - the tests;
   - the order with its estimate;
   - the commands you ran;
   - `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts, byte bounds or gap bounds (AGENTS.md section 5). Tracked
  tests must be Linux-safe.
- Open no window and capture no screen. Round 12's game clients need the foreground from 18:30, and a new window can
  take it from them. Test with synthetic frames only.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Make no change under `src/` or
  `scripts/`.
- Never write inside rounds 01 to 12, the other authoring folders or the planning, analysis or judgment packages.
  W540 runs round 12 from 18:30: never touch its files, processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
