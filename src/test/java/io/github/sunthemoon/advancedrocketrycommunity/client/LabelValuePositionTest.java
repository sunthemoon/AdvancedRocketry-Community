package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class LabelValuePositionTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void probeValuesKeepTheirLabelsUnitsAndCompleteTokensEvenInTinySpaces() {
        var font = new TextRenderFixture.MetricsFont();
        String[][] probes = {
                {"Burn time 30 s remaining in the current batch", "Burn time 30 s"},
                {"Tier 2 rocket needs 4 engines and 16 tanks here", "Tier 2 rocket needs 4 engines and 16 tanks"},
                {"Position X:-1234567 Y:64 Z:7654321 in the overworld", "Position X:-1234567 Y:64 Z:7654321"},
                {"Countdown 12:30", "Countdown", "12:30"},
                {"Station 3f2a9c7e", "Station 3f2a9c7e"},
                {"Energy:120000 FE stored in the internal buffer", "Energy:120000 FE"},
                {"Version 1.8.0 of the station protocol is required", "Version 1.8.0"}
        };
        for (String[] probe : probes) {
            for (int width : new int[]{12, 40, 80, 150}) {
                var line = BoundedTextLayout.label(probe[0], width, font::width);
                assertTrue(probe[0].startsWith(line.text().split("\\.\\.\\.", 2)[0]), line.toString());
                String prefix = line.text().split("\\.\\.\\.", 2)[0];
                int start = 0;
                for (String token : probe[0].split("\\s+")) {
                    int end = start + token.length();
                    if (token.matches(".*[0-9:_].*") && prefix.length() > start) {
                        assertTrue(prefix.length() >= end, line.toString());
                    }
                    start = end + 1;
                }
                assertTrue(font.width(line.text()) * line.scale() <= width + 0.001F, line.toString());
                if (font.width(probe[0]) > width) { assertTrue(line.shortened()); }
            }
        }
    }

    @Test void stationCooldownKeepsTheWaitAndItsCodeAndTrailingValueGroupsStayWhole() throws Exception {
        var font = new TextRenderFixture.MetricsFont();
        for (String locale : List.of("en_us", "zh_cn")) {
            var lang = TextRenderFixture.language(locale);
            String message = lang.get("station.advancedrocketrycommunity.gravity_cooldown");
            if (message == null) {
                message = lang.get(io.github.sunthemoon.advancedrocketrycommunity.station.service.StationManagementCode.GRAVITY_COOLDOWN.translationKey());
            }
            String full = lang.get("screen.advancedrocketrycommunity.station_controller.status")
                    .formatted(message.formatted(5), "GRAVITY_COOLDOWN");
            var line = BoundedTextLayout.label(full, 150, font::width);
            assertTrue(line.text().endsWith("[GRAVITY_COOLDOWN]"));
            if (line.text().contains("5")) {
                assertFalse(line.text().matches(".*\\.\\.\\. 5 \\[GRAVITY_COOLDOWN\\]"), line.toString());
            }
        }
        for (String tail : List.of("30 s", "12000 / 24000 mB", "-12.5 km", "0-4", "12:30")) {
            var line = BoundedTextLayout.label("Measurement " + tail, 40, font::width);
            assertTrue(line.text().contains("Measurement"));
            assertTrue(line.text().endsWith(tail), line.toString());
            assertFalse(line.text().contains("..."));
        }
    }

    @Test void namespacedIdentifiersWithoutDigitsAlsoRemainWholeAndBesideTheirLabels() {
        var font = new TextRenderFixture.MetricsFont();
        for (String id : List.of("minecraft:overworld", "advancedrocketrycommunity:space/station", "pack:body-name")) {
            for (int width : new int[]{12, 40, 80, 150}) {
                var line = BoundedTextLayout.label("Destination " + id + " selected for this route", width, font::width);
                String prefix = line.text().split("\\.\\.\\.", 2)[0];
                assertTrue(("Destination " + id + " selected for this route").startsWith(prefix), line.toString());
                if (prefix.length() > "Destination".length()) { assertTrue(prefix.contains("Destination " + id), line.toString()); }
                assertTrue(font.width(line.text()) * line.scale() <= width + 0.001F);
            }
        }
    }
}
