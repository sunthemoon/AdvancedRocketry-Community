package io.github.sunthemoon.advancedrocketrycommunity.client.compat.jei;

import static org.junit.jupiter.api.Assertions.*;

import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.junit.jupiter.api.Test;

class ClassicRecipeCostCaptionTest {
    private static final Path LANG = Path.of("src/generated/v1.2/resources/assets/advancedrocketrycommunity_v120/lang");
    private static final RecipeCostCaption STANDARD = ClassicJeiLayout.costCaption(ClassicJeiLayout.costY(false));
    private static final RecipeCostCaption CENTRIFUGE = ClassicJeiLayout.costCaption(ClassicJeiLayout.costY(true));

    @Test void laserEtcherUsesTheTranslatedDurationAndRateInBothLanguages() throws Exception {
        var caption = RecipeCostCaption.text(1_200, 600);
        var content = assertInstanceOf(TranslatableContents.class, caption.getContents());
        assertEquals("jei.advancedrocketrycommunity.process_cost", content.getKey());
        assertArrayEquals(new Object[]{1_200, 600}, content.getArgs());
        for (String locale : new String[]{"en_us", "zh_cn"}) {
            String format = JsonParser.parseString(Files.readString(LANG.resolve(locale + ".json")))
                    .getAsJsonObject().get(content.getKey()).getAsString();
            String value = format.formatted(content.getArgs());
            assertEquals(locale.equals("zh_cn") ? "耗时 1200 刻 / 600 FE/刻" : "1200 t / 600 FE/t", value);
            var rendered = Component.literal(value);
            assertSame(rendered, STANDARD.display(rendered, ClassicRecipeCostCaptionTest::width));
            assertTrue(STANDARD.overflowTooltip(rendered, ClassicRecipeCostCaptionTest::width, 4, 84, 9).isEmpty());
        }
    }

    @Test void exactWidthNeedsNoTooltipAndOverflowRetainsBothMaximumValues() {
        var maximum = RecipeCostCaption.text(72_000, 10_000);
        assertArrayEquals(new Object[]{72_000, 10_000},
                assertInstanceOf(TranslatableContents.class, maximum.getContents()).getArgs());
        assertEquals(148, STANDARD.width());
        assertSame(maximum, STANDARD.display(maximum, ignored -> 148));
        assertTrue(STANDARD.overflowTooltip(maximum, ignored -> 148, 4, 84, 9).isEmpty());
        assertSame(maximum, STANDARD.overflowTooltip(maximum, ignored -> 149, 4, 84, 9).orElseThrow());
        for (String text : new String[]{"72000 t / 10000 FE/t ".repeat(3), "耗时 72000 刻 / 10000 FE/刻 ".repeat(3)}) {
            var caption = Component.literal(text);
            for (var layout : new RecipeCostCaption[]{STANDARD, CENTRIFUGE}) {
                String visible = layout.display(caption, ClassicRecipeCostCaptionTest::width).getString();
                assertTrue(visible.endsWith("...") && width(visible) <= 148);
                assertEquals(1.0F, layout.fit(caption, ClassicRecipeCostCaptionTest::width).scale());
                assertSame(caption, layout.overflowTooltip(caption, ClassicRecipeCostCaptionTest::width,
                        151.9, layout.top() + 8.9, 9).orElseThrow());
            }
        }
    }

    @Test void hoverIncludesOnlyTheCaptionAndStopsBeforeTheFirstChanceSlotFrame() {
        assertEquals(84, STANDARD.top());
        assertEquals(78, CENTRIFUGE.top());
        for (var layout : new RecipeCostCaption[]{STANDARD, CENTRIFUGE}) {
            int top = layout.top();
            assertTrue(layout.contains(4, top, 9));
            assertTrue(layout.contains(151.9, top + 8.9, 9));
            assertFalse(layout.contains(3.9, top, 9));
            assertFalse(layout.contains(152, top, 9));
            assertFalse(layout.contains(4, top - 0.1, 9));
            assertFalse(layout.contains(4, top + 9, 9));
        }
        assertFalse(CENTRIFUGE.contains(4, ClassicJeiLayout.chanceY(0) - 1, 20));
        assertFalse(STANDARD.contains(4, ClassicJeiLayout.HEIGHT, 25));
    }

    private static int width(String text) {
        return text.codePoints().map(cp -> cp < 128 ? 6 : 9).sum();
    }
}
