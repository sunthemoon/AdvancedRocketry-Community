package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;
import io.github.sunthemoon.advancedrocketrycommunity.machine.classic.runtime.*;
import io.github.sunthemoon.advancedrocketrycommunity.rocket.cargo.device.*;
import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.List;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.SimpleContainerData;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class CargoResearchWrappedRenderingTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }
    @Test void everyFittingBilingualStatusIsDrawnWholeThroughTheRealAdapters() throws Exception {
        Language original = Language.getInstance();
        int checked = 0;
        try {
            for (String locale : List.of("en_us", "zh_cn")) {
                var language = TextRenderFixture.language(locale);
                ScreenAdapterFixture.language(language);
                var itemData = new SimpleContainerData(RocketItemCargoMenu.DATA_COUNT);
                var fluidData = new SimpleContainerData(RocketFluidCargoMenu.DATA_COUNT);
                var researchData = new SimpleContainerData(ResearchControllerMenu.DATA_COUNT);
                var item = new RocketItemCargoScreen(ScreenAdapterFixture.menu(RocketItemCargoMenu.class, itemData),
                        ScreenAdapterFixture.inventory(), Component.literal("Item"));
                var fluid = new RocketFluidCargoScreen(ScreenAdapterFixture.menu(RocketFluidCargoMenu.class, fluidData),
                        ScreenAdapterFixture.inventory(), Component.literal("Fluid"));
                var research = new ResearchControllerScreen(ScreenAdapterFixture.menu(ResearchControllerMenu.class, researchData),
                        ScreenAdapterFixture.inventory(), Component.literal("Research"));
                for (RocketCargoStatus status : RocketCargoStatus.values()) {
                    itemData.set(0, status.ordinal()); fluidData.set(4, status.ordinal());
                    checked += check(item, language.get(status.itemTranslationKey()), 156, 2, 63, 10);
                    checked += check(fluid, language.get(status.translationKey()), 132, 2, 62, 10);
                }
                for (ResearchStatus status : ResearchStatus.values()) {
                    researchData.set(0, status.ordinal());
                    checked += check(research, language.get(status.key()), 260, 3, 144, 9);
                }
            }
            assertTrue(checked > 100, "Every previously fitting status must be checked");
        } finally { Language.inject(original); }
    }
    private static int check(BoundedContainerScreen<?> screen, String text, int width, int count, int top, int spacing) {
        assertNotNull(text);
        var font = new TextRenderFixture.MetricsFont();
        var expected = font.split(Component.literal(text), width);
        if (expected.size() > count) { return 0; }
        ScreenAdapterFixture.font(screen); screen.labels.clear();
        var graphics = new TextRenderFixture.Graphics();
        screen.renderLabels(graphics, 0, 0);
        var actual = graphics.draws.stream().filter(d -> d.y() >= top && d.y() < top + count * spacing).toList();
        assertEquals(expected.stream().map(TextRenderFixture::string).toList(),
                actual.stream().map(TextRenderFixture.Draw::text).toList(), text);
        for (int i = 0; i < actual.size(); i++) {
            assertEquals(top + i * spacing, actual.get(i).y());
            assertEquals(1, actual.get(i).scale());
            assertFalse(actual.get(i).shadow());
        }
        assertFalse(screen.labels.renderTooltip(graphics, font, 0, 0, 37, top + 1));
        return 1;
    }
}
