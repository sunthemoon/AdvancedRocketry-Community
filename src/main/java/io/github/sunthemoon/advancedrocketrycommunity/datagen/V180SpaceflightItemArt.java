package io.github.sunthemoon.advancedrocketrycommunity.datagen;

import com.google.common.hash.Hashing;
import com.google.gson.JsonObject;
import io.github.sunthemoon.advancedrocketrycommunity.ModIdentity;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

/** W603's original indexed icons and their inventory and held-item model bindings. */
public final class V180SpaceflightItemArt implements DataProvider {
    private static final String NS = ModIdentity.MOD_ID;

    // These are the indexed drawings from the sealed W603 art brief, not palette swaps of existing sprites.
    private static final List<Icon> ICONS = List.of(
            new Icon("rocket_fuel_cell", "abcdefgh",
                    new int[] {0x151921, 0x4A525E, 0x828D9C, 0xC4CEDB, 0x8A3619, 0xCC5825, 0xF28D35, 0xFFD573}, new String[] {
                        "................",
                        "......aaaa......",
                        ".....abccda.....",
                        ".....abccda.....",
                        "....aabbbbaa....",
                        "...abbeffebba...",
                        "...acefggfeca...",
                        "...acdfhhfdca...",
                        "...acdfhhfdca...",
                        "...acefggfeca...",
                        "...abbeffebba...",
                        "...aabbccbbaa...",
                        "...abbccccbba...",
                        "....aabbccaa....",
                        ".....aaaaaa.....",
                        "................",
                    }),
            new Icon("satellite_chassis", "abcdefg",
                    new int[] {0x16191F, 0x3D4452, 0x687285, 0x9AA4B8, 0xCCD4E3, 0x7A5520, 0xB8842E}, new String[] {
                        "................",
                        "..aaaaaaaaaaaa..",
                        ".addccccccccbba.",
                        ".adcaaaaaaaacba.",
                        ".adcag..aa..cba.",
                        ".adc.gaabba.cba.",
                        ".adc..abba..cba.",
                        ".adcaabbaaaacba.",
                        ".adcaabba..gcba.",
                        ".adc..abba.gcba.",
                        ".adc.aaabba.cba.",
                        ".adcaaa..aaacba.",
                        ".adcaaaaaaaacba.",
                        ".abbccccccccbba.",
                        "..aaaaaaaaaaaa..",
                        "................",
                    }),
            new Icon("satellite_battery", "abcdefgh",
                    new int[] {0x14181F, 0x38404D, 0x657185, 0x9EABBF, 0x20523B, 0x338C5E, 0x5FD991, 0xB8FFCF}, new String[] {
                        "................",
                        "................",
                        "......aaaa......",
                        ".....abddba.....",
                        "....aabccbaa....",
                        "....addccdda....",
                        "....acbbbbca....",
                        "....aeffffea....",
                        "....afggggfa....",
                        "....afghhgfa....",
                        "....aeffffea....",
                        "....acbbbbca....",
                        "....abbccbba....",
                        ".....aaaaaa.....",
                        "................",
                        "................",
                    }),
            new Icon("large_satellite_battery", "abcdefgh",
                    new int[] {0x14181F, 0x38404D, 0x657185, 0x9EABBF, 0x20523B, 0x338C5E, 0x5FD991, 0xB8FFCF}, new String[] {
                        "................",
                        "...aaaa..aaaa...",
                        "..abddbaabddba..",
                        ".aabccbaabccbaa.",
                        ".addccccccccdda.",
                        ".acbbbbbbbbbbca.",
                        ".aefffaefffafea.",
                        ".afggfafggfagfa.",
                        ".afghfafghfagfa.",
                        ".afggfafggfagfa.",
                        ".aefffaefffafea.",
                        ".acbbbbbbbbbbca.",
                        ".abbccccccccbba.",
                        ".abbbbbbbbbbbba.",
                        "..aaaaaaaaaaaa..",
                        "................",
                    }),
            new Icon("satellite_cargo_hold", "abcdefgh",
                    new int[] {0x17191F, 0x434957, 0x737C8F, 0xA8B2C7, 0xDCE3F2, 0x6E4D23, 0xAD7C36, 0xE3AE52}, new String[] {
                        "................",
                        "...aaaaaaaaaa...",
                        "..addccccccbba..",
                        ".addcaaaaaaacba.",
                        ".adcaeeeeeedcba.",
                        ".adcaeddddddcba.",
                        ".afghaaaaaaahfa.",
                        ".afghaddddcbhfa.",
                        ".afghadccccbhfa.",
                        ".afghadcaacbhfa.",
                        ".adcaeddddddcba.",
                        ".adcaecccccbbba.",
                        ".abbcaaaaaaacba.",
                        "..abbccccccbba..",
                        "...aaaaaaaaaa...",
                        "................",
                    }),
            new Icon("asteroid_drill_module", "abcdefgh",
                    new int[] {0x18181C, 0x3D3F4A, 0x6B7082, 0xA2A9BD, 0xDEE4F5, 0x7A471D, 0xBD7228, 0xF0A83C}, new String[] {
                        "................",
                        "..aaaaaaaaaaaa..",
                        ".addccccccccbba.",
                        ".adcaaaaaaaacba.",
                        ".abbggggggggbba.",
                        "..aafhhhhhhfaa..",
                        "...aabbccbbaa...",
                        "....aadccdaa....",
                        "....abeddcba....",
                        ".....aadcaa.....",
                        ".....abecba.....",
                        "......adca......",
                        "......aeba......",
                        ".......aa.......",
                        ".......aa.......",
                        "................",
                    }),
            new Icon("gas_intake_module", "abcdefgh",
                    new int[] {0x141820, 0x354052, 0x5E6E87, 0x94A6C2, 0xCDE0FA, 0x1D566E, 0x328CA8, 0x6FD4EB}, new String[] {
                        "................",
                        ".aaaaaaaaaaaaaa.",
                        ".aeeddccccddbba.",
                        "..addcaaaacbaa..",
                        "..aeca....cbaa..",
                        "...adca..acba...",
                        "...aeca..cbaa...",
                        "....adcaacba....",
                        "....affggffa....",
                        "...afghhhhgfa...",
                        "...affggggffa...",
                        "....aadccdaa....",
                        "....aadccdaa....",
                        "...aaddccddaa...",
                        "...aaaaaaaaaa...",
                        "................",
                    })
    );

