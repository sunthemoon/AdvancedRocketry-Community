"""Generate independent Moon HUD requests for the disposable campaign client."""

import argparse
from dataclasses import dataclass
from datetime import datetime
import json
from pathlib import Path
import re

from .protocol import validate_request

PLAYER = "ArceTester1"
MOD = "advancedrocketrycommunity:"
MOON = MOD + "moon"
SLOTS = (("feet", "boots"), ("legs", "leggings"), ("chest", "chestplate"), ("head", "helmet"))
PRESET = {"equipment.classicEnabled": True, "OXYGEN.vacuumDamage": 0.0, "OXYGEN.suitTankCapacity": 4}
TANK = "Inventory[{Slot:102b}].tag.arce_space_suit_oxygen.oxygen_units"
OBSERVATIONS = {
    "layout": ("layout",),
    "f3": ("f3-before", "f3-debug", "f3-after"),
    "f1": ("f1-before", "f1-hidden", "f1-after"),
    "reload": ("reload-before", "reload-after"),
}


def ensure(condition, message):
    if not condition:
        raise ValueError(message)


@dataclass(frozen=True)
class Cell:
    name: str
    language: str = "en_us"
    scale: int = 3
    width: int = 1280
    height: int = 720

    observations: tuple[str, ...] = ("f3", "f1", "reload")

    def __post_init__(self):
        ensure(re.fullmatch(r"[a-z][a-z0-9]{0,9}", self.name), "Invalid lane")
        ensure(all(type(n) is int for n in (self.scale, self.width, self.height)), "Integer display settings required")
        ensure(self.language in ("en_us", "zh_cn") and 1 <= self.scale <= 4
               and max(640, 320*self.scale) <= self.width <= 3840
               and max(480, 240*self.scale) <= self.height <= 2160, "Display cell not available")
        ensure(self.observations and len(set(self.observations)) == len(self.observations)
               and set(self.observations) <= OBSERVATIONS.keys(), "Invalid observations")

    @property
    def label(self):
        # The campaign's scene adapter applies its suit settings to the j14-w596 prefix.
        return "j14-w596-w623-" + self.name

    @property
    def settings(self):
        return dict(language=self.language, scale=self.scale, width=self.width, height=self.height)

    @property
    def states(self):
        return tuple(state for name in self.observations for state in OBSERVATIONS[name])


def case(cell, scenario):
    return dict(label=cell.label, settings=cell.settings, world="K16/v2/world", seal="K16/v2/SHA256SUMS.txt",
                requires_baseline_smoke=True, fixture_mod=False, recipe="authored", args=[str(scenario)],
                save_world=False, execution_ready=True)


def server(command, **fields):
    return dict(op="server", command=command, **fields)


def read(command, expect):
    return dict(op="require", command=command, expect=expect, attempts=3, interval=.5, timeout=1)


def data(field, expect="", condition=""):
    return read(f"{condition}data get entity {PLAYER} {field}", "data: " + expect)


def stock(slot, item, count):
    return f' if data entity {PLAYER} Inventory[{{Slot:{slot}b,id:"{MOD}{item}",Count:{count}b}}]'


SUIT = "".join(stock(100+i, "space_suit_"+piece, 1) for i, (_, piece) in enumerate(SLOTS))
SURVIVAL = f" if entity @a[name={PLAYER},gamemode=survival,limit=1]"
ON_MOON = (f"execute in {MOON} positioned 30.5 150 30.5"
           f" if entity @a[name={PLAYER},gamemode=survival,distance=..0.04,limit=1]" + SUIT + " run ")


def loaded(dimension, block):
    return read(f"execute in {dimension} if loaded {block} run say W481_GROUP_LOADED", "W481_GROUP_LOADED")


