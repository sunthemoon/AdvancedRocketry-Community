# TASK W586: prepare round 21 with J14, I06 and I08 executable, without starting the game

Root: Claude. Date: 2026-12-02. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w511`, on the new branch `codex/v1.8.0-w586` that Root created there from the shared commit named in QUEUE row W586. Bind round 21's tools to this path |
| Decision | Root decision R872 (QUEUE row W586), under the owner's delegation of 2026-11-24 and the owner's words of 2026-11-29 that tests need not wait for the night ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W584](TASK-W584-PHASE2-ROUND20-PREPARATION.md) applies, except where this task changes it. Run at idle priority and open no window: round 20 runs on this machine during your task |
| Sources | Round 18, sealed under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w575/round-18/` (`SHA256SUMS.txt` SHA-256 `90c361e9de6eb299da347f67c806c34c70b46c3d338cb11827e077ec9394a664`), used exactly as [W584](records/W584.md) used it; `phase2/authoring-w571/` (J14) and `phase2/authoring-w578/` (I06 and I08), each through its inventory and `INTEGRATION.md`; [W571](records/W571.md), [W578](records/W578.md), [W579](records/W579.md) and [W580](records/W580.md); round 20's prepared package `phase2/authoring-w584/round-20/w584/` (read only), as the reference for how W584 admitted G06's and I07's authored sessions |
| Outputs | Outside Git: round 21 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w586/round-21/`, with your notes in `round-21/w586/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W586.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **14:00** local time on 2026-12-02 |

## Why

Rounds 19 and 19b never ran (R867, R869). W579 imported J14, I06 and I08 with every session still
`execution_ready=false` and the rows not night-eligible, as W571 and W578 had authored them. The smoke entry loads
every plan segment through `w512_plan.load_rows()` before it filters, so it refused before Java (F-W580-05). W579's
passing dry check could not show this. W584 admitted G06's and I07's authored sessions for round 20; round 21 does the
same for J14, I06 and I08.

## What to do

1. **Build round 21 from round 18's sealed inputs**, exactly as W584 built round 20, keeping every fix it carries,
   with fresh labels, the gates bound to `round-21/baseline-qualification.json` and the tools bound to this worktree.
2. **Import J14, I06 and I08** as the two `INTEGRATION.md` files name them, with their disclosed settings in fresh
   named copies only. Every click after a teleport must pass round 18's target lint; add any missing target readback
   as W575 and W584 did.
3. **Admit the sessions** the way W584 admitted G06's and I07's: verify each session's inputs, then set it
   `execution_ready`, make each row night-eligible and list its selected sessions. State the evidence each admission
   rests on. If a session cannot be admitted, leave it out and say why; never admit what you could not verify.
4. **Prove executability with the real loader.** Offline, without Java, call the round's own
   `w512_plan.load_rows()` and `run_rows.schedule()` over the final plan and show that they accept every segment.
   Add a test that does this, plus a negative control that one unready session makes the loader refuse. Also prove
   that no session in the order needs a genuine pair.
5. **Window:** first start 2026-12-02 12:00; last start 2026-12-12 00:00, exclusive; input deadline 00:13; stop 00:15.
   Every minute inside is allowed, in every guard, test and cutoff, including every `night_window.py` copy and every
   count derived from the window. Keep each file's line endings. Before any Java, the run waits for round 20's seal,
   `phase2/authoring-w584/round-20/SHA256SUMS.txt`.
6. **Order:** the smoke, then J14, I06 and I08, each as a whole row. Show the estimate against the window with the
   runner's dry check. If it does not fit, say so and propose a split; never shorten a row. J14's two long sessions
   keep the unchanged 6,600-second limit.
7. **Runbook:** write `round-21/w586/OPERATOR-RUNBOOK.md` as W584 wrote round 20's.
8. **Check** at idle priority: every suite W584 ran, W571's and W578's tests, your tests, the three dry checks and the
   246 harness tests.
9. **Inventory and record** as W584 did, in `w586/delivery-inputs.json`, below 100 MiB, with your temporary copies
   removed. In the record, cover the imports, each admission and its evidence, the loader proof, the order with its
   estimate and the commands you ran, with the `Summary:` line of `python -B scripts/validate_repository.py`
   showing `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Open no window and capture no
  screen. Make no change under `src/` or `scripts/`.
- Never write inside any other round folder, the other authoring folders, the planning, analysis or judgment packages.
  Never touch round 20, its worker's processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
