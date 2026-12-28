package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.satellite.mission.SatelliteOperationCode;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.Test;

class SatelliteTerminalNoticeTest {
    @Test void compactWindowKeepsTheInlineStatusInsteadOfCoveringBothTitles() {
        assertTrue(ScreenNoticeLayout.forTerminalStatus(427, 240, 37, 3, 352, 234).isEmpty());
        assertTrue(ScreenNoticeLayout.forTerminalStatus(480, 268, 64, 17, 352, 234).isEmpty());
        assertEquals(new ScreenNoticeLayout.Bounds(64, 0, 352, 17),
                ScreenNoticeLayout.forTerminalStatus(480, 270, 64, 18, 352, 234).orElseThrow());
    }

    @Test void duplicateNeverCrossesTheTerminalOrHotbar() {
        for (int height = 234; height <= 1080; height++) {
            int top = (height - 234) / 2;
            var result = ScreenNoticeLayout.forTerminalStatus(640, height, 144, top, 352, 234);
            assertEquals(top > 17, result.isPresent());
            if (result.isEmpty()) { continue; }
            var bounds = result.orElseThrow();
            assertEquals(144, bounds.x());
            assertEquals(352, bounds.width());
            assertEquals(17, bounds.height());
            assertTrue(bounds.y() >= 0 && bounds.y() + 17 <= height - 52);
            assertTrue(bounds.y() + 17 < top || bounds.y() >= top + 234 + 4);
        }
    }

    @Test void bottomStartsAtTheFirstRowWithSpaceForBothGaps() {
        assertEquals(51, ScreenNoticeLayout.forTerminalStatus(640, 378, 144, 72, 352, 234).orElseThrow().y());
        assertEquals(310, ScreenNoticeLayout.forTerminalStatus(640, 379, 144, 72, 352, 234).orElseThrow().y());
        assertEquals(346, ScreenNoticeLayout.forTerminalStatus(720, 450, 184, 108, 352, 234).orElseThrow().y());
        assertTrue(ScreenNoticeLayout.forTerminalStatus(340, 450, -6, 108, 352, 234).isEmpty());
        assertTrue(ScreenNoticeLayout.forTerminalStatus(640, 450, 290, 108, 352, 234).isEmpty());
    }

    @Test void onlyTheBareServerStatusIsDuplicated() {
        var code = SatelliteOperationCode.RECEIVER_REQUIRED;
        String key = code.translationKey();
        for (var current : SatelliteOperationCode.values()) {
            assertTrue(ScreenActionMessages.mirrorsStatus(Component.translatable(current.translationKey()).copy(), current));
        }
        assertFalse(ScreenActionMessages.mirrorsStatus(Component.literal(key), code));
        assertFalse(ScreenActionMessages.mirrorsStatus(Component.translatable(key), SatelliteOperationCode.NO_POWER));
        assertFalse(ScreenActionMessages.mirrorsStatus(Component.translatable(key, 1), code));
        assertFalse(ScreenActionMessages.mirrorsStatus(Component.translatable(key).append(" extra"), code));
        assertFalse(ScreenActionMessages.mirrorsStatus(Component.translatable(key).withStyle(ChatFormatting.RED), code));
    }
}
