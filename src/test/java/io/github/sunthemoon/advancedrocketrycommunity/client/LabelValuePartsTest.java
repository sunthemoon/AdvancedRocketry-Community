package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class LabelValuePartsTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }
    private final TextRenderFixture.MetricsFont font = new TextRenderFixture.MetricsFont();

    @Test void valuesAndTheirUnitsCoordinatesAndRangesAreIndivisible() {
        String[][] cases = {
                {"Storage: -1234, 64, 7654, slot 12", "-1234, 64, 7654"},
                {"储存位置：-1234, 64, 7654，槽位 12", "-1234, 64, 7654"},
                {"Altitude 120.5 km above the 2nd planet surface", "120.5 km"},
                {"Stored 500 mB / 1000 mB in the main tank", "500 mB / 1000 mB"},
                {"12 t / 12 FE/t", "12 t / 12 FE/t"},
                {"剩余时间30秒，当前批次正在处理", "30秒"},
                {"剩余时间30秒当前批次正在处理", "30秒"},
                {"剩余时间30分钟当前批次正在处理", "30分钟"},
                {"Altitude 120.5 千米 above the surface", "120.5 千米"},
                {"Range -12.5 - +16.5 km above the surface", "-12.5 - +16.5 km"},
                {"Selected 12. More details follow here", "12."}
        };
        for (String[] probe : cases) {
            String text = probe[0], group = probe[1];
            int start = text.indexOf(group), end = start + group.length();
            for (int width = 1; width <= 240; width++) {
                var line = BoundedTextLayout.label(text, width, font::width);
                String context = width + " |" + text + "| -> " + line;
                assertFalse(line.text().endsWith("...."), context);
                assertTrue(font.width(line.text()) * line.scale() <= width + 0.001F, context);
                if (text.equals(line.text())) { continue; }
                int dots = line.text().indexOf("...");
                assertTrue(dots >= 0, context);
                String prefix = line.text().substring(0, dots).stripTrailing();
                String suffix = line.text().substring(dots + 3).stripLeading();
                assertTrue(text.startsWith(prefix) && text.endsWith(suffix), context);
                int cut = prefix.length(), resume = text.length() - suffix.length();
                assertFalse(cut > start && cut < end, context);
                assertFalse(resume > start && resume < end, context);
            }
        }
    }

    @Test void punctuationBeforeAnEllipsisDoesNotProduceFourDots() {
        for (String text : List.of("Selected 12. More details follow here", "Ready. More details follow here",
                "选定 12. 更多说明在这里")) {
            for (int width = 12; width <= 156; width++) {
                var line = BoundedTextLayout.label(text, width, font::width);
                assertFalse(line.text().contains("...."), text + " -> " + line);
            }
        }
    }

    @Test void repeatedHeadersAreNotUnitsOfThePreviousValue() {
        var line = BoundedTextLayout.label("OUTPUT 0-1 ".repeat(3), 46, font::width);
        assertEquals("... OUTPUT 0-1", line.text());
        // R756's preceding token is still allowed to be a separator.
        assertEquals("... | 12 mB", BoundedTextLayout.label("12 | 12 FE | 12 mB", 46, font::width).text());
    }
}