def groups(cell):
    """Authored operations with load guards inline, not a restart or terrain queue."""
    def group(name, ops):
        return dict(id=cell.label+"-"+name, ops=ops)

    prep = [dict(op="close_screen"), server("gamemode spectator "+PLAYER),
            server(f"execute in minecraft:overworld run tp {PLAYER} 4.5 150 4.5 0 0", settle=1),
            loaded("minecraft:overworld", "4 150 4"), server("clear "+PLAYER)]
    for where, piece in SLOTS:
        prep.append(server(f"item replace entity {PLAYER} armor.{where} with {MOD}space_suit_{piece}"))
    prep += [server(f"item replace entity {PLAYER} hotbar.4 with {MOD}oxygen_canister 2"),
             server("gamemode survival "+PLAYER, settle=.5), dict(op="key", key="5"),
             data("SelectedItemSlot", "4", "execute"+SURVIVAL+SUIT+stock(4, "oxygen_canister", 2)+" run ")]
    for units in (1000, 2000):
        prep.extend([dict(op="click", x=cell.width//2, y=cell.height//2, right=True, settle=.5), data(TANK, str(units))])
    prep += [dict(op="key", key="9"),
             server(f"execute in {MOON} run tp {PLAYER} 30.5 151 30.5 0 0", settle=2),
             loaded(MOON, "30 151 30"), data("Dimension", '"'+MOON+'"', ON_MOON), data("playerGameType", "0"),
             data("Pos"), data("Rotation"), data(TANK), dict(op="sleep", seconds=11)]
    result = [group("equip", prep)]
    for state in cell.states:
        ops = []
        if state in ("f3-debug", "f3-after", "f1-hidden", "f1-after"):
            ops.append(dict(op="key", key=state[:2].upper(), hold=.08, settle=.8))
        if state == "reload-after":
            ops += [dict(op="combo", keys=["F3", "T"]), dict(op="sleep", seconds=12)]
        ops += [dict(op="require_screen", open=False, timeout=5), data("Pos", condition=ON_MOON), data("Rotation"),
                data(TANK), dict(op="screenshot", name=cell.label+"-"+state), data(TANK),
                data("Pos", condition=ON_MOON), data("Rotation"), dict(op="status")]
        result.append(group(state, ops))
    for request in result:
        validate_request(request, "launch", [PLAYER])
    return result


def check_plan(cell, scenario, queue, wire):
    # Python equality alone would accept true in place of a numeric input.
    def canonical(value):
        return json.dumps(value, sort_keys=True, allow_nan=False)

    ensure(canonical(queue) == canonical([case(cell, scenario)]), "Not an isolated K16 launch")
    ensure(canonical(groups(cell)) == canonical(wire), "Changed equipment, reads, order or action")


def session(cell, spec, preset):
    ensure(spec["mode"] == "launch" and not spec["singleplayer"] and spec["server"]["ops"] == []
           and spec["server"]["server-ip"] == "127.0.0.1" and not spec["server"]["online-mode"]
           and spec["clients"] == [dict(player_name=PLAYER, language=cell.language, gui_scale=cell.scale,
                                         window_size=[cell.width, cell.height])], "Wrong profile or privileges")
    ensure(preset["actual"] == preset["expected"] == PRESET and preset["before_java"]
           and preset["label"] == cell.label, "Unverified scene preset")


def measure(cell, state, outputs):
    """Check frame identity and bracketing receipts; actual pixels still require review."""
    ensure(state in cell.states, "Unknown observation")
    expected = next(g for g in groups(cell) if g["id"] == cell.label + "-" + state)
    ensure(len(outputs) == len(expected["ops"]), "Incorrect frame receipt count")
    _, pos, rot, start, shot, end, last, facing, status = outputs[-9:]

    def receipt(obj):
        ensure(obj["precondition"] == "MET" and "data: " in obj["receipt"], "Unverified server read")
        return obj["receipt"].split("data: ", 1)[1]

    ensure(receipt(pos) == receipt(last) == "[30.5d, 150.0d, 30.5d]" and
           receipt(rot) == receipt(facing) == "[0.0f, 0.0f]", "View changed")
    high, low = int(receipt(start)), int(receipt(end))
    times = [datetime.fromisoformat(action["t"]) for action in (start, shot, end)]
    ensure(0 < low <= high <= 2000 and high-low <= 2, "Missing or inconsistent oxygen supply")
    ensure(shot["source"] == "native Minecraft F2 screenshot" and shot["file"] == cell.label+"-"+state+".png"
           and times[0] < times[1] < times[2] and status["size"] == [cell.width, cell.height]
           and status["server_alive"] and status["client_alive"] and status["pointer_captured"], "Unbound frame")
    return dict(state=state, before=high, after=low, time=shot["t"], file=shot["file"], sha256=shot["sha256"])


def write_plan(cell, folder):
    """Write only to a new directory. No client, server, fixture or lock is opened."""
    scenario = folder / "requests.json"
    wire = groups(cell)
    queue = [case(cell, scenario.absolute())]
    folder.mkdir(exist_ok=False)
    for name, value in (("requests.json", wire), ("queue.json", queue), ("settings.json", PRESET)):
        with (folder/name).open("x", encoding="utf-8") as output:
            json.dump(value, output, indent=2)
            output.write("\n")


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("folder", type=Path)
    parser.add_argument("--name", required=True, help="Unique lane suffix, e.g. en3")
    parser.add_argument("--language", choices=("en_us", "zh_cn"), default="en_us")
    parser.add_argument("--scale", type=int, required=True)
    parser.add_argument("--width", type=int, default=1280)
    parser.add_argument("--height", type=int, default=720)
    parser.add_argument("--observe", nargs="+", choices=OBSERVATIONS, required=True)
    args = parser.parse_args()
    write_plan(Cell(args.name, args.language, args.scale, args.width, args.height, tuple(args.observe)), args.folder)


if __name__ == "__main__":
    main()
