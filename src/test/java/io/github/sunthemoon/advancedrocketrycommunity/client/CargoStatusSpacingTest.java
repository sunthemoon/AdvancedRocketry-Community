package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;
import io.github.sunthemoon.advancedrocketrycommunity.rocket.cargo.device.*;
import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.List;
import java.util.Map;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.SimpleContainerData;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class CargoStatusSpacingTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }
    @Test void bothActualCargoAdaptersKeepTenPixelStatusRows() {
        Language original = Language.getInstance();
        try {
            var status = RocketCargoStatus.values()[0];
            var strings = new java.util.HashMap<String, String>();
            strings.put(status.translationKey(), "First status row\nSecond status row");
            strings.put(status.itemTranslationKey(), "First status row\nSecond status row");
            ScreenAdapterFixture.language(strings);
            var item = new RocketItemCargoScreen(ScreenAdapterFixture.menu(RocketItemCargoMenu.class,
                    new SimpleContainerData(RocketItemCargoMenu.DATA_COUNT)), ScreenAdapterFixture.inventory(), Component.literal("Item"));
            var fluid = new RocketFluidCargoScreen(ScreenAdapterFixture.menu(RocketFluidCargoMenu.class,
                    new SimpleContainerData(RocketFluidCargoMenu.DATA_COUNT)), ScreenAdapterFixture.inventory(), Component.literal("Fluid"));
            for (BoundedContainerScreen<?> screen : List.of(item, fluid)) {
                ScreenAdapterFixture.font(screen);
                var graphics = new TextRenderFixture.Graphics();
                screen.renderLabels(graphics, 0, 0);
                var rows = graphics.draws.stream().filter(d -> d.text().contains("status row")).toList();
                assertEquals(2, rows.size());
                assertEquals(10, rows.get(1).y() - rows.get(0).y());
                assertEquals(screen == item ? 63 : 62, rows.get(0).y());
            }
        } finally { Language.inject(original); }
    }
}
