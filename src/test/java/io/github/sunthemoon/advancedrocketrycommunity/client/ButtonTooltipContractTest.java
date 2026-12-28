package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.station.controller.StationControllerMenu;
import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ButtonTooltipContractTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void warpActionLabelsKeepTheirWholeFirstWordAndOriginalMessage() throws Exception {
        var font = new TextRenderFixture.MetricsFont();
        for (String locale : List.of("en_us", "zh_cn")) {
            var strings = TextRenderFixture.language(locale);
            for (String key : List.of("request", "confirm", "cancel")) {
                String action = strings.get(StationControllerMenu.KEY + key);
                assertNotNull(action);
                var caption = Component.literal(action + " " + action);
                Button button = ScreenText.button(caption, ignored -> { }, 8, 38, 52, 16, font);
                var graphics = new TextRenderFixture.Graphics();
                button.renderString(graphics, font, -1);
                assertEquals(1, graphics.draws.size());
                var draw = graphics.draws.get(0);
                assertTrue(draw.text().startsWith(action), draw.text());
                assertTrue(draw.x() >= 11 && draw.x() + font.width(draw.text()) * draw.scale() <= 57.001F);
                assertSame(caption, button.getMessage());
                if (font.width(caption) > 46) {
                    assertTrue(draw.text().endsWith("..."));
                    assertNotNull(button.getTooltip());
                } else {
                    assertEquals(caption.getString(), draw.text());
                    assertNull(button.getTooltip());
                }
            }
        }
    }

    @Test void builderTooltipIsRetained() {
        var tooltip = Tooltip.create(Component.literal("Builder explanation"));
        Button wrapped = ScreenText.button(Component.literal("OK"), ignored -> { },
                0, 0, 60, 20, new TextRenderFixture.MetricsFont());
        wrapped.setTooltip(tooltip);
        assertSame(tooltip, wrapped.getTooltip());
    }

    @Test void pressHandlerReceivesTheVisibleButtonAndItsCurrentMessage() {
        var pressed = new AtomicReference<Button>();
        Button wrapped = ScreenText.button(Component.literal("OK"), pressed::set,
                0, 0, 60, 20, new TextRenderFixture.MetricsFont());
        wrapped.setMessage(Component.literal("Updated label"));
        wrapped.onPress();
        assertSame(wrapped, pressed.get());
        assertEquals("Updated label", pressed.get().getMessage().getString());
    }

    @Test void screenTooltipSurvivesMessageChangesAndAbsentTooltipFallsBackToTheFullLabel() throws Exception {
        Button wrapped = ScreenText.button(Component.literal("OK"), ignored -> { },
                0, 0, 60, 20, new TextRenderFixture.MetricsFont());
        Tooltip screen = Tooltip.create(Component.literal("Screen explanation"));
        wrapped.setTooltip(screen);
        for (String value : List.of("Other", "A very long label that needs abbreviation")) {
            wrapped.setMessage(Component.literal(value));
            assertSame(screen, wrapped.getTooltip());
        }
        wrapped.setTooltip(null);
        assertNotNull(wrapped.getTooltip());
        var field = Tooltip.class.getDeclaredField("message"); field.setAccessible(true);
        assertEquals(wrapped.getMessage(), field.get(wrapped.getTooltip()));
        wrapped.setMessage(Component.literal("OK"));
        assertNull(wrapped.getTooltip());
    }

    @Test void rocketMonitorDrawsOneFullTextTooltip() throws Exception {
        var screen = new RocketMonitorScreen(null, inventory(), Component.literal("Monitor"));
        font(screen);
        Component full = Component.literal("Long monitor status ".repeat(20));
        var graphics = new TextRenderFixture.Graphics();
        screen.labels.draw(graphics, new TextRenderFixture.MetricsFont(), full, 12, 34, 276, -1);
        // Populate the old screen-owned hover list when checking the unfixed adapter.
        try {
            var field = RocketMonitorScreen.class.getDeclaredField("hoverLines"); field.setAccessible(true);
            Class<?> line = Class.forName(RocketMonitorScreen.class.getName() + "$HoverLine");
            var constructor = line.getDeclaredConstructor(int.class, Component.class); constructor.setAccessible(true);
            @SuppressWarnings("unchecked") var lines = (List<Object>) field.get(screen);
            lines.add(constructor.newInstance(34, full));
        } catch (NoSuchFieldException removedDuplicateList) { /* Shared labels own hover text now. */ }
        tooltipPass(screen, graphics, 13, 35);
        assertEquals(List.of(List.of(full)), graphics.tooltips);
    }

    @Test void precisionShortenedDiagnosticTakesPriorityOverItsZoneTooltip() throws Exception {
        var screen = new PrecisionAssemblerScreen(null, inventory(), Component.literal("Precision"));
        font(screen);
        Component full = Component.literal("A lengthy diagnostic reason ".repeat(20));
        var graphics = new TextRenderFixture.Graphics();
        screen.labels.draw(graphics, new TextRenderFixture.MetricsFont(), full, 8, 110, 228, -1);
        // A null menu makes any attempted second zone tooltip fail before it can read diagnostic data.
        tooltipPass(screen, graphics, 9, 111);
        assertEquals(List.of(List.of(full)), graphics.tooltips);
    }

    @Test void precisionDiagnosticUsesOneTooltipWithTheDrawnCoordinatesExactlyOnce() throws Exception {
        var screen = new PrecisionAssemblerScreen(null, inventory(), Component.literal("Precision"));
        font(screen);
        Component reason = Component.literal("A lengthy diagnostic reason ".repeat(20));
        Component location = Component.literal("World: -12345678, 125, 29999999; local: 7, 4, 2");
        var field = PrecisionAssemblerScreen.class.getDeclaredField("drawnLocation");
        field.setAccessible(true);
        field.set(screen, location);
        var graphics = new TextRenderFixture.Graphics();
        var font = new TextRenderFixture.MetricsFont();
        screen.labels.centeredShadow(graphics, font, reason, 6, 110, 232, -1);
        screen.labels.centeredScaled(graphics, font, location, 122, 121, 232, -1);
        tooltipPass(screen, graphics, 9, 111);
        assertEquals(List.of(List.of(reason, location)), graphics.tooltips);
        graphics.tooltips.clear();
        tooltipPass(screen, graphics, 9, 122);
        assertEquals(List.of(List.of(location)), graphics.tooltips);
    }

    private static void tooltipPass(BoundedContainerScreen<?> screen, GuiGraphics graphics, int x, int y) throws Exception {
        var method = BoundedContainerScreen.class.getDeclaredMethod("renderTextTooltips", GuiGraphics.class,
                int.class, int.class);
        method.setAccessible(true); method.invoke(screen, graphics, x, y);
    }
    private static Inventory inventory() {
        return new Inventory(null) {
            @Override public Component getDisplayName() { return Component.literal("Inventory"); }
        };
    }
    private static void font(Screen screen) throws Exception {
        var field = Screen.class.getDeclaredField("font"); field.setAccessible(true);
        field.set(screen, new TextRenderFixture.MetricsFont());
    }
}
