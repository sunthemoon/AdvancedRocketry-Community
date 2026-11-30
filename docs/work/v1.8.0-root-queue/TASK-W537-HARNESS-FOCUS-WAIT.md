# TASK W537: let the harness wait out a refused foreground and name its holder

Root: Claude. Date: 2026-11-30. Read [WORKER-RULES](WORKER-RULES.md) first. You are a new session.

| Item | Value |
|---|---|
| Worktree | `D:/GitHub/arce-v180-w510`, on the new branch `codex/v1.8.0-w537` that Root created there from the shared commit named in QUEUE row W537 |
| Decision | Root decision R777 (QUEUE row W537), under the owner's delegation of 2026-11-24 ([OWNER-DECISIONS-20261124](records/OWNER-DECISIONS-20261124.md)) |
| Write scope | `scripts/campaign_client/windows.py`, `scripts/campaign_client/input.py` only if needed, new or changed tests under `tests/` named `test_campaign_client*.py`, and the record `docs/work/v1.8.0-root-queue/records/W537.md` |
| Sources | Round 10's stop F-W530-01 in `D:/GitHub/ARCE-Task-Evidence/final-campaign/c8fa16e16/phase2/authoring-w527/round-10/w530/FAILURES.md` (sealed; read only) and its failure frame `a12-w527-s10-r1/evidence/screenshots/w481-stage-846061f43626992c-failure-0-failure.png`; `scripts/campaign_client/windows.py` (`Windows.focus`) and `scripts/campaign_client/input.py` (`Input.guard`); the existing `tests/test_campaign_client*.py` |
| Python | `D:/python/pyenv/pyenv-win/versions/3.13.15/python.exe -B` |
| Time | Deliver by **16:00** local time on 2026-11-30 |

## Why

Round 10 stopped at 13:55 on 2026-11-30. The empty-Forge baseline was typing a chat command when `Windows.focus` raised
`Windows refused to bring the client window to the front`. All three of its attempts were refused: the direct call,
the shared input queue and the Alt tap. The guard calls `focus` before every key, character and click, so any
moment when another window holds the foreground and Windows refuses to give it back ends the request. Round 10's
remaining 31 segments were lost, and nothing records which window held the foreground.

Every later round uses this code. The fix makes a transient refusal survivable and records its cause.

## What to do

1. **Name the holder.** When a foreground attempt is refused, read the foreground window's handle, owning process ID
   and executable name, the window class and its title (truncated to 80 characters). Keep them on the backend as a
   bounded list of refusal records, each with a monotonic time. Include the last holder in the final error message.
   Never read another process's memory, and never change, close or move another program's window.
2. **Wait, then try again.** After all three attempts are refused, wait and repeat the same three-step sequence. Wait
   0.5 seconds between tries, for at most 30 seconds in total. Return as soon as the client window is the
   foreground. Only when the whole bound passes, raise the same `ValueError` with the holder appended. Keep the rule
   that attach mode never calls `focus`.
3. **No other behaviour changes.** Leave every request, join, capture or scene timeout, every assertion, and the
   order of keys and characters unchanged. Focus is an input precondition, not a test oracle. The wait only lets a
   transient refusal pass before input resumes. Keep the Alt tap as the only desktop-wide input.
4. **Tests**, Linux-safe, with a fake user32/kernel32 that does not load `ctypes.windll`:
   - a refusal that clears on the third try returns without error and leaves three refusal records naming the
     holder;
   - a refusal that never clears raises `ValueError` after the bound with the holder in the message, using an
     injected clock so the test does not sleep 30 seconds;
   - a window that is already in front makes no call to the other mechanisms;
   - the existing guard-per-character behaviour of `Input` is unchanged.
5. **Check:**
   - `python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q`, all passing, with the new count
     stated;
   - `git diff --check`;
   - `python -B scripts/validate_repository.py`, whose `Summary:` line must show `0 failed`.
6. **Record:** the change, the tests, the commands with their results, and what a future refusal will now record.

## Rules

- Do not delete tests, loosen assertions or raise any request, join, capture or scene timeout (AGENTS.md section 5).
  The focus wait is the only new bound. Tracked tests must be Linux-safe.
- No change under `src/` (frozen at C6, R600) or outside the write scope. Start no Minecraft client, server, Gradle
  task, PresentMon or other JVM. Never close, change or block a program you did not start.
- Run Python only as `python -B <script file>` or `python -B -m unittest`. Never pipe a heredoc into `python -`, and
  leave no process running when you finish.
- Commit on the branch in the style of AGENTS.md section 6. Do not push.
- The last line of your answer is the path of the record.
