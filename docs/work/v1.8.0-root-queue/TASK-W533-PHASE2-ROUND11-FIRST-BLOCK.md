# TASK W533: prepare round 11's first block, without starting the game and at idle priority

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w503`, on the new branch `codex/v1.8.0-w533` that Root created there from the shared commit named in QUEUE row W533 |
| Decision | Root decision R773 (QUEUE row W533), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W527](TASK-W527-PHASE2-ROUND10-PREPARATION.md) applies, above all R690's per-step scoring, the ban on starting any client, server or other JVM, and R713's cap of two operator corrections per logical row in a round |
| Sources | [W532](records/W532.md) and its `planning-w532/STEP-MAP.json` and `planning-w532/ROUND11-PLAN.md` (sections 1 to 3); [W527](records/W527.md) and [W529](records/W529.md); round 10's inputs under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w527/round-10/`, only the files listed in `round-10/w529/delivery-inputs.json` (SHA-256 `c36d344694d606d5cea4d6cee2b1d01bafa27ce60fc5302683a54707ec467c1a`), never its session folders or other live output; round 09 under `phase2/authoring-w512/round-09/`, sealed by its `SHA256SUMS.txt`; W486's and W509's authored inputs as STEP-MAP names them |
| Outputs | Outside Git: round 11 at `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w533/round-11/`, with your notes in `round-11/w533/`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W533.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **06:00** local time on 2026-12-01 |

## Why

Round 10 runs A12 and I09 on this machine until 07:45 on 2026-12-01. W532 mapped the other open steps (R772).
A14, C04 and I04 have only steps that need rebinding, so they can run as whole rows right after round 10. Root
accepted W532's plan in R773. C07 stays out, because no operator cause for its steps 4 and 5 is proved.

## Idle priority while round 10 runs

Round 10 records frame times with PresentMon. Run every Python command at idle priority, for example:

```powershell
$p = Start-Process -FilePath <python> -ArgumentList <arguments> -NoNewWindow -PassThru -RedirectStandardOutput <log>
$p.PriorityClass = 'Idle'; $p.WaitForExit()
```

Run no Gradle or JVM at all. Read round 10's inputs only through the inventory's paths. Never open its session
folders, its `events.jsonl` or anything W530 writes.

## What to do, in this order

1. **Verify first.** Check every file you copy against `round-10/w529/delivery-inputs.json` or round 09's
   `SHA256SUMS.txt`. Save the result in `w533/`. Never write inside rounds 01 to 10 or any folder other than
   `authoring-w533/`.
2. **Build round 11** from round 10's inputs, which carry W527's and W529's fixes:
   - Take the tools, row descriptors, step map, scenarios, requests and fixture references, never native evidence.
   - Rebind every path from round 10 to round 11.
   - Rebind every capture gate to `round-11/baseline-qualification.json`, hash-binding round 11's own smoke proof as
     W527 did. Gates must refuse while that file is absent; never create it.
   - Give every session a fresh label that keeps its original label as an enumerated alias.
   - Set round 11's window to 2026-12-01 09:00 to 2026-12-02 07:30, with the stop at 07:45. Set it in both
     `night_window.py` and the inline guard in `w491_capture.require_night`, keeping the files' CRLF line ends, and
     update every pinned hash and test that depends on them.
3. **Select the first block** in this order:
   - the baseline smoke (Vanilla, then empty Forge);
   - A14, as a whole row;
   - C04, as a whole row;
   - I04, as a whole row.

   A whole row means every original session and action of the row in numbered order, including controls that
   already passed, with the authored inputs that `STEP-MAP.json` names. In particular:
   - **A14:** the Earth machine, rocket and particle scene, W515's isolated liftoff camera, and the Moon and Space
     views, in one run.
   - **C04:** the formed, broken and repaired collision video.
   - **I04:** the four-cell matrix with and without JEI, both same-copy restarts and W509's after-reload recaptures.

   Steps that need an owner resource stay explicitly unavailable, for example A14's sound steps. Rebinding never
   changes a product, oracle or criterion. C04 step 1 stays FAIL.
4. **Show the order** with each segment's estimate from W532's `TIMING-BASIS.json` and the runner's dry check,
   without Java. Segments not reached stay NOT_RUN; do not reorder, skip or shorten them.
5. **Check every scenario** in round 11 against W527's nested-screen rule: each close asserts the screen it expects.
6. **Keep it runnable.** From this worktree, run at idle priority and record:
   - the dry validator;
   - the operator tests;
   - the three dry checks;
   - the harness tests, `python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q`.
7. **Inventory.** Write `w533/delivery-inputs.json` listing every file of `round-11/` with its size and SHA-256, and
   every file that differs from its round-10 or round-09 source with the reason.
8. **Record:**
   - every changed file;
   - the order with its estimate;
   - the commands you ran;
   - the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon or other JVM. Make no change under `src/`
  (frozen at C6, R600) or `scripts/campaign_client/`.
- Never write inside rounds 01 to 10, the other authoring folders, the planning folder or the judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Your record links only to tracked files. Write paths outside Git as code spans.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
