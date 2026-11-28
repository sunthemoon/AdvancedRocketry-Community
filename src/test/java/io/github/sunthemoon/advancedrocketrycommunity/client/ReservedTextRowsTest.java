package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.machine.classic.runtime.ResearchStatus;
import io.github.sunthemoon.advancedrocketrycommunity.rocket.cargo.device.RocketCargoStatus;
import io.github.sunthemoon.advancedrocketrycommunity.station.controller.StationControllerMenu;
import io.github.sunthemoon.advancedrocketrycommunity.station.service.StationManagementCode;
import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ReservedTextRowsTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void everyPreviouslyFittingStationCargoAndResearchStatusIsDrawnWhole() throws Exception {
        var font = new TextRenderFixture.MetricsFont();
        int checked = 0;
        for (String locale : List.of("en_us", "zh_cn")) {
            var lang = TextRenderFixture.language(locale);
            for (StationManagementCode code : StationManagementCode.values()) {
                checkWhole(lang.get(StationControllerMenu.KEY + "status").formatted(lang.get(code.translationKey()),
                        code.name()), 240, 5, font);
                checked++;
            }
            for (RocketCargoStatus status : RocketCargoStatus.values()) {
                checkWhole(lang.get(status.translationKey()), 132, 2, font);
                checkWhole(lang.get(status.itemTranslationKey()), 156, 2, font);
                checked += 2;
            }
            for (ResearchStatus status : ResearchStatus.values()) {
                checkWhole(lang.get(status.key()), 260, 3, font);
                checked++;
            }
        }
        assertTrue(checked > 200);
    }

    private static void checkWhole(String full, int width, int rows, TextRenderFixture.MetricsFont font) {
        assertNotNull(full);
        Component text = Component.literal(full);
        var expected = font.split(text, width);
        if (expected.size() > rows) { return; } // Only texts fully visible at d03a6588c belong to this oracle.
        var graphics = new TextRenderFixture.Graphics();
        var labels = new ScreenText();
        labels.wrapped(graphics, font, text, 8, 20, width, rows, -1);
        assertEquals(expected.stream().map(TextRenderFixture::string).toList(),
                graphics.draws.stream().map(TextRenderFixture.Draw::text).toList(), full);
        for (int i = 0; i < expected.size(); i++) {
            assertEquals(20 + i * font.lineHeight, graphics.draws.get(i).y());
        }
        assertFalse(labels.renderTooltip(graphics, font, 0, 0, 9, 21));
    }

    @Test void overflowKeepsEarlierRowsAndAbbreviatesOnlyTheLastReservedRowWithFullHover() {
        var font = new TextRenderFixture.MetricsFont();
        for (String prose : List.of("The controller has a long diagnostic notice ", "控制器的诊断状态包含详细说明")) {
            Component full = Component.literal(prose.repeat(5) + " [GRAVITY_COOLDOWN]");
            var expected = font.split(full, 120);
            assertTrue(expected.size() > 3);
            var graphics = new TextRenderFixture.Graphics();
            var labels = new ScreenText();
            labels.wrapped(graphics, font, full, 8, 20, 120, 3, -1);
            assertEquals(3, graphics.draws.size());
            assertEquals(TextRenderFixture.string(expected.get(0)), graphics.draws.get(0).text());
            assertEquals(TextRenderFixture.string(expected.get(1)), graphics.draws.get(1).text());
            assertTrue(graphics.draws.get(2).text().contains("..."));
            assertTrue(graphics.draws.get(2).text().endsWith("[GRAVITY_COOLDOWN]"));
            assertTrue(labels.renderTooltip(graphics, font, 0, 0, 9, 21));
            assertEquals(List.of(full), graphics.tooltips.get(0));
        }
    }

    @Test void screenAdaptersUseTheirReservedRowsRatherThanSingleLineDrawing() throws Exception {
        Path root = Path.of("src/main/java/io/github/sunthemoon/advancedrocketrycommunity/client");
        for (String file : List.of("RocketFluidCargoScreen.java", "RocketItemCargoScreen.java", "ResearchControllerScreen.java")) {
            String source = Files.readString(root.resolve(file));
            assertTrue(source.contains("labels.wrapped("), file);
        }
        String station = Files.readString(root.resolve("station/StationControllerScreen.java"));
        assertTrue(station.contains("labels.wrapped("));
        assertTrue(station.contains("StationControllerMenu.STATUS_ROWS"));
        assertTrue(station.contains("StationControllerMenu.LINE_ROWS"));
    }
}
