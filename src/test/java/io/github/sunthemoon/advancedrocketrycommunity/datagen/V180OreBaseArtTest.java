package io.github.sunthemoon.advancedrocketrycommunity.datagen;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Map;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;

class V180OreBaseArtTest {
    private static final Path ASSETS = Path.of("src", "generated", "v1.8", "resources", "assets",
            "advancedrocketrycommunity");
    private static final String NS = "advancedrocketrycommunity:";
    private static final Map<String, String> OVERLAYS = Map.of(
            "stone_ore", "ore_overlay",
            "stone_crystal_ore", "crystal_ore_overlay",
            "deepslate_ore", "ore_overlay",
            "deepslate_crystal_ore", "crystal_ore_overlay");

    @Test
    void oreTemplatesUseFourDistinctOpaqueModSpritesAndPreserveTheirOverlay() throws IOException {
        Map<String, int[]> textures = V180OreBaseArt.textures();
        assertEquals(OVERLAYS.size(), textures.size());
        var seen = new HashSet<String>();
        for (var template : OVERLAYS.entrySet()) {
            String name = "block/material/" + template.getKey();
            var modelPath = ASSETS.resolve("models/" + name + ".json");
            var model = JsonParser.parseString(Files.readString(modelPath)).getAsJsonObject();
            assertEquals(NS + "block/material/tinted_ore", model.get("parent").getAsString(), name);
            var slots = model.getAsJsonObject("textures");
            String base = name + "_base";
            assertEquals(NS + base, slots.get("base").getAsString(), name);
            assertEquals(NS + "block/material/" + template.getValue(), slots.get("overlay").getAsString(), name);

            Path png = ASSETS.resolve("textures/" + base + ".png");
            int[] pixels = textures.get(base);
            assertTrue(pixels != null, base);
            assertEquals(256, pixels.length, base);
            for (int color : pixels) {
                assertEquals(255, color >>> 24, base);
            }
            byte[] encoded = V180MaterialArt.png(pixels);
            assertTrue(seen.add(HexFormat.of().formatHex(encoded)), base + " repeats another tile");
            assertArrayEquals(encoded, Files.readAllBytes(png), base + " matches DataGen output");
            var sprite = ImageIO.read(png.toFile());
            assertEquals(16, sprite.getWidth(), base);
            assertEquals(16, sprite.getHeight(), base);
            assertArrayEquals(pixels, sprite.getRGB(0, 0, 16, 16, null, 0, 16), base);
        }
    }
}
