# TASK W534: author D04's and D06's same-copy restarts as whole rows, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w509`, on the new branch `codex/v1.8.0-w534` that Root created there from the shared commit named in QUEUE row W534 |
| Decision | Root decision R774 (QUEUE row W534), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W531](TASK-W531-H06-OPERATION-AUTHORING.md) applies, above all R690's per-step scoring and the ban on starting any client, server or other JVM |
| Sources | [W532](records/W532.md) with `planning-w532/STEP-MAP.json` (keys `D04\|1` to `D04\|8` and `D06\|1` to `D06\|8`) and `planning-w532/ROUND11-PLAN.md` (tasks A06 and A07); the step texts in [CAMPAIGN-CHECKLISTS-D](records/CAMPAIGN-CHECKLISTS-D.md) (D04 and D06); round 06 to round 09's D04 and D06 sessions and step results (round 09 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w512/round-09/`, sealed); round 10's tools under `phase2/authoring-w527/round-10/tools/` (read and copy only, through `round-10/w529/delivery-inputs.json`); C6's source under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w534/`, with row files, scenarios, requests, scripts and tests in round 10's formats, which Root will add to round 11. Tracked: the record `docs/work/v1.8.0-root-queue/records/W534.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **06:00** local time on 2026-12-01 |

## Why

D04 steps 7 and 8 and D06 steps 3 and 4 are open. D04's existing climate-room frames do not show the state across a
server save, stop and restart. D06's existing frames were taken after the batch completed, so no frame or readback
shows the loader and tank right after the first restart and before completion. W532 classed all four as needing
authoring (R772, R773).

The checklist text is the oracle. In D04 step 7, "Save/stop and restart the same copy" means saving, stopping and
restarting the server copy. It does not mean stopping the oxygen supplier, which is how W532's summary of task A06
reads it.

## What to do, in this order

1. **Read the rows.** Start from round 09's D04 and D06 row descriptors, scenarios and requests, and from C6's source
   for the room authority, the supply, the loader, the tank and the frozen batch. List the server state that a
   readback can check before and after a restart. Cite files and lines in `authoring-w534/STATE.md`. Never plan to
   force a state with NBT, a debug command or a test hook.
2. **D04 as a whole row**, steps 1 to 8 in order, on one copied world:
   - Before the first save and stop, after step 6: read back and frame the closed room's authority, the client's
     oxygen feedback, the supply and its resources, the effective tags and the room's owner.
   - Save, stop and restart the same copy (step 7). Make the same readbacks and frames, and compare them with the
     ones before the stop.
   - Repeat for a second restart (step 8). The oracle is no reset and no stale protection.
3. **D06 as a whole row**, steps 1 to 8 in order, on one copied world. Use the four sessions of the existing chain,
   run fresh:
   - Immediately after the first restart (step 3) and before the batch completes (step 5), read back and frame the
     loader, the tank, the frozen batch's remaining units, the captured fuel identity, the remainder (823 in the
     existing chain) and the rocket console.
   - Compare them with the state before the stop (step 4). The oracle is no second item consumption, no partial-batch
     loss and no repeated transfer.
   - Then complete the batch (step 5) and run the second restart (step 6) as the row says.
4. **Keep round 10's contracts.** Use round 10's request, screen-assertion, nested-close, qualification-gate and
   restart formats unchanged, with fresh labels only.
5. **Estimate** each new segment's minutes from W532's `TIMING-BASIS.json`, as W527 did.
6. **Check.** Run the dry validator on the new rows, round 10's operator tests against your own copy, and tests of
   your own for the new readbacks. Write `authoring-w534/delivery-inputs.json` with every file, its size and SHA-256.
7. **Record:**
   - the state each readback checks, with its source lines;
   - the rows;
   - every finding;
   - the estimates;
   - the commands you ran;
   - the result of `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.

   Write paths outside Git as code spans, not links.

## Idle priority while round 10 runs

Round 10 records frame times with PresentMon on this machine. Run every Python command at idle priority, for example:

```powershell
$p = Start-Process -FilePath <python> -ArgumentList <arguments> -NoNewWindow -PassThru -RedirectStandardOutput <log>
$p.PriorityClass = 'Idle'; $p.WaitForExit()
```

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Make no change under
  `src/` (frozen at C6, R600), `scripts/campaign_client/` or `scripts/campaign_observe/`.
- Never write inside rounds 01 to 11, the other authoring folders, the planning, analysis or judgment packages. W530
  is running round 10 and W533 is building round 11: never touch their files, processes or the heavy-JVM lock.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
