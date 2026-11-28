package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class HudWrappedRenderingTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void compactAndUnfitDrawEveryMeasuredRowWholeInBothLanguages() throws Exception {
        var font = new TextRenderFixture.MetricsFont();
        for (String locale : List.of("en_us", "zh_cn")) {
            var language = TextRenderFixture.language(locale);
            String status = language.get("hud.advancedrocketrycommunity.life_support.status").formatted(
                    language.get("hud.advancedrocketrycommunity.life_support.state.non_breathable_atmosphere"));
            String oxygen = language.get("hud.advancedrocketrycommunity.life_support.oxygen").formatted(24000, 24000, 4);
            for (String full : List.of((status + " ").repeat(6), (oxygen + " ").repeat(6))) {
                var measured = LifeSupportHud.measure(font, Component.literal(full), 240, true);
                assertTrue(measured.compactLines().size() > 1);
                var bounds = new LifeSupportHudLayout.Rect(4, 4, measured.compactSize().width(), measured.compactSize().height());
                var graphics = new TextRenderFixture.Graphics();
                // Invoke the production adapter, not the old single-label test seam.
                Class<?> content = Class.forName(LifeSupportHud.class.getName() + "$PanelContent");
                var constructor = content.getDeclaredConstructors()[0];
                constructor.setAccessible(true);
                Object panel = constructor.newInstance(new LifeSupportHudLayout.PanelSettings(0, 0,
                        LifeSupportHudLayout.Anchor.START, LifeSupportHudLayout.Anchor.START),
                        Component.literal(full), -1, -1, true, 24000, 24000);
                var draw = LifeSupportHud.class.getDeclaredMethod("drawPanel", GuiGraphics.class, Font.class,
                        LifeSupportHudLayout.Rect.class, LifeSupportHud.PanelText.class, boolean.class, content);
                draw.setAccessible(true);
                draw.invoke(null, graphics, font, bounds, measured, true, panel);
                assertEquals(measured.compactLines().stream().map(TextRenderFixture::string).toList(),
                        graphics.draws.stream().map(TextRenderFixture.Draw::text).toList(), locale);
                for (int i = 0; i < graphics.draws.size(); i++) {
                    var row = graphics.draws.get(i);
                    assertEquals(6 + i * font.lineHeight, row.y());
                    assertEquals(1, row.scale());
                    assertFalse(row.text().contains("..."));
                }
                assertTrue(graphics.tooltips.isEmpty());
            }
        }
    }

    @Test void hudHasNoPostScreenTooltipSubscriber() {
        assertTrue(java.util.Arrays.stream(LifeSupportHud.class.getDeclaredMethods()).noneMatch(method ->
                method.isAnnotationPresent(net.minecraftforge.eventbus.api.SubscribeEvent.class)));
    }
}
