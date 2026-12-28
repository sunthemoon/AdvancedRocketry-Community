package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;

class ScreenLabelOverflowTest {
    private static int width(String text) { return text.codePoints().map(c -> c >= 0x2E80 ? 9 : 6).sum(); }

    @Test void shortenedLabelsAlwaysHaveAnEllipsisAndRetainCompleteValues() {
        for (String full : List.of("ITEM INPUTS 0-4 ITEM INPUTS 0-4", "物品输入 0-4 物品输入 0-4",
                "Oxygen and suit long label 24000 / 24000, 4 / 4", "坐标 -123456, 254, 987654",
                "Rate label 1000\u2030 [BUFFER_FULL]")) {
            for (int available : new int[]{1, 12, 50, 128, 232}) {
                var line = BoundedTextLayout.label(full, available, ScreenLabelOverflowTest::width);
                if (width(full) <= available) {
                    assertEquals(full, line.text());
                    assertFalse(line.shortened());
                    continue;
                }
                assertTrue(line.shortened());
                assertTrue(line.text().contains("..."), line.toString());
                assertTrue(width(line.text()) * line.scale() <= available + 0.001F, line.toString());
                var numbers = java.util.regex.Pattern.compile("-?\\d+").matcher(full);
                var sourceNumbers = numbers.results().map(match -> match.group()).toList();
                var keptNumbers = java.util.regex.Pattern.compile("-?\\d+").matcher(line.text());
                int nextSource = 0;
                while (keptNumbers.find()) {
                    while (nextSource < sourceNumbers.size()
                            && !sourceNumbers.get(nextSource).equals(keptNumbers.group())) { nextSource++; }
                    assertTrue(nextSource < sourceNumbers.size(), line.toString());
                    nextSource++;
                }
                var trailingGroup = java.util.regex.Pattern.compile(
                        "-?\\d+(?:\\s*[-/]\\s*-?\\d+)*(?:[\\p{L}°%‰]+)?(?=\\s*(?:\\[[A-Z][A-Z0-9_]*\\])?$)")
                        .matcher(full);
                assertTrue(trailingGroup.find(), full);
                assertTrue(line.text().endsWith(full.substring(trailingGroup.start())), line.toString());
                if (full.endsWith("[BUFFER_FULL]")) { assertTrue(line.text().endsWith("[BUFFER_FULL]")); }
            }
        }
    }

    @Test void precisionLabelsUseIndependentBudgetsAndTheHudUsesTheSharedRule() throws Exception {
        Path root = Path.of("src/main/java/io/github/sunthemoon/advancedrocketrycommunity/client");
        String precision = Files.readString(root.resolve("PrecisionAssemblerScreen.java"));
        assertTrue(precision.contains("INPUT_LABEL_WIDTH"));
        assertTrue(precision.contains("OUTPUT_LABEL_WIDTH"));
        assertFalse(precision.contains("graphics.drawString(font, title"));
        String hud = Files.readString(root.resolve("LifeSupportHud.java"));
        assertTrue(hud.contains("ScreenText"));
        assertTrue(hud.contains("renderTooltip"));
    }
}
