package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test void builderTooltipIsRetained() {
        var tooltip = Tooltip.create(Component.literal("Builder explanation"));
        Button original = Button.builder(Component.literal("OK"), ignored -> { })
                .bounds(0, 0, 60, 20).tooltip(tooltip).build();
        assertSame(tooltip, ScreenText.fitButton(original, new TextRenderFixture.MetricsFont()).getTooltip());
    }

    @Test void pressHandlerReceivesTheVisibleButtonAndItsCurrentMessage() {
        var pressed = new AtomicReference<Button>();
        Button wrapped = ScreenText.fitButton(Button.builder(Component.literal("OK"), pressed::set)
                .bounds(0, 0, 60, 20).build(), new TextRenderFixture.MetricsFont());
        wrapped.setMessage(Component.literal("Updated label"));
        wrapped.onPress();
        assertSame(wrapped, pressed.get());
        assertEquals("Updated label", pressed.get().getMessage().getString());
    }

    @Test void screenTooltipSurvivesMessageChangesAndAbsentTooltipFallsBackToTheFullLabel() throws Exception {
        Button wrapped = ScreenText.fitButton(Button.builder(Component.literal("OK"), ignored -> { })
                .bounds(0, 0, 60, 20).build(), new TextRenderFixture.MetricsFont());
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
