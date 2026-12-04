package io.github.sunthemoon.advancedrocketrycommunity.datagen;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.github.sunthemoon.advancedrocketrycommunity.ModIdentity;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.imageio.ImageIO;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class V180SpaceflightItemArtTest {
    private static final String NS = ModIdentity.MOD_ID;
    private static final Path ASSETS = Path.of("assets", NS);
    // Independent RGBA digests from the original indexed drawings, before DataGen.
    private static final Map<String, String> PIXEL_DIGESTS = Map.of(
            "rocket_fuel_cell", "99a15bbeb9194c6c0f17c82f9ea605f65a8c059d95a6b2890617e4bfbe0e6f6e",
            "satellite_chassis", "f50f2ede7bf86a283f514c0dd61eaea579fd0bb25eed0f7a00096ffa2aa59e18",
            "satellite_battery", "00c724d2d10196a026b992433bb95cb24570319f9b4f2468cf6b3c317d7f7bdb",
            "large_satellite_battery", "d1e50abc1d2fd21f582cae2d7abfd127800def849174aeb8971296bef4785d8d",
            "satellite_cargo_hold", "1ff390d4a26ed4e3befa942bf0b3f9375e86158671fd87ef902568356914cb6a",
            "asteroid_drill_module", "cb28a3b5d809bbea575875aa92de7c0b8f31cdf202736df06c8797c222c5abac",
            "gas_intake_module", "1263fcb68372180780ec862ac8deb801993c367c12f6925c923c1e1ad79e0748");

    @Test
    void publishesOnlyTheSevenSpecifiedItemModelsAndSprites(@TempDir Path out) throws Exception {
        generate(out);
        Set<Path> expectedPaths = PIXEL_DIGESTS.keySet().stream()
                .flatMap(id -> Stream.of(modelPath(id), texturePath(id)))
                .collect(Collectors.toSet());
        try (var paths = Files.walk(out)) {
            assertEquals(expectedPaths, paths.filter(Files::isRegularFile).map(out::relativize)
                    .collect(Collectors.toSet()));
        }
        for (String id : PIXEL_DIGESTS.keySet()) {
            JsonObject model = JsonParser.parseString(Files.readString(out.resolve(modelPath(id)))).getAsJsonObject();
            assertEquals(Set.of("parent", "textures"), model.keySet(), id);
            assertEquals("minecraft:item/generated", model.get("parent").getAsString(), id);
            JsonObject textures = model.getAsJsonObject("textures");
            assertEquals(Set.of("layer0"), textures.keySet(), id);
            assertEquals(NS + ":item/" + id, textures.get("layer0").getAsString(), id);
        }
    }

    @Test
    void generatedSpritesPreserveEveryOriginalPixel(@TempDir Path out) throws Exception {
        generate(out);
        MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
        for (var sprite : PIXEL_DIGESTS.entrySet()) {
            try (var png = Files.newInputStream(out.resolve(texturePath(sprite.getKey())))) {
                BufferedImage image = ImageIO.read(png);
                assertNotNull(image, sprite.getKey());
                assertEquals(16, image.getWidth(), sprite.getKey());
                assertEquals(16, image.getHeight(), sprite.getKey());
                ByteArrayOutputStream rgba = new ByteArrayOutputStream(16 * 16 * 4);
                for (int y = 0; y < 16; y++) {
                    for (int x = 0; x < 16; x++) {
                        int argb = image.getRGB(x, y);
                        rgba.write(argb >>> 16);
                        rgba.write(argb >>> 8);
                        rgba.write(argb);
                        rgba.write(argb >>> 24);
                    }
                }
                assertEquals(sprite.getValue(), HexFormat.of().formatHex(sha256.digest(rgba.toByteArray())),
                        sprite.getKey());
            }
        }
    }

    @Test
    void runtimeResourcesUseTheNewModelsAndTexturesNotTheirHistoricalCopies(@TempDir Path out) throws Exception {
        generate(out);
        for (String id : PIXEL_DIGESTS.keySet()) {
            compareRuntimeResource(out, modelPath(id));
            compareRuntimeResource(out, texturePath(id));
        }
    }

    private static void generate(Path out) {
        new V180SpaceflightItemArt(new PackOutput(out)).run(CachedOutput.NO_CACHE).join();
    }

    private static void compareRuntimeResource(Path out, Path resource) throws IOException {
        String name = "/" + resource.toString().replace('\\', '/');
        try (var packaged = V180SpaceflightItemArtTest.class.getResourceAsStream(name)) {
            assertNotNull(packaged, name);
            assertArrayEquals(Files.readAllBytes(out.resolve(resource)), packaged.readAllBytes(), name);
        }
    }

    private static Path modelPath(String id) {
        return ASSETS.resolve("models/item/" + id + ".json");
    }

    private static Path texturePath(String id) {
        return ASSETS.resolve("textures/item/" + id + ".png");
    }
}
