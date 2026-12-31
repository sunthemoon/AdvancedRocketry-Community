# Campaign real-client driver

This Windows driver produces evidence, not a Gate approval. It uses only prepared
isolated official runtimes in launch mode. In attach mode the owner starts and
signs in to each client; the driver never reads a launcher, account file or
process command line, and never starts or terminates an attached client.

## Independent Moon HUD observations

Generate offline requests in a new directory outside the checkout. Pick only the
behaviour under observation; `layout` captures a single prepared frame, while
`f3`, `f1` and `reload` request separate before/after sequences.

```text
python -B -m scripts.campaign_client.hud_scene D:/campaign/moon-zh4 --name zh4 --language zh_cn --scale 4 --width 1920 --height 1080 --observe layout
```

This does not start the game. The output is a single authored case, its ordered
requests (including post-travel load checks), and the required server settings.
Use a fresh isolated K16/v2 copy, a qualified baseline, the ordinary offline test
player and the reserved native launch workflow. Never send the setup to an
attached client or a player's world: it clears the disposable player's inventory.
A prepared server must apply and read back the settings before Java starts.
Check the plan and session with `check_plan` and `session`; retain original
request receipts and native F2 images. Compare each visible value with the
bracketing readings from `measure`, and verify language, effective scale,
visibility and layout on the actual images. The launcher only accepts scales
1–4; do not count a clamped setting as another scale. This scene does not test
production, normal damage, default tank capacity or restart continuity.

## Session setup

Create a session JSON outside Git. Paths are absolute or relative to that JSON.
The cell follows schema 1 and identifies Forge 47.4.10 or 47.4.23, its isolated
runtime, server and client template, candidate path/SHA-256 and optional JEI
path/SHA-256. The candidate must occur exactly once in both mods directories.
JEI is detected only from `[[mods]]` declarations in each JAR's `mods.toml`,
including renamed JARs. Optional dependencies and filenames do not establish
that JEI is installed. Metadata is limited to 1 MiB and 256 mod declarations.

Schema 1 accepts the original fields or the extended manifest with both `mods`
and `server_forge_args`. The extended manifest's `mods.server` and `mods.client`
arrays contain 1–256 `{path, sha256}` records each, covering exactly the JARs in
that side's mods directory. Each recorded file must exist within the cell and
match its hash; candidate and JEI records must identify listed client files.
`server_forge_args` uses the same record format and must identify the selected
server's `libraries/net/minecraftforge/forge/1.20.1-<forge>/win_args.txt` with its
matching hash. The runtime input may remain outside the cell. Paths resolve
relative to `cell.json`; unknown fields, partial extensions and other schema
versions are refused.

Example disposable single-client dedicated-server session:

```json
{
  "schema_version": 1,
  "mode": "launch",
  "cell": "cell.json",
  "run_dir": "round-01",
  "java": "C:/Program Files/Java/jdk-17/bin/java.exe",
  "singleplayer": false,
  "time_limit_seconds": 1800,
  "input_interval_seconds": 0.05,
  "clients": [{"player_name": "ArceTester1", "language": "en_us", "gui_scale": 2,
               "window_size": [1280, 720]}],
  "server": {
    "online-mode": false, "white-list": false, "enforce-whitelist": false,
    "server-ip": "127.0.0.1", "server-port": 25565,
    "whitelist": [], "ops": [], "jvm_properties": {}, "max_heap": "3G"
  }
}
```

For single-player use `singleplayer: true` with exactly one launch client. Its
copied `saves` directory can contain a prepared world; select it through requests.
`server` actions then type slash commands through chat, only while no screen is
open. Configure chat permission in the fixture. The driver does not infer that
the world is ready from a window appearing. A dedicated round likewise waits for
server readiness, not a successful player join; use log waits and screenshots to
establish that join. No automatic retry hides a failed first connection.

