# TASK W552: author I06's asset census and I08's screen matrix as whole rows, without starting the game

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w552` that Root created there from the shared commit named in QUEUE row W552 |
| Decision | Root decision R798 (QUEUE row W552), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Rules | Everything in [TASK W547](TASK-W547-E01-ROUTE-AUTHORING.md) applies: literal `require` gates tested through the real matcher, idle priority, no window and no JVM |
| Sources | [W532](records/W532.md) with `planning-w532/STEP-MAP.json` (all I06 and I08 keys) and `planning-w532/ROUND11-PLAN.md` (tasks A22 and A26); [W547](records/W547.md) and [W536](records/W536.md) as models; the step texts in [CAMPAIGN-CHECKLISTS-I](records/CAMPAIGN-CHECKLISTS-I.md) (I06 and I08); the earlier rounds' I06 and I08 sessions, contact sheets and judgments (above all round 08's eight I08 menu sessions and I06's census evidence); round 11's tools and W542's parted video (read and copy only); C6's source and assets under `src/` (read only) |
| Outputs | Outside Git: `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w552/`, with row files, scenarios, requests, scripts, tests and an `INTEGRATION.md`, which Root will add to a later round. Tracked: the record `docs/work/v1.8.0-root-queue/records/W552.md` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **01:00** local time on 2026-12-01 |

## Why

I06 steps 1, 2 and 5 and I08 steps 1, 2 and 3 are open (W532 tasks A22 and A26). I06 needs every new v1.8 asset
category and high-risk entry mapped to a scene or screen and shown in its intended context. I08 needs every new v1.8
screen opened in English and Chinese at GUI scales 2, 3 and 4, and again after resizing and in full screen.

## What to do

1. **Census from C6.** List every new v1.8 asset category and entry (screens, block and item models, textures, OBJ
   or baked models, HUD elements, survey and action banners) from C6's registries and assets. Cite the source files.
   Map each to the scene or screen that shows it in its intended context. Write `authoring-w552/CENSUS.md` with every
   entry and its scene, and say which entries no ordinary context can show.
2. **I06 as a whole row**, steps 1 to 5 in order: frame each census entry in its intended context with the readbacks
   that prove that context (step 2), and keep every frame for the review (step 5). Run steps 3 and 4 as the row has
   them.
3. **I08 as a whole row**, steps 1 to 5 in order:
   - open every new v1.8 screen in English at GUI scales 2, 3 and 4, with hovered tooltips and long recipe and status
     names (step 1);
   - repeat in Chinese (step 2);
   - resize the window and repeat in native full screen with W494's pointer gate (step 3).

   Step 5 is FAIL (the Station Orientation Controller's clipped button signs) and stays FAIL; run it as written.
4. Reuse round 08's I08 sessions where they already open a screen, and add the missing screens and overlays. Use
   ordinary means only. Every reply check is literal and tested through the real matcher.
5. **Estimate**, **check** (dry validator on the new rows, round 11's operator tests against your own copy, your tests,
   at idle priority) and **inventory** (`authoring-w552/delivery-inputs.json`).
6. **Record:**
   - the census;
   - the rows;
   - every finding;
   - the estimates;
   - the commands you ran;
   - `python -B scripts/validate_repository.py` (`Summary:` with `0 failed`).

   A gap is never evidence that C6 cannot reach a state: say which it is.

## Rules

- Do not delete tests, loosen assertions or raise timeouts (AGENTS.md section 5). Tracked tests must be Linux-safe.
- Do not start any Minecraft client, server, Gradle task, PresentMon, `jcmd` or other JVM. Open no window and capture no
  screen. Make no change under `src/`, `scripts/campaign_client/` or `scripts/campaign_observe/`.
- Never write inside any round folder, the other authoring folders, the planning, analysis or judgment packages.
- Never create `baseline-qualification.json` anywhere.
- Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit the record on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
