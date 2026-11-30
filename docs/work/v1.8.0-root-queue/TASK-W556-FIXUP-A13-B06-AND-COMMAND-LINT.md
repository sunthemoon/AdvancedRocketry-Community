# TASK W556: fix A13's and B06's authoring faults and add an offline command check, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w556` that Root created there from the shared commit named in QUEUE row W556 |
| Decision | Root decision R804 (QUEUE row W556), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W547](TASK-W547-E01-ROUTE-AUTHORING.md) applies: literal `require` gates tested through the real matcher, idle priority, no window and no JVM, because W553 runs round 15 now |
| Sources | Round 15 under `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w551/round-15/`, which is still running. Read only these finished session folders: `a13-w551-s0/`, `a13-w553-s0/`, `b06-w551-s0/`, `b06-w553-s0/`; their operator logs `<label>-operator.log`; and the lines of `events.jsonl` that name them. Hash every file you read in your notes, and never read or touch anything else there. Also read round 15's inputs through `w551/delivery-inputs.json` (SHA-256 `319e9bfef6ff9acc4d06128b79c6cabcfe673e5e4b129ebe3995f067bcbc63b7`); W536's package `phase2/authoring-w536/` and [W536](records/W536.md); round 14's sealed D06 evidence (`phase2/authoring-w546/round-14/d06-w546-s0/`) and W551's `w551/D06-ATTRIBUTION.md`; C6's source under `src/` (read only), above all the command registrations (`*Commands.java`) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w556/`, with corrected rows for A13 and B06 (and D06 only if its cause is proved), the command check with its tests, and an `INTEGRATION.md`. Tracked: the record `docs/work/v1.8.0-root-queue/records/W556.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **03:00** local time on 2026-12-01 |

## Why

Round 15's new rows failed on their first native run, and the continue rule then carried the round on to A12:
- **A13:** both attempts failed the staging check `execute in <dimension> if loaded <x> <y> <z> run say
  W481_GROUP_LOADED` (in Space at 8 128 3, then in the Overworld at 281 101 261).
- **B06's first attempt:** the server rejected `arce celestial route advancedrocketrycommunity:earth_moon` as a syntax
  error.
- **B06's retry:** it reached a landed Moon state, then failed `a screen is not open` at `s07-outbound-leave`.

Nothing checks an authored command before a native run, so syntax faults surface only there.

## What to do

1. **A13.** From the evidence, find why the group never reported as loaded: a wrong dimension or coordinates, a
   staging teleport that did not happen, a wait that ended before the chunk loaded, or something else. Cite log lines
   and source. Fix it in A13's rows with a test, or say why the cause stays unproved.
2. **B06.** Correct the route command to the syntax C6 registers, citing `CelestialCommands.java` and
   `PlanetaryRouteCommands.java` lines and the expected reply text. Find why no screen was open at
   `s07-outbound-leave` (for example a screen that closes on landing, or an action that needs a reopen), and fix it
   with a test, or say why it stays unproved.
3. **Offline command check.** Write a tool that builds C6's command tree from its Brigadier registrations in the
   source (the `literal(...)` and `argument(...)` builder chains, with argument types such as resource locations,
   block positions and integers) plus vanilla's commands that the requests use. Check every command in every authored
   request for a matching path and plausible argument shapes. Test it on B06's rejected command, which must fail, and
   on its corrected command, which must pass. Run it over A13, B06, D04, D06, A02, E01, G06, J14, I06, I08 and J19's
   authored requests (`phase2/authoring-w534/`, `w536/`, `w544/`, `w547/`, `w550/`, `w552/`, `w555/`), and list
   every command it rejects, with file and line. Fix the rejected commands only in your own corrected copies of A13
   and B06.
4. **D06.** Read W551's attribution. Only if the sealed evidence proves a scene cause, fix it with a test; otherwise
   leave D06 out.
5. **Check** at idle priority:
   - the dry validator on the corrected rows;
   - round 11's operator tests against your own copy;
   - your tests;
   - the command check over everything in step 3.

   Then **inventory** (`authoring-w556/delivery-inputs.json`).
6. **Record:**
   - each cause with its evidence;
   - the fixes;
   - the command check, with its rejection list for every package;
   - the commands you ran;
   - `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). A fix must match C6's real behaviour,
  never accept a different state. Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Open no window and capture no
  screen. Make no change under `src/`, `scripts/campaign_client/` or `scripts/campaign_observe/`.
- In round 15, read only the files named above, and never touch W553's processes or the heavy-JVM lock. Never write
  inside any round folder, the other authoring folders, the planning, analysis or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