For attach use `mode: "attach"`, `singleplayer: false`. Each client additionally
declares `pid`, `account_label` (an arbitrary owner label), `game_dir`, with the
same expected player name, language, GUI scale and window size. The declared game
directory must have the cell's candidate and JEI state. `logs/latest.log` must
postdate the process and its last `Setting user:` line must match. `options.txt`
must match language and GUI scale. Identity logs are limited to 128 MiB and
options to 64 KiB; copied log snapshots are limited to 512 MiB and 64 KiB per
line. These are disk checks, not proof of unsaved
in-memory settings or cryptographic proof that the directory belongs to that PID;
the owner supplies that binding. `attach.json` records this limitation explicitly.
There must be exactly one visible top-level `GLFW30` window titled `Minecraft...`.
The driver does not bring an attached window to the foreground. Bring the target
window forward before submitting its batch. Batches addressing two input windows
at once are refused; submit each foreground window separately. No client close
action (or batch containing one) is accepted in attach mode. Normal session stop
only stops the server it started.

For online sessions explicitly set all three authentication/whitelist booleans
to true, choose a restricted bind address and port, and provide `whitelist` and
`ops` entries as `{"name":"PlayerName","uuid":"canonical-hyphenated-uuid"}`.
UUIDs must be supplied by the owner. The harness never resolves account names.
Ops get level 4, without player-limit bypass. RCON is always disabled, its old
password is removed, and no RCON connection is made. JVM properties are explicit
string entries in `jvm_properties`. No marker files or test-switch defaults are
invented. Network firewalling remains the operator's responsibility.

The optional `server.max_heap` sets the dedicated server's `-Xmx`, defaulting to
`3G`. Use a positive whole number with an uppercase `M` (MiB) or `G` (GiB) suffix,
such as `4096M`. Values above `8G` / `8192M` are refused. The initial heap stays
`1G` unless the maximum is smaller, in which case both use that smaller value.
Heap configuration is not a change to the campaign's reference-node budgets.

## Empty frame-time baselines

Candidate sessions are unchanged. A session may instead set `"launch_kind": "baseline"`
and point `cell` at a baseline manifest. This is allowed only with `mode: "launch"`,
`singleplayer: true` and one disposable offline client. Omitting `launch_kind` (or
setting it to `"candidate"`) retains the existing candidate-cell validation; neither
kind accepts the other kind's manifest. Unknown launch kinds are refused.

The baseline profiles are `VANILLA_1_20_1`, `FORGE_47_4_10_EMPTY` and
`FORGE_47_4_10_JEI_ONLY`. The last profile contains exactly the campaign's
JEI 15.56.0.205 JAR, not ARCE. Other Minecraft/Forge/JEI versions and arbitrary
clients are not accepted. The baseline manifest is a bounded schema-1 JSON object with exactly:

```json
{
  "schema_version": 1,
  "kind": "baseline",
  "profile": "VANILLA_1_20_1",
  "runtime_root": "runtime",
  "libraries_root": "D:/campaign/isolated-runtime/libraries",
  "assets_root": "D:/campaign/isolated-runtime/assets",
  "client_game_dir": "client",
  "version_files": [
    {"path": "runtime/versions/1.20.1/1.20.1.json", "sha256": "<pinned SHA-256>"},
    {"path": "runtime/versions/1.20.1/1.20.1.jar", "sha256": "<pinned SHA-256>"}
  ],
  "mods": {"path": "client/mods", "entries": [], "sha256": "<SHA-256 of [] followed by LF>"}
}
```

