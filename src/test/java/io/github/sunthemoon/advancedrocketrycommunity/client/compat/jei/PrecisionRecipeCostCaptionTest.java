package io.github.sunthemoon.advancedrocketrycommunity.client.compat.jei;

import static org.junit.jupiter.api.Assertions.*;

import com.google.gson.JsonParser;
import io.github.sunthemoon.advancedrocketrycommunity.machine.process.ProcessDefinition;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.junit.jupiter.api.Test;

class PrecisionRecipeCostCaptionTest {
    private static final int LINE_HEIGHT = 9;
    private static final Path LANG = Path.of("src/generated/v1.2/resources/assets/advancedrocketrycommunity_v120/lang");

    @Test void defaultCaptionsFitWithoutAHoverOverride() throws Exception {
        var title = PrecisionRecipeCostCaption.text(ProcessDefinition.MAX_DURATION_TICKS, ProcessDefinition.MAX_ENERGY_PER_TICK);
        var content = assertInstanceOf(TranslatableContents.class, title.getContents());
        assertArrayEquals(new Object[] {72_000, 16_384}, content.getArgs());
        for (String locale : new String[]{"en_us", "zh_cn"}) {
            String format = JsonParser.parseString(Files.readString(LANG.resolve(locale + ".json")))
                    .getAsJsonObject().get(content.getKey()).getAsString();
            String formatted = format.formatted(content.getArgs());
            var caption = Component.literal(formatted);
            var line = PrecisionRecipeCostCaption.fit(caption, PrecisionRecipeCostCaptionTest::width);
            assertEquals(formatted, line.text(), locale);
            assertFalse(line.shortened(), locale);
            assertTrue(PrecisionRecipeCostCaption.overflowTooltip(caption, PrecisionRecipeCostCaptionTest::width,
                    20, 50, LINE_HEIGHT).isEmpty(), locale);
        }
    }

    @Test void longEnglishAndChineseCaptionsKeepTheCompleteValuesAvailable() {
        for (String text : new String[]{
                "Machine processing time 900 ticks, required energy rate 100 FE/t ".repeat(3),
                "所需耗时 900 刻 / 所需能量 100 FE/刻 ".repeat(4)
        }) {
            var caption = Component.literal(text);
            var line = PrecisionRecipeCostCaption.fit(caption, PrecisionRecipeCostCaptionTest::width);
            assertTrue(width(text) > PrecisionRecipeCostCaption.WIDTH);
            assertTrue(line.shortened());
            assertTrue(line.text().endsWith("...") && width(line.text()) <= PrecisionRecipeCostCaption.WIDTH);
            assertEquals(1.0F, line.scale());
            assertSame(caption, PrecisionRecipeCostCaption.overflowTooltip(caption, PrecisionRecipeCostCaptionTest::width,
                    20, 50, LINE_HEIGHT).orElseThrow());
        }
    }

    @Test void hoverStopsAtTheCaptionBoundsWithoutReservingReasonCodeSpace() {
        var caption = Component.literal("900 ticks / 100 FE/t [" + "LONG_".repeat(30) + "CODE]");
        var line = PrecisionRecipeCostCaption.fit(caption, PrecisionRecipeCostCaptionTest::width);
        assertTrue(line.text().startsWith("900 ticks / 100 FE/t"));
        assertEquals(1.0F, line.scale());
        assertTrue(width(line.text()) <= PrecisionRecipeCostCaption.WIDTH);
        for (double[] cursor : new double[][]{{5, 48}, {184.9, 56.9}}) {
            assertSame(caption, PrecisionRecipeCostCaption.overflowTooltip(caption, PrecisionRecipeCostCaptionTest::width,
                    cursor[0], cursor[1], LINE_HEIGHT).orElseThrow());
        }
        for (double[] cursor : new double[][]{{4.9, 48}, {185, 56}, {5, 47.9}, {5, 57}, {5, 61}}) {
            assertTrue(PrecisionRecipeCostCaption.overflowTooltip(caption, PrecisionRecipeCostCaptionTest::width,
                    cursor[0], cursor[1], LINE_HEIGHT).isEmpty());
        }
    }

    private static int width(String text) {
        return text.codePoints().map(cp -> cp < 128 ? 6 : 9).sum();
    }
}
