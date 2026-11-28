package io.github.sunthemoon.advancedrocketrycommunity.station.controller;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.datagen.V180StationControlData;
import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Logical font advances, not a real-GPU visual approval. */
class OrientationButtonTextTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void everyOrdinaryLabelFitsWithPaddingAndKeepsItsSignAtScalesOneThroughFour() {
        for (boolean chinese : new boolean[]{false, true}) {
            var language = V180StationControlData.language(chinese);
            for (var button : OrientationControllerMenu.BUTTONS) {
                String label = language.get(button.key());
                assertNotNull(label);
                int advance = label.codePoints().map(c -> c >= 0x2E80 ? 9 : c == ' ' ? 4 : 6).sum();
                for (int scale = 1; scale <= 4; scale++) {
                    assertTrue((advance + 6) * scale <= button.width() * scale, button + " " + label);
                    assertTrue((button.x() + button.width()) * scale
                            <= (StationControllerMenu.PANEL_WIDTH - 8) * scale);
                }
                if (button.id() >= OrientationControllerMenu.FIRST_PHASE_BUTTON) {
                    assertTrue(label.startsWith(button.id() % 2 == 1 ? "-" : "+"));
                    assertTrue(label.endsWith("\u00b0"));
                }
                for (var other : OrientationControllerMenu.BUTTONS) {
                    if (other != button && other.y() == button.y()) {
                        assertFalse(button.x() < other.x() + other.width()
                                && other.x() < button.x() + button.width());
                    }
                }
            }
        }
    }
}