    private final PackOutput output;

    public V180SpaceflightItemArt(PackOutput output) {
        this.output = output;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        Path assets = output.getOutputFolder().resolve("assets/" + NS);
        List<CompletableFuture<?>> writes = new ArrayList<>();
        for (Icon icon : ICONS) {
            String item = "item/" + icon.id();
            JsonObject textures = new JsonObject();
            textures.addProperty("layer0", NS + ":" + item);
            JsonObject model = new JsonObject();
            model.addProperty("parent", "minecraft:item/generated");
            model.add("textures", textures);
            writes.add(DataProvider.saveStable(cache, model, assets.resolve("models/" + item + ".json")));

            byte[] png = V180MaterialArt.png(icon.pixels());
            Path texture = assets.resolve("textures/" + item + ".png");
            writes.add(CompletableFuture.runAsync(() -> {
                try {
                    cache.writeIfNeeded(texture, png, Hashing.sha1().hashBytes(png));
                } catch (IOException exception) {
                    throw new UncheckedIOException(exception);
                }
            }));
        }
        return CompletableFuture.allOf(writes.toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName() {
        return "v1.8 original spaceflight item art";
    }

    private record Icon(String id, String keys, int[] rgb, String[] rows) {
        private int[] pixels() {
            if (rows.length != 16 || keys.length() != rgb.length) {
                throw new IllegalArgumentException("Invalid icon grid or palette for " + id);
            }
            int[] pixels = new int[256];
            for (int y = 0; y < rows.length; y++) {
                if (rows[y].length() != 16) {
                    throw new IllegalArgumentException("Invalid icon row " + y + " for " + id);
                }
                for (int x = 0; x < 16; x++) {
                    char key = rows[y].charAt(x);
                    if (key == '.') {
                        continue;
                    }
                    int paletteIndex = keys.indexOf(key);
                    if (paletteIndex < 0) {
                        throw new IllegalArgumentException("Unknown icon palette key " + key + " for " + id);
                    }
                    pixels[y * 16 + x] = 0xFF000000 | rgb[paletteIndex];
                }
            }
            return pixels;
        }
    }
}