The placeholders above must be replaced with the actual digests; this example is
not a runnable manifest. `baseline.py` pins the Vanilla JSON and JAR SHA-256 values
and the Forge 47.4.10 JSON SHA-256. A Forge manifest additionally inventories
`runtime/versions/1.20.1-forge-47.4.10/1.20.1-forge-47.4.10.json` and
`runtime/forge-47.4.10-installer.jar`. The existing official-runtime verifier checks
the installer's pinned SHA-1 and its embedded version metadata. Forge's patched
client, client-extra and listed Forge runtime libraries are verified against that
installer, not substituted with server outputs. The SRG client JAR at
`net/minecraft/client/1.20.1-20230612.114412/client-1.20.1-20230612.114412-srg.jar`
is separately checked against the campaign runtime's measured SHA-256,
`e2e940fe7ca0a9fba5a5c11ad2cf3e2f7df91bbf51d12af22cdde7af18adc344`,
and included in the receipt's Forge runtime identity. A missing or changed SRG
client is refused. The installer provides no digest for this intermediate;
the pin identifies this campaign's bytes, not reproducibility across every
installation. No installer is run.

Version files and the client template must be inside the manifest's directory.
Baseline run directories must be disjoint from that entire profile directory,
not just its client/runtime subdirectories. Keep live runs outside archived
evidence packages as well.
The version tree accepts only the inventoried files and their parent directories.
The client template contains exactly five directories: `mods`, `config`,
`defaultconfigs`, `resourcepacks`, `saves`. They are all empty except for the
JEI-only profile's `mods/jei-1.20.1-forge-15.56.0.205.jar`. Even a hidden file, non-JAR or empty
subdirectory in one of these folders is refused. Links/junctions are refused.
The mods identity is the canonical empty inventory `[]\n` and its SHA-256, verified
against the actual empty folder, or, for JEI-only, exactly:

```json
{"path":"client/mods","entries":[{"file":"jei-1.20.1-forge-15.56.0.205.jar","sha256":"6b251e60a4719c874da89d750af97aa6498f6f4475e3ae79cb1288c7bf0cb65c","jei":true}],"sha256":"<inventory digest>"}
```

Use `baseline.jei_mods()` for the entries and digest. The digest is SHA-256 of
`json.dumps(entries, sort_keys=True, separators=(",", ":")) + "\n"` encoded as UTF-8.
Both the manifest identity and actual JAR must match the hard pin; updating a
declared hash cannot substitute a different JEI. The JAR's mod metadata must also
declare JEI. At launch only this JAR is copied and its destination is rehashed.
All Forge version, installer and SRG checks apply to both Forge profiles.
No candidate field or launcher/account file is
accepted. Libraries/assets may reference an existing isolated runtime read-only;
ordinary library hashes and the asset index are checked against official metadata.
Asset objects themselves are not rechecked at launch or included in the READY
identity. Prepare and inventory all referenced objects, then verify them against
the dependency inventory before a live capture; an intact index alone does not
establish unchanged textures, sounds or language files.

At launch the driver revalidates the manifest, version files, Forge runtime outputs
and template inputs before creating its disposable game directory. It copies no saves,
configuration, resource packs or launcher data (only the pinned JAR for JEI-only).
With no pairing it writes the same new
`saves/baseline/level.dat` with vanilla-only dimension generators, fixed seed 0,
creative/peaceful mode and a structure-free plains superflat Overworld (bedrock,
two dirt layers, grass). Mob spawning, weather and daylight progression are off.
There are initially no chunks, entities or imported mod data. `--quickPlaySingleplayer
baseline` asks the client to generate and enter this new world. Every session uses
a new directory and cannot reuse an earlier baseline world.

### Pair a fresh world with a candidate's metadata

A baseline session may add this optional top-level field, with a relative or
absolute path to the candidate world's **level.dat**, not to a copied save:

```json
"paired_world": {"path": "candidate-world/level.dat", "sha256": "<SHA-256 of that level.dat>"}
```

The pin identifies exactly the metadata bytes consumed, not a whole-world/chunk
digest. `check` validates the pin and bounded NBT without writes or processes;
launch rechecks it before creating the disposable game. Run directories cannot
overlap the source world. Candidate sessions cannot use this field. Omitting it
preserves the original flat seed-0 behavior; null or partial pairings are errors.

