# TASK W593: prepare round 22 to rerun round 20's stopped rows with their corrections, without starting the game

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w593` that Root created there from the shared commit named in QUEUE row W593. It contains W590's client fix. Bind round 22's tools to this path |
| Decision | Root decision R889 (QUEUE row W593), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W584](TASK-W584-PHASE2-ROUND20-PREPARATION.md) and [TASK W586](TASK-W586-PHASE2-ROUND21-PREPARATION.md) applies, except where this task changes it. Run at idle priority and open no window: round 21 runs on this machine during your task |
| Sources | Round 20, sealed under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w584/round-20/` (`SHA256SUMS.txt` SHA-256 `b0923b3408ff400a04a68827721a6b4c4dc8a5fc62fa326340107ab5a0bb4cd4`): its inputs only, never its session folders, verified against the seal, including W585's recorded corrections; `phase2/analysis-w587/` (sealed, `826611ff1c2b58304299bb2dc8abbf79430606ab3d7c36eb6ea3e18467bb1c12`) with its `corrected/` requests; `phase2/authoring-w588/round-20-corrected/` and `phase2/authoring-w589/`, each through its inventory; the records of [W585](records/W585.md), [W587](records/W587.md), [W588](records/W588.md), [W589](records/W589.md) and [W590](records/W590.md) |
| Outputs | Outside Git: round 22 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w593/round-22/`, with your notes in `round-22/w593/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W593.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **20:00** local time on 2026-12-02 |

## Why

Round 20 stopped A13, B06, I04, A02, E01, G06, I07 and A12, which also left I09 without its prerequisites. W587,
W588, W589 and W590 found and corrected the causes (R877, R878, R880, R882). Round 22 reruns those rows after round 21.

## What to do

1. **Build round 22 from round 20's sealed inputs**, as W584 built round 20, with fresh labels, the gates bound to
   `round-22/baseline-qualification.json` and the tools bound to this worktree. Keep every fix round 20 carries,
   including W585's I07 prelude correction.
2. **Apply the corrections**, recording each before and after hash:
   - W587's six corrected A13 and twelve corrected B06 requests;
   - W588's corrected round 20 copies, then W589's repaired copies where W589 changed the same file;
   - nothing else to gameplay inputs. W590's client fix comes from this worktree; the harness has 256 tests.
3. **Rows and order:** the smoke; A13, B06, I04, A02, E01, G06 and I07, each as a whole row; then I09's twelve A12
   baseline prerequisites as their own segment; then I09; then A12's remaining flight sessions last. Round 17 used the
   same order, and it keeps A12's open video-capture problem (F-W585-08) from blocking I09 again. Leave J19 out.
4. **Admission:** prove, with tests, that the round's own `w512_plan.load_rows()` and `run_rows.schedule()` accept
   the whole final plan, with W586's negative control, and that no session needs a genuine pair.
5. **Byte pins:** never compact, reformat or rewrite any file that a pin, inventory or hash check names, including
   the dependency inventories that W586's compaction broke (R886). If the package exceeds 100 MiB, keep it and report
   the size; round folders are external evidence.
6. **Window:** first start 2026-12-02 12:00; last start 2026-12-14 00:00, exclusive; input deadline 00:13; stop 00:15.
   Apply it to every `night_window.py` copy, guard, test and count derived from the window, keeping each file's line
   endings. Before any Java, the run waits for round 21's seal, `phase2/authoring-w586/round-21/SHA256SUMS.txt`.
7. **Runbook:** write `round-22/w593/OPERATOR-RUNBOOK.md` as W584 wrote round 20's.
8. **Check** at idle priority: every suite W584, W586, W588 and W589 ran, W587's tests, your tests, the three dry
   checks and the 256 harness tests. Show the estimate against the window with the runner's dry check.
9. **Inventory and record** in `w593/delivery-inputs.json`, with your temporary copies removed. In the record, cover
   the imports, each correction, the order and estimate, the admission and loader proof, the byte-pin check and the
   commands you ran, with the `Summary:` line of `python -B scripts/validate_repository.py` showing `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside any other round folder, the other authoring folders, the planning, analysis or judgment packages.
  Never touch round 21, its worker's processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
