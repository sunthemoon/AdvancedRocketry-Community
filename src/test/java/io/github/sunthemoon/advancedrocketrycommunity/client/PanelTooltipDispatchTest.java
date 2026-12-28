package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;
import io.github.sunthemoon.advancedrocketrycommunity.machine.solar.SolarArrayMenu;
import io.github.sunthemoon.advancedrocketrycommunity.machine.combustion.CombustionGeneratorMenu;
import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.SimpleContainerData;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class PanelTooltipDispatchTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }
    @Test void solarAndCombustionPanelTooltipsUseTheSameExclusiveDispatchAsPrecision() {
        var solar = new SolarArrayScreen(ScreenAdapterFixture.menu(SolarArrayMenu.class,
                new SimpleContainerData(SolarArrayMenu.DATA_COUNT)), ScreenAdapterFixture.inventory(), Component.literal("Solar"));
        var combustion = new CombustionGeneratorScreen(ScreenAdapterFixture.menu(CombustionGeneratorMenu.class,
                new SimpleContainerData(CombustionGeneratorMenu.DATA_COUNT)), ScreenAdapterFixture.inventory(), Component.literal("Generator"));
        for (var screen : List.of(solar, combustion)) {
            ScreenAdapterFixture.font(screen);
            int x = screen == solar ? 39 : 77;
            for (int y : screen == solar ? new int[]{124, 146} : new int[]{42, 56}) {
                var graphics = new TextRenderFixture.Graphics();
                screen.labels.clear();
                screen.renderTextTooltips(graphics, x, y);
                assertEquals(1, graphics.tooltips.size(), screen.getClass().getSimpleName());
                Component full = Component.literal("Lengthy diagnostic description ".repeat(20));
                screen.labels.draw(graphics, new TextRenderFixture.MetricsFont(), full, x, y, 40, -1);
                graphics.tooltips.clear();
                screen.renderTextTooltips(graphics, x, y);
                assertEquals(List.of(List.of(full)), graphics.tooltips);
            }
        }
    }
}