Pairing copies the seed, generate-features/bonus-chest flags, and complete typed
Overworld generator definition. It also copies spawn XYZ/angle, Time/DayTime,
all supplied vanilla game rules, weather/timers, difficulty/lock and world-border
settings. Available optional fields are copied without retyping; otherwise the
fresh-world defaults apply. Required spawn XYZ,
times, game rules, generation flags and DataVersion must exist and have the
correct NBT types. If saved `Player` metadata is present, its Overworld `Pos`,
`Rotation` and `Dimension` are copied into a fresh creative flying player. No
inventory, effects, UUID, capabilities or other player data is copied.
Without `Player`, only the spawn inputs are available: the receipt explicitly
states that there is no saved player camera. The operator must stage the same
capture camera on both sides; a spawn is not a measured viewpoint match.

This deliberately supports only verified vanilla 1.20.1 inputs:

- Built-in `minecraft:overworld` dimension type; plains flat generation with
  air/bedrock/dirt/grass_block/stone/water layers, positive heights totaling at
  most 384, boolean lakes/features and absent or empty structure overrides.
- Named overworld/large_biomes/amplified noise settings with the built-in
  overworld multi-noise preset. Inline/custom noise settings and biome lists,
  other generator forms and extra generator fields are refused, even if their
  names begin with `minecraft:`. No generator is approximated or replaced.
- Known vanilla boolean/integer game rules only; unsupported values, unknown
  rules, incorrect types, missing required fields, nonfinite state, non-Overworld
  or malformed/out-of-range saved viewpoints, other DataVersions and invalid,
  oversized or linked NBT inputs are named refusals.
- Source enabled packs may be vanilla and the known campaign Forge/ARCE mod
  packs. External/file packs and other mod packs are refused because their
  generation overrides cannot be reproduced. Those campaign mod packs and
  every source modded dimension are **excluded**, not copied. The output always
  enables only `vanilla` and contains only the three vanilla dimensions.

Only a new `level.dat` is written. Source regions, block entities, entities,
datapacks and arbitrary mod/root metadata are never read into the baseline.
This reproduces generation inputs, not authored terrain or modded scenes.
The bounded reader limits compressed and decoded NBT to 4 MiB, depth to 64 and
tag count to 262,144. No source file is written.

The same `summary.json` READY receipt, client PID/window/launch timestamp, process
ownership, input identity verification and cleanup apply as for candidate launches.
Baseline receipts additionally contain `launch_kind`, the manifest/version/mods
identity, verified Forge runtime hashes, and the client's process creation identity
and disposable game directory. `candidate_sha256` is null; `forge` is null for
Vanilla, `47.4.10` for either Forge profile; `jei` is true only for JEI-only.
Paired receipts add `paired_world` with the level.dat pin, seed, copied state,
generator and viewpoint availability. This preserves the fields used by
the frame-time capture adapter. READY still means the window was found, not that
world loading, visuals or a performance Gate passed.

The first live night must confirm Quick Play actually enters the new world without
recovery/experimental/datapack dialogs, the expected version/loader and exact mods,
the new log's offline player/PID creation/window binding, and the generated scene,
seed/generator/spawn/time/rules and matched camera/options. For JEI-only confirm
JEI actually loads without ARCE, exposes its normal UI and creates configuration
only in the disposable directory. Check logs and native screenshots, then verify owned
process cleanup and source preservation. Only then perform warm-up and PID-scoped
PresentMon captures under the campaign's existing rules. No live success, frame-rate
comparison or Gate approval follows from offline preparation alone.
Pairing does not manufacture W491 comparison keys: machine/GPU/driver,
resolution/window mode/effective GUI scale/graphics/vsync/FPS cap, actual
viewpoint and sampling plan still need independently matched live observations
and two distinct baseline captures. Client options are not in `level.dat`.

Pure Linux-compatible regression tests (no Java, Windows calls or downloads):

