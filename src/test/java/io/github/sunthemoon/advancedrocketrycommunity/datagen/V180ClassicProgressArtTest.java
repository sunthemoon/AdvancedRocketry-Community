package io.github.sunthemoon.advancedrocketrycommunity.datagen;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import io.github.sunthemoon.advancedrocketrycommunity.ModIdentity;
import io.github.sunthemoon.advancedrocketrycommunity.progression.classic.ClassicInventoryAdvancements;
import io.github.sunthemoon.advancedrocketrycommunity.progression.classic.ClassicInventoryAdvancements.Goal;
import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.List;
import javax.imageio.ImageIO;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class V180ClassicProgressArtTest {
    private static final String TEXTURE = "textures/gui/advancements/backgrounds/classic_progress.png";
    private static final Path ASSET = Path.of("assets", ModIdentity.MOD_ID, TEXTURE);
    // Independent digest of the original indexed drawing, decoded to RGBA.
    private static final String ORIGINAL_PIXELS =
            "a26d5f4480fca8e6d9fa0df5b37d2f7bd8703573ad863d7bfafe49b4a1ab798e";

    @Test
    void rootBackgroundBindsToTheOnlyGeneratedAsset(@TempDir Path out) throws Exception {
        var root = ClassicInventoryAdvancements.files().get(Goal.ROOT.file());
        assertEquals(ModIdentity.MOD_ID + ":" + TEXTURE,
                root.getAsJsonObject("display").get("background").getAsString());
        generate(out);
        try (var paths = Files.walk(out)) {
            assertEquals(List.of(ASSET), paths.filter(Files::isRegularFile).map(out::relativize).toList());
        }
    }

    @Test
    void generatedTilePreservesEveryOpaquePixelAndCheckedInBytes(@TempDir Path out) throws Exception {
        generate(out);
        Path png = out.resolve(ASSET);
        byte[] first = Files.readAllBytes(png);
        assertArrayEquals(Files.readAllBytes(Path.of("src/generated/v1.8/resources").resolve(ASSET)), first);
        generate(out);
        assertArrayEquals(first, Files.readAllBytes(png));
        try (var stream = Files.newInputStream(png)) {
            var image = ImageIO.read(stream);
            assertNotNull(image);
            assertEquals(16, image.getWidth());
            assertEquals(16, image.getHeight());
            var pixels = new ByteArrayOutputStream(16 * 16 * 4);
            for (int y = 0; y < 16; y++) {
                for (int x = 0; x < 16; x++) {
                    int argb = image.getRGB(x, y);
                    assertEquals(0xFF, argb >>> 24);
                    pixels.write(argb >>> 16);
                    pixels.write(argb >>> 8);
                    pixels.write(argb);
                    pixels.write(argb >>> 24);
                }
            }
            var digest = MessageDigest.getInstance("SHA-256").digest(pixels.toByteArray());
            assertEquals(ORIGINAL_PIXELS, HexFormat.of().formatHex(digest));
        }
    }

    private static void generate(Path out) {
        new V180ClassicProgressArt(new PackOutput(out)).run(CachedOutput.NO_CACHE).join();
    }
}
