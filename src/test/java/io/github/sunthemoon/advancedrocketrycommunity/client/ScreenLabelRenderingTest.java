package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Exercises the actual draw/hover adapters without loading any GPU font textures. */
class ScreenLabelRenderingTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void assemblerHeaderLookupUsesTheSameHalfOpenBoundsAsThePanelTooltip() {
        var labels = new ScreenText();
        var font = new TextRenderFixture.MetricsFont();
        var graphics = new TextRenderFixture.Graphics();
        Component input = Component.literal("ITEM INPUTS 0-4 ".repeat(3));
        Component output = Component.literal("OUTPUT 0-1 ".repeat(3));
        PrecisionAssemblerScreen.drawResourceLabels(graphics, font, labels, input, output);
        int y = PrecisionAssemblerScreen.RESOURCE_LABEL_Y;
        int left = PrecisionAssemblerScreen.OUTPUT_LABEL_LEFT;
        int right = PrecisionAssemblerScreen.OUTPUT_LABEL_RIGHT;
        assertSame(input, labels.shortenedAt(PrecisionAssemblerScreen.INPUT_LABEL_RIGHT - 1, y).orElseThrow());
        assertTrue(labels.shortenedAt(PrecisionAssemblerScreen.INPUT_LABEL_RIGHT, y).isEmpty());
        assertTrue(labels.shortenedAt(PrecisionAssemblerScreen.ENERGY_GAUGE_LEFT, y).isEmpty());
        assertTrue(labels.shortenedAt(left - 1, y).isEmpty());
        assertSame(output, labels.shortenedAt(left, y).orElseThrow());
        assertSame(output, labels.shortenedAt(right - 1, y + font.lineHeight - 1).orElseThrow());
        assertTrue(labels.shortenedAt(right, y).isEmpty());
        assertTrue(labels.shortenedAt(left, y + font.lineHeight).isEmpty());
        assertTrue(labels.renderTooltip(graphics, font, 50, 24, 50 + left, 24 + y));
        assertEquals(List.of(List.of(output)), graphics.tooltips);
        labels.clear();
        assertTrue(labels.shortenedAt(left, y).isEmpty());
    }

    @Test void precisionLongHeadersCannotCoverEnergyOrEachOtherInEitherLocaleAtAnyScale() {
        Font font = new MetricsFont();
        for (boolean chinese : new boolean[]{false, true}) {
            Component input = Component.literal((chinese ? "物品输入 0-4 " : "ITEM INPUTS 0-4 ").repeat(3));
            Component output = Component.literal((chinese ? "输出 0-1 " : "OUTPUT 0-1 ").repeat(3));
            for (int scale = 1; scale <= 4; scale++) {
                var graphics = new RecordingGraphics();
                graphics.pose().scale(scale, scale, 1);
                var labels = new ScreenText();
                PrecisionAssemblerScreen.drawResourceLabels(graphics, font, labels, input, output);
                assertEquals(3, graphics.draws.size());
                Draw inputs = graphics.draws.get(0), outputs = graphics.draws.get(1), energy = graphics.draws.get(2);
                assertTrue(inputs.right() <= 147 * scale + 0.001F);
                assertTrue(outputs.left() >= 169 * scale - 0.001F);
                assertTrue(outputs.right() <= 230 * scale + 0.001F);
                assertEquals("FE", energy.text());
                assertTrue(energy.left() >= 151 * scale && energy.right() <= 165 * scale);
                assertTrue(inputs.text().contains("...") && inputs.text().contains("0-4"));
                assertTrue(outputs.text().contains("...") && outputs.text().contains("0-1"));
                assertTrue(labels.renderTooltip(graphics, font, 0, 0, 18, PrecisionAssemblerScreen.RESOURCE_LABEL_Y));
                assertEquals(List.of(input), graphics.tooltip);
                assertTrue(labels.renderTooltip(graphics, font, 0, 0, 170, PrecisionAssemblerScreen.RESOURCE_LABEL_Y));
                assertEquals(List.of(output), graphics.tooltip);
                labels.clear();
                assertFalse(labels.renderTooltip(graphics, font, 0, 0, 18, PrecisionAssemblerScreen.RESOURCE_LABEL_Y));
            }
        }
    }

    @Test void atmospherePanelRetainsCountersAndUsesAbsoluteHoverBoundsAtAllScales() {
        Font font = new MetricsFont();
        for (String prefix : List.of("ATMOSPHERE OXYGEN SUIT ", "环境 氧气 宇航服 ")) {
            Component full = Component.literal(prefix.repeat(4) + "24000 / 24000 4 / 4");
            for (int scale = 1; scale <= 4; scale++) {
                var graphics = new RecordingGraphics();
                graphics.pose().scale(scale, scale, 1);
                var labels = new ScreenText();
                var bounds = new LifeSupportHudLayout.Rect(100, 6, 136, 28);
                LifeSupportHud.drawPanelLabel(graphics, font, labels, bounds, full, 7, 5, -1);
                Draw draw = graphics.draws.get(0);
                assertTrue(draw.left() >= 107 * scale);
                assertTrue(draw.right() <= 229 * scale + 0.001F);
                assertTrue(draw.text().contains("...") && draw.text().contains("24000 / 24000"));
                assertTrue(draw.text().contains("4 / 4"));
                assertTrue(labels.renderTooltip(graphics, font, 0, 0, 108, 12));
                assertEquals(List.of(full), graphics.tooltip);
                assertFalse(labels.renderTooltip(graphics, font, 0, 0, 99, 12));
            }
        }
    }

    @Test void buttonsFitTheirPaddingKeepFullMessagesAndStillInvokeTheirActionAfterLabelChanges() {
        Font font = new MetricsFont();
        AtomicInteger calls = new AtomicInteger();
        Button button = ScreenText.button(Component.literal("+15\u00b0"), b -> calls.incrementAndGet(),
                10, 20, 32, 16, font);
        for (String full : List.of("+15\u00b0", "Long action label ".repeat(4), "超长按钮文本".repeat(4) + " -15\u00b0")) {
            button.setMessage(Component.literal(full));
            var graphics = new RecordingGraphics();
            button.renderString(graphics, font, -1);
            Draw draw = graphics.draws.get(0);
            assertTrue(draw.left() >= 13 && draw.right() <= 39.001F);
            assertEquals(full, button.getMessage().getString());
            assertEquals(font.width(full) > 26, draw.text().contains("..."));
            button.onPress();
        }
        assertEquals(3, calls.get());
    }

    private record Draw(String text, float left, float right) { }

    private static final class RecordingGraphics extends GuiGraphics {
        private final List<Draw> draws = new ArrayList<>();
        private List<Component> tooltip;
        private RecordingGraphics() { super(null, null); }
        @Override public int drawString(Font font, Component text, int x, int y, int color, boolean shadow) {
            var pose = pose().last().pose();
            float left = pose.m30() + x * pose.m00();
            draws.add(new Draw(text.getString(), left, left + font.width(text) * pose.m00()));
            return font.width(text);
        }
        @Override public void renderComponentTooltip(Font font, List<Component> lines, int x, int y) {
            tooltip = List.copyOf(lines);
        }
    }

    private static final class MetricsFont extends Font {
        private MetricsFont() { super(id -> { throw new AssertionError("No GPU fonts in unit tests"); }, false); }
        @Override public int width(String text) { return text.codePoints().map(c -> c >= 0x2E80 ? 9 : 6).sum(); }
        @Override public int width(FormattedText text) { return width(text.getString()); }
        @Override public int width(FormattedCharSequence text) {
            int[] width = {0};
            text.accept((index, style, codePoint) -> { width[0] += codePoint >= 0x2E80 ? 9 : 6; return true; });
            return width[0];
        }
    }
}