```bash
python -B -m unittest discover -s tests -p 'test_campaign_client_baseline.py' -q
python -B -m unittest discover -s tests -p 'test_campaign_client_paired_baseline.py' -q
python -B -m unittest discover -s tests -p 'test_campaign_client*.py' -q
```

## Commands

```powershell
python -B scripts/run_campaign_client_session.py check D:/campaign/session.json
python -B scripts/run_campaign_client_session.py session D:/campaign/session.json --jvm-lock D:/GitHub/ARCE-Task-Evidence/locks/heavy-jvm
python -B scripts/run_campaign_client_session.py request D:/campaign/round-01 '@D:/campaign/ops.json' --mode attach --players PlayerName
python -B scripts/run_campaign_client_session.py frames D:/campaign/presentmon.csv --pid 1234 --threshold-ms 50 --output D:/campaign/frames.json
```

`check` never probes processes or starts Java. Do not run `session` while another
campaign owns the heavy-JVM lock. It atomically refuses a busy lock, never breaks
it, requires 10 GiB free on system/run drives, and uses a fresh run directory.
Lock release happens only after cleanup. If process cleanup fails the copies and
lock must be retained for operator recovery. Run copies are disposable; source
worlds and prepared cells are not modified. Keep restart worlds as separately
prepared inputs before a round; temporary server/client copies are removed.

## File-drop protocol and bounds

Write a complete UTF-8 JSON object to `requests/<id>.tmp`, then rename to `.json`:

```json
{"id":"check-screen","ops":[{"op":"key","player":"PlayerName","key":"F3"},{"op":"screenshot","name":"debug-screen"}]}
```

The request helper accepts the old JSON list of operations or `@file`, and waits
for its result. Limits: 256 KiB per request, 1–200 actions, 10,000 files per round,
two clients, 6 hours maximum including startup, at least 50 ms between individual
input messages, text length 256, waits up to 300 seconds, sleeps up to 120 seconds.
Cleanup has bounded process-stop grace periods after the input deadline.

Actions: `key`, `keydown`, `keyup`, `combo` (`keys`), `text`, `click`, `move`,
`scroll` (`x`, `y`, `notches`), `resize`, `screenshot` (`name`), `sleep`, `server`
(`command`, optional `wait`), `client_wait` (`pattern`, optional `start_at`),
`status`, `close_client` (launch only), `stop`, and the gates `require`, `require_screen`,
`close_screen` and `expect_log` described below. Optional `player`, `hold`, `settle`,
`timeout` and `tail` apply where accepted by the parser. Unlike the untracked
driver, log wait strings are literal substrings, not regexes: convert historical
regex batches before reuse. This avoids unbounded regex evaluation inside a timed
session. Key names include A–Z, 0–9, F1–F12, arrows, CTRL, SHIFT, ENTER, ESC,
SPACE, TAB, BACK, HOME, END, DELETE and SLASH; numeric virtual keys are also allowed.
Pointer coordinates are client pixels; scroll is converted to screen coordinates.
Pair held keys with `keyup`. If an attach target loses focus, even releases are
refused; the owner must release such keys in Minecraft before continuing.

Results go to `results.jsonl`, `summary.json`, `attach.json` (attach only), and
`evidence/` with native F2 screenshots and redacted logs. Malformed batches are
recorded without executing any action. A `COMPLETE` status alone is not a pass:
inspect failed request counts and cleanup errors. All output serialization and
copied/streamed logs mask access-token, client-ID and XUID fields. Do not put
credentials in session or request files; redaction is not an invitation to
collect them. Startup failures also clean up every owned process tree. Suspended
creation and per-process Windows jobs prevent descendants escaping ownership.

## Gates

Four actions let a request check the state it depends on before it acts. They exist because a
request whose actions all succeed can still have acted on the wrong state (a closed screen, a dead
player, a missing rocket).

- `require` (`command`, `expect`, optional `attempts` 1–60, `interval` 0.05–30 s, `timeout` 0.01–30 s
  per attempt): sends the command and waits for a reply line that contains `expect` (a literal
  substring) among the lines written after the command. It repeats the command, never an input, so
  use a readback such as `data get`. One action may wait at most 300 seconds in total.
