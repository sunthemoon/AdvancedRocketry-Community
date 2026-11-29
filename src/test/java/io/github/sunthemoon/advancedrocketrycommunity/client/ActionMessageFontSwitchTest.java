package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ActionMessageFontSwitchTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void closingScreensDropsNoticeFitsBeforeTheSameFontChangesGlyphs() throws Exception {
        try {
            var font = new SwitchingFont();
            var message = Component.literal("Unconfigured destination");
            var before = holder();
            draw(before, font, message);
            ScreenActionMessages.closed(null);
            font.extra = 3; // Same Font object, different advances, with no resource reload.
            var expected = draw(new ScreenText(), font, message);
            var actual = draw(holder(), font, message);
            assertEquals(expected, actual, "The action-message holder must fit with the new glyph widths");
            assertNotSame(before, holder());
            var after = holder();
            ScreenActionMessages.loggedOut(null);
            assertNotSame(after, holder(), "Logout must release the long-lived fit cache too");
        } finally { ScreenActionMessages.closed(null); }
    }

    private static TextRenderFixture.Draw draw(ScreenText labels, Font font, Component message) {
        var graphics = new TextRenderFixture.Graphics();
        labels.clear();
        labels.centered(graphics, font, message, 4, 4, 140, -1);
        return graphics.draws.get(0);
    }

    private static ScreenText holder() throws Exception {
        var field = ScreenActionMessages.class.getDeclaredField("TEXT");
        field.setAccessible(true);
        return (ScreenText) field.get(null);
    }

    private static final class SwitchingFont extends Font {
        int extra;
        private final TextRenderFixture.MetricsFont delegate = new TextRenderFixture.MetricsFont();
        SwitchingFont() { super(id -> { throw new AssertionError("No GPU font"); }, false); }
        @Override public int width(FormattedText text) { return width(text.getString()); }
        @Override public int width(String text) {
            return delegate.width(text) + extra * text.codePointCount(0, text.length());
        }
    }
}
