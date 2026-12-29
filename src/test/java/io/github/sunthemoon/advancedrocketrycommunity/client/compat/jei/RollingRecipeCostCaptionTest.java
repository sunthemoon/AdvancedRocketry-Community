package io.github.sunthemoon.advancedrocketrycommunity.client.compat.jei;

import static org.junit.jupiter.api.Assertions.*;

import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.junit.jupiter.api.Test;

class RollingRecipeCostCaptionTest {
    private static final RecipeCostCaption COST = RecipeCostCaption.ROLLING;
    private static final Path RESOURCES = Path.of("src/generated/v1.2/resources");

    @Test void generatedIronBarsCostFitsInBothLanguages() throws IOException {
        var recipe = JsonParser.parseString(Files.readString(RESOURCES.resolve(
                "data/advancedrocketrycommunity/recipes/rolling_iron_bars.json"))).getAsJsonObject();
        var caption = RecipeCostCaption.text(recipe.get("processing_time").getAsInt(),
                recipe.get("energy_per_tick").getAsInt());
        var content = assertInstanceOf(TranslatableContents.class, caption.getContents());
        assertEquals("jei.advancedrocketrycommunity.process_cost", content.getKey());
        assertArrayEquals(new Object[]{100, 20}, content.getArgs());
        for (String locale : new String[]{"en_us", "zh_cn"}) {
            var lang = RESOURCES.resolve("assets/advancedrocketrycommunity_v120/lang/" + locale + ".json");
            var format = JsonParser.parseString(Files.readString(lang)).getAsJsonObject().get(content.getKey());
            var localized = Component.literal(format.getAsString().formatted(content.getArgs()));
            assertSame(localized, COST.display(localized, RollingRecipeCostCaptionTest::width), locale);
            assertTrue(COST.overflowTooltip(localized, RollingRecipeCostCaptionTest::width, 5, 37, 9).isEmpty(), locale);
        }
    }

    @Test void longTranslationsAreShortenedOnlyOnTheCard() {
        for (String format : new String[]{"%s t / %s FE/t t /  FE/t t /  FE/t",
                "耗时 %s 刻 / %s FE/刻 耗时  刻 /  FE/刻 耗时  刻 /  FE/刻"}) {
            var caption = Component.literal(format.formatted(100, 20));
            var line = COST.fit(caption, RollingRecipeCostCaptionTest::width);
            assertTrue(line.shortened());
            assertEquals(1.0F, line.scale());
            var shown = COST.display(caption, RollingRecipeCostCaptionTest::width).getString();
            assertTrue(shown.endsWith("...") && width(shown) <= COST.width());
            assertSame(caption, COST.overflowTooltip(caption, RollingRecipeCostCaptionTest::width,
                    140.99, 45.99, 9).orElseThrow());
        }
    }

    @Test void onlyOverflowWithinTheCostRowHasATooltip() {
        assertEquals(146, COST.cardWidth());
        assertEquals(55, COST.bottomLimit());
        assertEquals(136, COST.width());
        var exact = Component.literal("x".repeat(136));
        var over = Component.literal("x".repeat(137));
        assertSame(exact, COST.display(exact, String::length));
        assertTrue(COST.overflowTooltip(exact, String::length, 5, 37, 9).isEmpty());
        assertSame(over, COST.overflowTooltip(over, String::length, 5, 37, 9).orElseThrow());
        for (double[] pos : new double[][]{{4.99, 37}, {141, 37}, {5, 36.99}, {5, 46}, {33, 10}}) {
            assertTrue(COST.overflowTooltip(over, String::length, pos[0], pos[1], 9).isEmpty());
        }
        assertFalse(COST.contains(5, 55, 20));
    }

    private static int width(String text) {
        return text.codePoints().map(cp -> cp < 128 ? 6 : 9).sum();
    }
}
