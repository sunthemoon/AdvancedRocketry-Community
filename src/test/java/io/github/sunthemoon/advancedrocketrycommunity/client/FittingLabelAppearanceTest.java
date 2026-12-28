package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class FittingLabelAppearanceTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void fittingLabelAndButtonMatchTheirOriginalDrawCallsIncludingShadowAndRounding() {
        var font = new TextRenderFixture.MetricsFont();
        Component label = Component.literal("Input");
        var expected = new TextRenderFixture.Graphics();
        var actual = new TextRenderFixture.Graphics();
        expected.drawString(font, label, 18, 23, 0xFF9AB1B8, false);
        new ScreenText().draw(actual, font, label, 18, 23, 129, 0xFF9AB1B8);
        assertEquals(expected.draws, actual.draws);
        for (int height : new int[]{16, 20}) {
            Button original = Button.builder(Component.literal("OK"), ignored -> { }).bounds(7, 11, 60, height).build();
            Button wrapped = ScreenText.button(original.getMessage(), ignored -> { }, 7, 11, 60, height, font);
            expected = new TextRenderFixture.Graphics(); actual = new TextRenderFixture.Graphics();
            original.renderString(expected, font, 0xFFFFFFFF);
            wrapped.renderString(actual, font, 0xFFFFFFFF);
            assertEquals(expected.draws, actual.draws, "Button height " + height);
        }
    }

    @Test void precisionOutputKeepsItsOriginalRightEdge() {
        var font = new TextRenderFixture.MetricsFont();
        var graphics = new TextRenderFixture.Graphics();
        Component output = Component.literal("OUTPUT");
        PrecisionAssemblerScreen.drawResourceLabels(graphics, font, new ScreenText(), Component.literal("INPUT"), output);
        assertEquals(230 - font.width(output), graphics.draws.get(1).x());
        assertEquals(23, graphics.draws.get(1).y());
        assertFalse(graphics.draws.get(1).shadow());
    }

    @Test void precisionAndRollingStatusesPreserveWholeTextScalingAndShadow() throws Exception {
        var font = new TextRenderFixture.MetricsFont();
        Inventory inventory = new Inventory(null) {
            @Override public Component getDisplayName() { return Component.literal("Inventory"); }
        };
        for (Screen screen : List.of(new PrecisionAssemblerScreen(null, inventory, Component.literal("Precision")),
                new RollingMachineScreen(null, inventory, Component.literal("Rolling")))) {
            var field = Screen.class.getDeclaredField("font"); field.setAccessible(true); field.set(screen, font);
            int panel = screen instanceof PrecisionAssemblerScreen ? 244 : 196;
            var method = screen.getClass().getDeclaredMethod("drawCenteredFit", GuiGraphics.class, Component.class,
                    int.class, int.class);
            method.setAccessible(true);
            for (String value : List.of("Ready", "A long formation diagnostic status ".repeat(6))) {
                Component full = Component.literal(value);
                var expected = new TextRenderFixture.Graphics();
                int width = font.width(full);
                if (width <= panel - 12) { expected.drawCenteredString(font, full, panel / 2, 88, -1); }
                else {
                    float scale = (float) (panel - 12) / width;
                    expected.pose().translate(panel / 2.0F, 88, 0);
                    expected.pose().scale(scale, scale, 1);
                    expected.drawCenteredString(font, full, 0, 0, -1);
                }
                var actual = new TextRenderFixture.Graphics();
                method.invoke(screen, actual, full, 88, -1);
                assertEquals(expected.draws, actual.draws, screen.getClass().getSimpleName());
            }
        }
    }
}