- `require_screen` (`open`: true or false, optional `timeout` up to 30 s): waits until Minecraft
  shows the pointer (a container screen, chat, a menu or the death screen) or has captured it.
- `close_screen` (optional `timeout`): sends ESC only when a screen is open, and then requires it
  to close. With no screen open it sends nothing, because ESC would open the Game Menu.
- `expect_log` (`pattern`, optional `timeout` up to 300 s): waits for a server line (the client log
  in an integrated world) written since this request began, for outcomes that follow a click.

When a gate is not met the request stops there: its remaining actions are not sent, its result
carries `PRECONDITION_FAILED: ...` (or `EXPECTATION_FAILED: ...` for `expect_log`), it counts as a
failed request, and `summary.json` counts it in `precondition_failures`. Later requests still run.

The screen state is read from the pointer clip that GLFW sets while the game holds the pointer;
the window must be in front. Only when the clip equals the virtual desktop and is inside the client
(so clipping cannot distinguish capture from release) does the driver also read Win32 `GetCursorInfo`:
hidden (`flags == 0`) means captured, showing (`CURSOR_SHOWING == 1`) means released. GLFW's Windows
disabled-cursor mode hides the cursor with `SetCursor(NULL)` and clips it to the client; normal mode
restores the cursor image and removes that clip (see `updateCursorImage`, `disableCursor` and
`enableCursor` in `glfw/glfw`, tag `3.3.8`, `src/win32_window.c`). Missing, suppressed or unknown
visibility, a hidden cursor without the full client clip, or a foreground/clip change during this
read refuses the request. `WindowFromPoint` at the returned `ptScreenPos` must also be exactly the
game window; another window or no window is refused. The fallback only reads state; it sends no
input. All other clip decisions
are unchanged, including fullscreen on one monitor of a larger desktop. `status` reports the same
reading as `pointer_captured` (null when the window is not in front or the reading is undecidable).

In launch mode the driver brings its disposable client to the front before each input. When Windows
refuses that to a session started without a console window, the driver first shares the foreground
thread's input queue for the call, and as a last resort sends one synthetic Alt tap, the only
desktop-wide input it sends for that purpose. Attach mode never does either: the owner brings the
window forward.

Shift (`SHIFT`, or virtual keys 160 and 161) is the one key sent through the system input queue
instead of a window message, in both modes: GLFW polls the real state of the Shift keys and releases
one it has only seen in a message, so a posted Shift never holds and a sneak-and-use arrives as a plain
use. It is pressed only while the target window is in front, and a release is always sent, including
at cleanup. Pair every `keydown` of Shift with a `keyup` in the same request; a session killed between
the two would leave Shift pressed on the desktop until the next physical Shift press.

## Other session options

- A launch client may set `"pause_on_lost_focus": true`; the disposable `options.txt` then gets
  `pauseOnLostFocus:true`. The default stays false, because an unattended integrated world would
  pause whenever another window takes the focus. Attach clients keep their own options.
- `session --lock-label <name>` sets the words before `pid=` in the lock's `owner.txt` (letters,
  digits, dots, underscores and hyphens, at most 64). The default is `campaign-<run directory name>`,
  so another worker reading the lock can tell which round holds it.
- A fixture's request files are `{id, ops}` objects. Copy them into `requests/` by the file-drop
  protocol above (`.tmp`, then rename), which keeps their ids. The `request` command is for a bare
  list of actions and gives it a generated id.

The frame analysis subcommand reads existing PresentMon CSVs, does not install
or start a capture tool, and requires an explicit threshold and PID/name filter.
Its output includes all metric definitions, including summed matched-frame
duration, nearest-rank P99, slowest-ceiling-1% mean and first-stall start time.
Do not combine unrelated swap chains or captures when comparing FPS.
