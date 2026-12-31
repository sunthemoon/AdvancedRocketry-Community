import json
from pathlib import Path
import tempfile
import unittest

from scripts.campaign_client import hud_scene as hud

cell = hud.Cell("en3")
label = cell.label
scene = Path("requests.json")


class Entry(unittest.TestCase):
    def setUp(self):
        self.queue = [hud.case(cell, scene)]
        self.wire = hud.groups(cell)
        self.setup = self.wire[0]["ops"]
        self.session = dict(mode="launch", singleplayer=False,
                            server={"ops":[], "online-mode":False, "server-ip":"127.0.0.1"},
                            clients=[dict(player_name=hud.PLAYER, language=cell.language, gui_scale=cell.scale,
                                          window_size=[cell.width, cell.height])])
        self.preset = dict(actual=dict(hud.PRESET), expected=dict(hud.PRESET), before_java=True, label=label)

    def check(self):
        hud.check_plan(cell, scene, self.queue, self.wire)
        hud.session(cell, self.session, self.preset)

    def test_independent_directory(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)/"scene"
            hud.write_plan(cell, root)
            queue = json.loads((root/"queue.json").read_bytes())
            wire = json.loads((root/"requests.json").read_bytes())
            hud.check_plan(cell, root/"requests.json", queue, wire)
            self.assertEqual(queue[0]["world"], "K16/v2/world")
            self.assertFalse(queue[0]["save_world"])
            self.assertNotIn("world_from", queue[0])
            self.assertEqual(json.loads((root/"settings.json").read_bytes()), hud.PRESET)
            self.assertRaises(FileExistsError, hud.write_plan, cell, root)

    def test_guard_between_travel_and_first_read(self):
        travels = [i for i, op in enumerate(self.setup) if " run tp " in op.get("command", "")]
        self.assertEqual(len(travels), 2)
        for i, target in zip(travels, ("minecraft:overworld if loaded 4 150 4", "moon if loaded 30 151 30")):
            self.assertIn(target, self.setup[i+1]["command"])
            self.assertEqual(self.setup[i+1]["op"], "require")

    def test_layout_needs_no_toggles(self):
        for language in ("en_us", "zh_cn"):
            for scale in range(1, 5):
                case = hud.Cell("only", language, scale, 1920, 1080, ("layout",))
                setup, frame = hud.groups(case)
                self.assertEqual([o["x"] for o in setup["ops"] if o["op"] == "click"], [960, 960])
                self.assertFalse(any(o["op"] in ("key", "combo") for o in frame["ops"]))

    def test_no_clamped_or_unsupported_scale(self):
        for value in (0, 4, 5, 6, True):
            self.assertRaises(ValueError, hud.Cell, "bad", scale=value)
        for selection in ((), ("invalid",), ("f3", "f3")):
            self.assertRaises(ValueError, hud.Cell, "bad", observations=selection)

    def test_no_quarry_or_production(self):
        self.assertNotRegex(str(self.wire).lower(), "mine-|quarry|crafting|pickaxe|smelt|setblock|summon|data merge|give ")
        clicks = [o for g in self.wire for o in g["ops"] if o["op"] == "click"]
        self.assertEqual(len(clicks), 2)
        self.assertTrue(all(o["right"] for o in clicks))
        self.assertEqual([o["key"] for g in self.wire[1:] for o in g["ops"] if o["op"] == "key"],
                         ["F3", "F3", "F1", "F1"])
        self.assertEqual([o["expect"] for o in self.setup if hud.TANK in o.get("command","")],
                         ["data: 1000", "data: 2000", "data: "])

    def test_spliced_action(self):
        self.wire.insert(1, {"id":"mine-1", "ops":[{"op":"click"}]})
        self.assertRaises(ValueError, self.check)

    def test_non_boolean_export_flag(self):
        self.queue[0]["save_world"] = 0
        self.assertRaises(ValueError, self.check)

    def test_missing_suit_piece(self):
        for part,_ in hud.SLOTS:
            with self.subTest(part=part):
                pos = next(i for i,o in enumerate(self.setup) if "armor."+part in o.get("command",""))
                missing = self.setup.pop(pos)
                self.assertRaises(ValueError, self.check)
                self.setup.insert(pos, missing)

    def test_no_moon(self):
        next(o for o in self.setup if " in "+hud.MOON+" run tp " in o.get("command",""))["command"] = "say changed"
        self.assertRaises(ValueError, self.check)

    def test_missing_canister(self):
        self.setup.remove(next(o for o in self.setup if "oxygen_canister 2" in o.get("command","")))
        self.assertRaises(ValueError, self.check)

    def test_no_oxygen_witness(self):
        self.wire[3]["ops"].pop(-4)
        self.assertRaises(ValueError, self.check)

    def test_no_import(self):
        for parent in ("q651", "r17", "private", None):
            self.queue[0]["world_from"] = parent
            self.assertRaises(ValueError, self.check)

    def test_no_export(self):
        self.queue[0]["save_world"] = True
        self.assertRaises(ValueError, self.check)

    def test_no_substitute_world(self):
        self.queue[0]["world"] = "K16/world"
        self.assertRaises(ValueError, self.check)

    def test_mode(self):
        next(o for o in self.setup if "gamemode survival" in o.get("command",""))["command"] = "gamemode creative ArceTester1"
        self.assertRaises(ValueError, self.check)

    def test_not_op(self):
        self.session["server"]["ops"].append(hud.PLAYER)
        self.assertRaises(ValueError, self.check)

    def test_config_drift(self):
        self.preset["actual"]["OXYGEN.suitTankCapacity"] = 1
        self.assertRaises(ValueError, self.check)

    def test_wrong_gui(self):
        self.session["clients"][0]["gui_scale"] = 2 if cell.scale != 2 else 1
        self.assertRaises(ValueError, self.check)

    def test_readbacks(self):
        def data(value,t="0"):
            return dict(t="2026-01-01T00:00:0"+t+"+00:00", receipt="data: "+value, precondition="MET")
        pos = data("[30.5d, 150.0d, 30.5d]")
        rot = data("[0.0f, 0.0f]")
        shot = dict(t="2026-01-01T00:00:02+00:00", source="native Minecraft F2 screenshot", file=label+"-f3-after.png", sha256="0"*64)
        live = dict(size=[cell.width,cell.height], client_alive=True, server_alive=True, pointer_captured=True)
        outputs = [{}, {}, pos, rot, data("150", "1"), shot, data("149", "3"), pos, rot, live]
        self.assertRaises(ValueError, hud.measure, cell, "f3-after", outputs[1:])
        self.assertEqual(hud.measure(cell,"f3-after",outputs)["after"],149)
        for i,value in [(1,data("[0,0,0]")), (7,data("[1.0f, 0.0f]")), (5,data("0","3")),
                        (3,data("148","1")), (3,data("150","4")), (4,dict(shot,file="other.png"))]:
            altered = list(outputs)
            altered[i+1] = value
            self.assertRaises(ValueError, hud.measure, cell, "f3-after", altered)
