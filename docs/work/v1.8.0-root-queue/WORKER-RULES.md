# v1.8 implementer rules

These rules apply to every implementer session that Root (Codex) dispatches under
[AGENTS.md section 13](../../../AGENTS.md), including Codex, Claude and `agy`.
Your TASK file adds the specifics; it does not override the repository's safety
or Gate rules. Implementers do not use subagents, workflows or other agents.
For headless `agy` permissions and evidence checks, see AGENTS.md section 12.3.

## Before you start

- Read AGENTS.md sections 3, 5 and 13, your TASK file, and the ADR sections it names.
  Read other documents only when you need them. Do not read the 1,000-line status files
  in full.
- Work only in the worktree named in your TASK. Its branch already exists and is checked
  out. Do not touch the shared tree `D:/GitHub/AdvancedRocketry-Community` or any other
  worktree.
- Do not push, merge, rebase onto another branch, or create worktrees. Do not start other
  agents.

## How to work

- Implement the accepted ADRs directly. Do not write proposals, contracts, review records,
  or sealed evidence packets. Do not wait for a "frozen contract". When an ADR leaves
  something open, choose the most conservative reasonable behaviour, note it in your record,
  and carry on.
- Keep each commit to one logical change, with a message in the style of AGENTS.md
  section 6. Commit as you go. Root reviews the commits, not a final squash.
- Reuse existing code where it fits. Code that exists but is not registered (for example
  `machine/classic/adapter`) is optional. Use it if it helps, and do not rewrite it for its
  own sake.
- New art must be original, for example generated in code like the existing
  `datagen/V180*Art.java` providers. Never copy Minecraft, Mojang or Forge assets. Copy from
  the original Advanced Rocketry repository only when the ledger already lists the file.
- Central files: you may add your own entries to the registry classes (`registry/Mod*.java`),
  the language providers, and the data-generator entry `datagen/BootstrapDataGenerators.java`.
  Do not edit `docs/status/*`, the content ledger, `build.gradle`, `gradle.properties`,
  `.github/`, `AGENTS.md`, or another task's files.
- Historical outputs are immutable. Never edit a file under an older `src/generated/v*` root (anything
  but `src/generated/v1.8`), and never edit a sealed provenance or release-evidence record. To change
  a historical model or resource, write a v1.8 copy from a v1.8 provider and ask Root for the
  `build.gradle` exclusion of the old copy, as W52 did (W49F, 2026-10-14).
- Links in Markdown: link only to files committed in this repository, with relative paths. Write
  anything else (`D:/GitHub/ARCE-Task-Evidence/...`, a file you do not commit, a ZIP you keep
  outside Git) as a code span, and give an artifact's SHA-256 next to it. The strict validator
  rejects absolute and missing link targets (W58, 2026-10-15). Imported upstream assets go
  under `src/imported/v1.8/resources`, never `src/main/resources` (W52F).
- Public documentation: you may read a tool's or library's public documentation or source on the
  web with your built-in search, as W516 read PresentMon 2.6.0's README (R766). Never put a private
  path, name, account, token or evidence content in a query, never download or run what you find,
  and never copy code from it. Name each page you used, with its URL, in your record.
- ADRs: never change a decision. The one exception is when AGENTS.md section 3.3
  requires you to document a protection that refuses saves. Then add a clearly labelled
  implementation note to the ADR and a risk-register entry. Put every other
  clarification in your record.
- Hard rules (AGENTS.md section 5): never delete or weaken a test, an assertion, a timeout
  or a budget to make something pass. A failing test you cannot fix stays failing and goes
  in your record.

## Commands

Run Gradle with `--offline` from your worktree, using `gradlew.bat` in PowerShell.

