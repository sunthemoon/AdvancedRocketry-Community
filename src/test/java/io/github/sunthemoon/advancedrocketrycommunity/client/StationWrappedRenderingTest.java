package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.classiccontrol.network.*;
import io.github.sunthemoon.advancedrocketrycommunity.client.station.StationControllerScreen;
import io.github.sunthemoon.advancedrocketrycommunity.station.controller.*;
import io.github.sunthemoon.advancedrocketrycommunity.station.model.StationState;
import io.github.sunthemoon.advancedrocketrycommunity.station.service.*;
import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Calls the real station screen, including its notice measurement, without a client or registry fixture. */
class StationWrappedRenderingTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void everyBilingualStationStatusUsesItsMeasuredRowsAndTheNoticeStartsBelowThoseDraws() throws Exception {
        Language original = Language.getInstance();
        var font = new TextRenderFixture.MetricsFont();
        try {
            for (String locale : List.of("en_us", "zh_cn")) {
                Map<String, String> strings = TextRenderFixture.language(locale);
                Language.inject(new Language() {
                    @Override public String getOrDefault(String key, String fallback) { return strings.getOrDefault(key, fallback); }
                    @Override public boolean has(String key) { return strings.containsKey(key); }
                    @Override public boolean isDefaultRightToLeft() { return false; }
                    @Override public FormattedCharSequence getVisualOrder(FormattedText text) {
                        return FormattedCharSequence.forward(text.getString(), Style.EMPTY);
                    }
                });
                var menu = new TestMenu();
                Inventory inventory = new Inventory(null) {
                    @Override public Component getDisplayName() { return Component.literal("Inventory"); }
                };
                var screen = new StationControllerScreen(menu, inventory, Component.literal("Station"));
                var field = Screen.class.getDeclaredField("font"); field.setAccessible(true); field.set(screen, font);
                screen.width = 427; screen.height = 240;
                for (String name : List.of("leftPos", "topPos")) {
                    var position = AbstractContainerScreen.class.getDeclaredField(name); position.setAccessible(true);
                    position.setInt(screen, name.equals("leftPos") ? 85 : 9);
                }
                var render = StationControllerScreen.class.getDeclaredMethod("renderLabels", GuiGraphics.class,
                        int.class, int.class);
                render.setAccessible(true);
                for (StationManagementCode code : StationManagementCode.values()) {
                    ClassicControlViewCache.accept(new ClassicControlViewPacket(7, StationControllerKind.GRAVITY.wire(),
                            Optional.of(code), 0, List.of(100)));
                    screen.labels.clear();
                    var graphics = new TextRenderFixture.Graphics();
                    render.invoke(screen, graphics, 0, 0);
                    Component status = Component.translatable(StationControllerMenu.KEY + "status",
                            Component.translatable(code.translationKey()), code.name());
                    var rows = font.split(status, StationControllerMenu.TEXT_WIDTH);
                    assertTrue(rows.size() <= StationControllerMenu.STATUS_ROWS, locale + " " + code);
                    var drawn = graphics.draws.stream().filter(draw -> draw.y() >= StationControllerMenu.STATUS_TOP).toList();
                    assertEquals(rows.stream().map(TextRenderFixture::string).toList(),
                            drawn.stream().map(TextRenderFixture.Draw::text).toList(), locale + " " + code);
                    int bottom = 9 + StationControllerMenu.STATUS_TOP + drawn.size() * StationControllerMenu.STATUS_LINE_HEIGHT;
                    assertEquals(ScreenNoticeLayout.forPanel(427, 240, 85, 9, 256, 222, bottom), screen.noticeBounds());
                    var lines = graphics.draws.stream().filter(draw -> draw.y() >= StationControllerMenu.LINES_TOP
                            && draw.y() < StationControllerMenu.STATUS_TOP).toList();
                    assertEquals(font.split(menu.lines(null).get(0), StationControllerMenu.TEXT_WIDTH).size(), lines.size());
                    for (int i = 0; i < lines.size(); i++) {
                        assertEquals(StationControllerMenu.LINES_TOP + i * StationControllerMenu.LINE_HEIGHT, lines.get(i).y());
                    }
                }
            }
        } finally { Language.inject(original); ClassicControlViewCache.clear(7); }
    }

    @Test void anExplicitLineBreakOverflowStillMarksTheFinalRowAndRetainsTheCode() {
        var graphics = new TextRenderFixture.Graphics();
        var labels = new ScreenText();
        labels.wrapped(graphics, new TextRenderFixture.MetricsFont(),
                Component.literal("First\nSecond\nThird [NO_FUEL]"), 8, 20, 240, 2, -1);
        assertEquals(2, graphics.draws.size());
        assertEquals("First", graphics.draws.get(0).text());
        assertTrue(graphics.draws.get(1).text().contains("..."));
        assertTrue(graphics.draws.get(1).text().endsWith("[NO_FUEL]"));
    }

    private static final class TestMenu extends StationControllerMenu {
        TestMenu() { super(null, StationControllerKind.GRAVITY, 7, null, BlockPos.ZERO, null,
                new OpenData(StationControllerKind.GRAVITY, BlockPos.ZERO, List.of()), null, null); }
        @Override public List<Button> buttons() { return List.of(); }
        @Override public List<Component> lines(ClassicControlViewPacket view) {
            return List.of(Component.literal("Gravity controller settings ".repeat(3)));
        }
        @Override protected List<Integer> viewValues(StationState station) { return List.of(100); }
        @Override protected StationManagementCode apply(ClassicControlIntentPacket intent, ServerPlayer player,
                StationManager manager, StationActorContext context, Optional<StationState> station) {
            throw new AssertionError("No server action in a draw test");
        }
    }
}
