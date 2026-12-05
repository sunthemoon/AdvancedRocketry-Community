package io.github.sunthemoon.advancedrocketrycommunity.datagen;

import com.google.common.hash.Hashing;
import io.github.sunthemoon.advancedrocketrycommunity.progression.classic.ClassicInventoryAdvancements;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

/** Opaque avionics traces tiled behind the Classic Progress advancement graph. */
public final class V180ClassicProgressArt implements DataProvider {
    private static final int[] RGB = {0x0F1520, 0x141C2B, 0x1B2538, 0x212E44, 0x0B1019};
    private static final String[] TILE = {
            "AAACAAAAAAAAACAA",
            "AAACAAABBBBAAACA",
            "AAACAAABBBBBAAAC",
            "CAAACAABBBBBBAAA",
            "CAAAACAABBBBBAAA",
            "CAAAAACAAAAAAAAA",
            "CAAAAADAAAAAAAAA",
            "ACAAADEDCCCCCAAA",
            "AACAAADAAAAAACAA",
            "AAACAAAAABBBAACA",
            "AAAACAAABBBBBAAC",
            "CAAAACAABBBBBAAA",
            "ACAAAADAAAAAAAAA",
            "AACAADEDCCCAAAAA",
            "AAACAADAAAACAAAA",
            "AAACAAAAAAAACAAA",
    };

    private final PackOutput output;

    public V180ClassicProgressArt(PackOutput output) {
        this.output = output;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        int[] pixels = new int[16 * 16];
        for (int y = 0; y < 16; y++) {
            for (int x = 0; x < 16; x++) {
                pixels[y * 16 + x] = 0xFF000000 | RGB[TILE[y].charAt(x) - 'A'];
            }
        }
        byte[] png = V180MaterialArt.png(pixels);
        ResourceLocation background = Objects.requireNonNull(ResourceLocation.tryParse(ClassicInventoryAdvancements.BACKGROUND),
                "Invalid Classic Progress background");
        var path = output.getOutputFolder().resolve("assets").resolve(background.getNamespace()).resolve(background.getPath());
        return CompletableFuture.runAsync(() -> {
            try {
                cache.writeIfNeeded(path, png, Hashing.sha1().hashBytes(png));
            } catch (IOException exception) {
                throw new UncheckedIOException(exception);
            }
        });
    }

    @Override
    public String getName() {
        return "v1.8 Classic Progress background";
    }
}
