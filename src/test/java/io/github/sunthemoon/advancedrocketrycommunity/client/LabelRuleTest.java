package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.List;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Regression cases from the two independent text reviews, using font advances, not character counts. */
class LabelRuleTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }
    private final TextRenderFixture.MetricsFont font = new TextRenderFixture.MetricsFont();

    @Test void interiorValuesCanBeDroppedWholeInsteadOfShrinkingTheSentence() {
        for (String text : List.of("Burn time 30 s remaining in the current batch",
                "Tier 2 rocket needs 4 engines and 16 tanks here",
                "Position X:-1234567 Y:64 Z:7654321 in the overworld",
                "Countdown 12:30 remaining until the launch window",
                "Station 3f2a9c7e is linked to the controller here",
                "Release and rejoin inspection require permission level 3.",
                "Holds 64 iron_ingot and 32 copper_ingot in the cargo bay",
                "Needs 3 high-pressure tanks for the outer route",
                "控制器的诊断状态包含详细说明，剩余 30 秒，坐标 X:-1234567 Y:64 在世界中")) {
            for (int width : new int[]{40, 80, 150}) {
                var line = BoundedTextLayout.label(text, width, font::width);
                assertEquals(1, line.scale(), text + " -> " + line);
                check(text, width);
            }
        }
    }

    @Test void allProtectedTextScalesWithoutPretendingSomethingWasDropped() {
        for (String text : List.of("Countdown 12:30", "Fuel: 500 mB", "Energy 1000FE", "-15°",
                "1000000 FE", "[NOT_IN_STATION]", "Measurement 12000 / 24000 mB", "-15° -15°")) {
            var line = BoundedTextLayout.label(text, 20, font::width);
            assertEquals(text, line.text(), line.toString());
            assertEquals(20F / font.width(text), line.scale(), 0.0001F);
            assertTrue(line.shortened());
        }
    }

    @Test void firstProseTokenFallsBackToCharactersAndIdentifiersNeverDo() {
        assertEquals("Assem...", BoundedTextLayout.label("Assemble", 40, font::width).text());
        assertEquals("Unconfigu...", BoundedTextLayout.label("Unconfigured destination", 60, font::width).text());
        for (String id : List.of("iron_ingot", "copper_ingot", "minecraft:overworld", "pack:body-name",
                "3f2a9c7e", "X:-1234567", "12:30", "high-pressure")) {
            for (int width : new int[]{12, 40, 80, 150}) { check("Holds 64 " + id + " in the cargo bay", width); }
        }
    }

    @Test void punctuationInTheFirstWordDoesNotForceWholeTextScaling() {
        String[] prose = {"NON-BREATHABLE ATMOSPHERE", "Titanium-Iridium Alloy Ingot", "Non-breathable",
                "It's unconfigured", "Unconfigured; destination", "Unconfigured. destination"};
        int[] widths = {78, 78, 58, 12, 40, 40};
        for (int i = 0; i < prose.length; i++) {
            check(prose[i], widths[i]);
            var line = BoundedTextLayout.label(prose[i], widths[i], font::width);
            assertEquals(1, line.scale(), prose[i] + " -> " + line);
            assertTrue(line.text().endsWith("..."));
            assertNotEquals("...", line.text());
        }
        String[] protectedText = {"Jackhammer: disabled", "Confirm: this removes blocks", "确认：移除方块",
                "iron_ingot selected", "Tier2 destination", "pack:body-name selected"};
        int[] protectedWidths = {58, 32, 32, 32, 12, 32};
        for (int i = 0; i < protectedText.length; i++) {
            String id = protectedText[i];
            var line = BoundedTextLayout.label(id, protectedWidths[i], font::width);
            assertEquals(id, line.text(), "The first protected token must not be cut");
            assertTrue(line.scale() < 1);
        }
    }

    @Test void cjkTrailingLabelsProtectOnlyOneCharacter() {
        var remaining = BoundedTextLayout.label("剩余 30 秒", 20, font::width);
        assertEquals("... 余 30 秒", remaining.text());
        assertEquals(20F / font.width(remaining.text()), remaining.scale(), 0.0001F);
        assertTrue(remaining.shortened());
        String full = "超长按钮文本".repeat(4) + " -15°";
        var button = ScreenText.button(Component.literal(full), ignored -> { }, 10, 20, 32, 16, font);
        for (int scale = 1; scale <= 4; scale++) {
            var graphics = new TextRenderFixture.Graphics();
            graphics.pose().scale(scale, scale, 1);
            button.renderString(graphics, font, -1);
            var draw = graphics.draws.get(0);
            assertEquals("... 本 -15°", draw.text());
            assertTrue(draw.x() >= 13 * scale);
            assertTrue(draw.x() + font.width(draw.text()) * draw.scale() <= 39 * scale + 0.001F);
            assertEquals(full, button.getMessage().getString());
        }
    }

    @Test void doubledChineseOrientationLabelsKeepBothSignedValuesWithoutAnEllipsis() throws Exception {
        var chinese = TextRenderFixture.language("zh_cn");
        for (String key : List.of("phase_down", "phase_up")) {
            String ordinary = chinese.get("screen.advancedrocketrycommunity.station_controller." + key);
            assertEquals(key.equals("phase_down") ? "-15°" : "+15°", ordinary);
            // K13 doubles a placeholder-free translation by appending a space and a second copy.
            String full = ordinary + " " + ordinary;
            var button = ScreenText.button(Component.literal(full), ignored -> { }, 10, 20, 32, 16, font);
            for (int scale = 1; scale <= 4; scale++) {
                var graphics = new TextRenderFixture.Graphics();
                graphics.pose().scale(scale, scale, 1);
                button.renderString(graphics, font, -1);
                var draw = graphics.draws.get(0);
                assertEquals(full, draw.text());
                assertFalse(draw.text().contains("..."));
                assertEquals(26F * scale / font.width(full), draw.scale(), 0.0001F);
                assertTrue(draw.x() >= 13 * scale);
                assertTrue(draw.x() + font.width(draw.text()) * draw.scale() <= 39 * scale + 0.001F);
                assertEquals(full, button.getMessage().getString());
            }
        }
    }

    @Test void trailingGroupsAndReasonCodesKeepTheirAdjacentLabelInBothLanguages() {
        for (String tail : List.of("30 s", "12000 / 24000 mB", "-12.5 km", "0-4", "12:30")) {
            String full = "Detailed controller measurement " + tail + " [NO_FUEL]";
            var line = BoundedTextLayout.label(full, 80, font::width);
            assertTrue(line.text().endsWith("measurement " + tail + " [NO_FUEL]"), line.toString());
            assertFalse(line.text().contains("Detailed"));
            check(full, 80);
        }
        for (String text : List.of("Wait 5 seconds before the next change; the station already changed 3 times and 12:30 remains [GRAVITY_COOLDOWN]",
                "控制器的诊断状态包含详细说明，剩余 30 秒 [NO_FUEL]")) { check(text, 150); }
    }

    @Test void identifiersWithCjkCharactersAreAlsoAtomic() {
        for (String id : List.of("pack:中文目的地", "中文_站点", "pack:𠮷星")) {
            String text = "Destination " + id + " selected";
            for (int width : new int[]{60, 80, 100, 120}) {
                var line = BoundedTextLayout.label(text, width, font::width);
                String prefix = line.text().split("\\.\\.\\.", 2)[0];
                if (prefix.length() > "Destination".length()) { assertTrue(prefix.contains(id), line.toString()); }
            }
        }
    }

    @Test void committedBilingualStringsAtNarrowWidthsHaveOnlyRealSafeOmissions() throws Exception {
        for (String locale : List.of("en_us", "zh_cn")) {
            for (String template : TextRenderFixture.language(locale).values()) {
                String text = template.replaceAll("%(\\d+\\$)?d", "24000")
                        .replaceAll("%(\\d+\\$)?s", "12").replace("%%", "%");
                for (int width : new int[]{12, 40, 58, 78, 120, 156, 240}) { check(text, width); }
            }
        }
    }

    private void check(String text, int width) {
        var line = BoundedTextLayout.label(text, width, font::width);
        String context = width + " |" + text + "| -> " + line;
        assertTrue(font.width(line.text()) * line.scale() <= width + 0.001F, context);
        assertNotEquals("...", line.text(), context);
        if (font.width(text) <= width) { assertEquals(new BoundedTextLayout.Line(text, 1, false), line); return; }
        // Whole-text scaling must also be checked: it cannot bypass the shortening oracle.
        String first = text.stripLeading().split("\\s+", 2)[0];
        if (line.text().equals(text) && line.scale() < 1 && !text.codePoints().anyMatch(Character::isDigit)
                && BoundedTextLayout.reasonSuffix(text).isEmpty() && cuttable(first)
                && text.codePointCount(0, text.length()) > 1) {
            String candidate = text.substring(0, text.offsetByCodePoints(0, 1)) + "...";
            if (font.width(candidate) <= width) { assertEquals(1, line.scale(), context); }
        }
        int dots = line.text().lastIndexOf("...");
        if (dots < 0 || text.contains("...")) { return; }
        String prefix = line.text().substring(0, dots).stripTrailing();
        String tail = line.text().substring(dots + 3).stripLeading();
        assertTrue(text.startsWith(prefix), context);
        assertTrue(text.endsWith(tail), context);
        assertTrue(prefix.length() + tail.length() < text.strip().length(), context);
        if (!prefix.isEmpty() && prefix.length() < text.length()) {
            int end = prefix.length();
            int start = end;
            while (start > 0 && !Character.isWhitespace(text.charAt(start - 1)) && text.charAt(start - 1) < 0x2E80) { start--; }
            int tokenEnd = end;
            while (tokenEnd < text.length() && !Character.isWhitespace(text.charAt(tokenEnd)) && text.charAt(tokenEnd) < 0x2E80) { tokenEnd++; }
            if (tokenEnd > end && (start == 0 || !Character.isLetter(text.charAt(end - 1)) || text.charAt(end - 1) < 0x2E80)) {
                assertTrue(cuttable(text.substring(start, tokenEnd)), context);
            }
        }
        // When a whole-token prefix fits beside the retained tail, scaling is forbidden.
        for (int end = 1; end < text.length() - tail.length(); end++) {
            if (Character.isWhitespace(text.charAt(end)) || text.charAt(end) >= 0x2E80) {
                String candidate = text.substring(0, end).stripTrailing() + "..." + (tail.isEmpty() ? "" : " " + tail);
                if (font.width(candidate) <= width) { assertEquals(1, line.scale(), context); break; }
            }
        }
    }

    private static boolean cuttable(String token) {
        return token.codePoints().noneMatch(cp -> Character.isDigit(cp) || cp == ':' || cp == '：' || cp == '_');
    }
}