- **Run freely:** `compileJava`, `test --tests <pattern>`, and other targeted unit tests.
- **Take the machine-wide lock first:** `runData`, `runGameTestServer` and a full `build`.
  These run one at a time on this machine:

  ```powershell
  $lock = 'D:\GitHub\ARCE-Task-Evidence\locks\heavy-jvm'
  $token = "<your TASK id> pid=$PID $([guid]::NewGuid())"
  # cmd's mkdir is atomic: exactly one caller creates the directory, every other gets a non-zero exit code.
  while ($true) { cmd /c mkdir "$lock" 2>$null; if ($LASTEXITCODE -eq 0) { break }; Start-Sleep -Seconds 60 }
  try {
    Set-Content "$lock\owner.txt" "$token $(Get-Date -Format o)"
    .\gradlew.bat --offline runGameTestServer --console=plain
  } finally {
    # Release only the lock this script took: its owner.txt must still start with this script's token.
    $owner = Get-Content "$lock\owner.txt" -ErrorAction SilentlyContinue | Select-Object -First 1
    if ($owner -and $owner.StartsWith($token)) { Remove-Item $lock -Recurse -Force }
  }
  ```

  Never remove a lock that is not yours. A lock older than three hours is not stale while the process named by
  `pid=` in its `owner.txt` is still running: keep waiting. C6's campaign runner holds one lock for a whole
  family, and its cargo-B3-S6 family of 96 native cases holds it for about four hours. If the lock is older than
  three hours and that process is gone, or `owner.txt` names no pid, stop and say so in your record instead of
  breaking it. (Changed by Root on 2026-11-22, R607: at 02:27 W431's runner, W434's launcher and W435 all stopped
  on the three-hour age while C6's live runner held the lock.) (Changed by Root on 2026-10-22: W122 saw
  `New-Item -ItemType Directory` let two scripts take the lock in the same millisecond, and an
  unchecked `finally` remove another script's lock, so three heavy JVMs overlapped for about four
  minutes. Use the atomic `mkdir` and the owner check above.)

  Keep the backslashes in `$lock`. `cmd /c mkdir` rejects a forward-slash path with "The syntax of the command is
  incorrect", and the loop above then reads every attempt as a busy lock. (Added by Root on 2026-11-07: W314's and
  W312's runners waited for hours on a lock they could never take.)

  A script that takes the lock several times in a row (for example one native case at a time) waits at least
  90 seconds after each release before it tries again, so a script that polls once a minute gets its turn.
  The 90 seconds also apply across a restart: a replacement launcher waits at least 90 seconds after the stopped
  launcher's last release before its first attempt, for example by reading that release time from the stopped
  launcher's events. (Added by Root on 2026-11-23, R663: W462's replacement launcher took the lock 59 seconds
  after the stopped launcher released it.)

  If your own launcher stops a heavy step on a timeout, stop the whole process tree (`taskkill /PID <parent> /T /F`)
  and confirm that no `java.exe` of yours is left before you release the lock or delete a world. (Added by Root on
  2026-11-20, R524: W373's launcher killed only the `cmd` parent of `runGameTestServer`, released the lock and
  deleted the world while the JVM ran on for about 25 minutes, so its GameTest result was invalid and another
  worker's heavy step overlapped it.)
  (Added by Root on 2026-10-22, after W132F waited behind W133's back-to-back native cases.)

  Release the lock only in the `finally` of the same script that took it, as above, and run
  that script as a detached process, not as a tool background job (the tool stops those after
  two hours). Never take the lock in one command and remove it in a later one: the tool has
  refused such separate removals (W98's and W109's locks, W106's and W109's GameTest worlds),
  and a left lock stalled every worker until Root removed it (about 80 minutes on 2026-10-20). Delete your
  `build/gametest/world` and export trees in the same script's `finally` for the same reason.

  Start a detached process with no console window: the owner asked on 2026-11-22 ([OWNER-DECISIONS-20261122](records/OWNER-DECISIONS-20261122.md)) that background work keep
  only the main window on screen, and closing such a window stops the process. Launch it through
  `D:/GitHub/ARCE-Task-Evidence/root-queue/tools/hidden_run.py` with pyenv's `pythonw.exe`
  (`pythonw.exe -B hidden_run.py <working directory> <program> [arguments...]`), which runs the program with
  `CREATE_NO_WINDOW` and waits for it, rather than WMI-starting `cmd.exe`, `powershell.exe` or `python.exe`
  directly. A Minecraft client still opens its own window. (Added by Root on 2026-11-23, R626.)
- **runData:** run it once, under the lock, whenever you change data generation. Commit its
  output together with the generator change.
- **Unit tests:** before your final record, run the whole unit suite once (`test`, with no
  `--tests` filter; no lock needed). Targeted runs miss shared checks such as the exact
  configuration count in `CommonConfigTest`.
- **Test isolation:** a new unit test class that touches Minecraft classes (`Level`,
  registries, items) calls `MinecraftBootstrap.initialize()` in a `@BeforeAll`, as the
  existing tests do. Run each new class alone once (`test --tests <Class>`). A class that
  passes only inside the full suite relies on test order.
- **New configuration keys:** a fresh configuration logs one "Incorrect key ... corrected
  from null" warning per new key and section. Give them their own exact expectation in
  `scripts/gametest_expected_log.json`, and exclude their section from the generic rule,
  whose maximum of 99 does not change (see the OXYGEN and ROCKET entries).
- **Pinned totals:**
  - If you add deliberate ERROR expectations to `scripts/gametest_expected_log.json`,
    update the total in `tests/test_check_gametest_log.py`
    (`test_repository_manifest_is_valid`), with a comment naming your additions. Then run
    `python -B -m unittest discover -s tests -p "test_*gametest_log*.py"`.
  - If you add a network channel, update `NetworkProtocolPinTest`'s channel-source count and
    `src/test/resources/network-protocols.txt`.
- **GameTest:** this runs every test (about 700). Run it once at the end, under the lock.
  Then run `python -B scripts/check_gametest_log.py build/gametest/logs/latest.log`.
  - **Host lag on this machine (Root decision R131, 2026-10-28).** With several workers running, a local
    full run can pass every test and still fail the checker only on the `server-overloaded` count ("Can't keep up").
    That alone does not block your later steps, such as native cases.
    - Record the count, and say so in your record.
    - Root pushes your branch, and the hosted regression decides.
    - Every other checker failure, and every test failure, still has to be explained. Never change the checker or
      its limits.
  - If you add a test that deliberately logs ERROR or WARN, add an expectation to
    `scripts/gametest_expected_log.json`, with the test and the reason.
  - If the checker fails on an entry that has nothing to do with your work, record it and
    do not chase it.
- **No GameTest scheduling from inside a scheduled callback:**
  - Never call `helper.onEachTick`, `runAtTickTime`, `runAfterDelay` or `succeedWhen` from
    inside an `onEachTick` or `runAtTickTime` callback.
  - Why: vanilla iterates its fastutil schedule map while it runs those callbacks.
    `onEachTick` inserts one entry per remaining tick, which forces a rehash, and the server
    then crashes with `NullPointerException ... "this.wrapped" is null` in
    `GameTestInfo.tickInternal`. This happened in W21c's hosted run 38353212060. It can pass
    locally by luck.
  - Instead, register one `onEachTick` at test start, and move between steps with a mutable
    state variable.
- **Operator-only NBT:**
  - A block entity that stores an owner, an identity or a retained or guarded root must
    override `onlyOpCanSetNbt()` to return `true`.
  - Test it with an assertion like `ForceFieldGameTests` line 308.
  - Why: otherwise a creative player without operator rights can load any root through an
    item's `BlockEntityTag`. The W17 and W18 reviews both found this gap.
- **Background commands must end by themselves:**
  - Never start an interactive program: a bare `python` or `node` REPL, `tail -F`, or a
    watch loop.
  - Always pass `python` a script or `-c`, and give polling loops a time limit.
  - Why: on 2026-10-12 a worker's background `python` with no console became a REPL that
    printed the same traceback forever. It wrote 24.9 GB into the Claude temp folder and
    filled C:, and Gradle runs on C: then failed.
  - Before `runGameTestServer`, `runData` or a full `build`, check that C: and D: each have
    at least 10 GB free (AGENTS.md section 9). The Gradle home and the temp folders are on
    C:.
  - **A refused cleanup never stops your work.** If the tool policy refuses a delete
    (`rm -rf`, `Remove-Item`), write the exact paths into your record for Root and carry on.
    `runGameTestServer` deletes its own `build/gametest/world` before it starts; running it
    again is normal use, not a way around the refusal.

## When you finish

1. Write `docs/work/v1.8.0-root-queue/records/<TASK id>.md`, in full sentences and short.
   It covers:
   - what was done, with commit SHAs;
   - files changed by area;
   - each command you ran and its result (pass/fail counts);
   - the ADR choices you made where the ADR was open;
   - what is not done;
   - known risks.
2. Commit the record.
3. Make the last line of your final answer the record path.

If you are blocked before finishing, still write and commit the record, saying what blocks
you.
