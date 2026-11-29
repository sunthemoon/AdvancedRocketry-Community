package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;
import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class LabelFitCostTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }
    @Test void unchangedThousandCharacterLabelsReuseTheirFitAcrossFrames() {
        var labels = new ScreenText();
        var font = new CountingFont();
        var graphics = new TextRenderFixture.Graphics();
        Component text = Component.literal("控制器诊断状态说明".repeat(125));
        labels.draw(graphics, font, text, 8, 20, 120, -1);
        font.longMeasurements = 0;
        long start = System.nanoTime();
        for (int frame = 0; frame < 200; frame++) {
            labels.clear(); graphics.draws.clear();
            labels.draw(graphics, font, text, 8, 20, 120, -1);
        }
        long average = (System.nanoTime() - start) / 200;
        assertEquals(0, font.longMeasurements, "No re-fitting or re-measuring unchanged long input after its first frame");
        assertTrue(average < 500_000, "Average warmed fit/draw ns: " + average);
        System.out.println("W523 warmed 1125-character label: " + average + " ns/frame");
        labels.clear(); labels.draw(graphics, font, text, 8, 20, 80, -1);
        assertTrue(font.longMeasurements > 0, "Width changes must invalidate the fit");
        font.longMeasurements = 0;
        labels.clear(); labels.draw(graphics, font, Component.literal(text.getString() + " changed"), 8, 20, 80, -1);
        assertTrue(font.longMeasurements > 0, "Text changes must invalidate the fit");
        var other = new CountingFont();
        labels.clear(); labels.draw(graphics, other, text, 8, 20, 80, -1);
        assertTrue(other.longMeasurements > 0, "Font changes must invalidate the fit");
        other.longMeasurements = 0;
        ScreenText.invalidateFits();
        labels.clear(); labels.draw(graphics, other, text, 8, 20, 80, -1);
        assertTrue(other.longMeasurements > 0, "Resource reload must invalidate even the same Font instance");
    }
    private static final class CountingFont extends Font {
        int longMeasurements;
        private final TextRenderFixture.MetricsFont delegate = new TextRenderFixture.MetricsFont();
        CountingFont() { super(id -> { throw new AssertionError("No GPU font"); }, false); }
        @Override public int width(net.minecraft.network.chat.FormattedText text) { return width(text.getString()); }
        @Override public int width(String text) {
            if (text.length() >= 1000) { longMeasurements++; }
            return delegate.width(text);
        }
    }
}
