package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.github.sunthemoon.advancedrocketrycommunity.client.equipment.SuitWorkstationScreen;
import io.github.sunthemoon.advancedrocketrycommunity.datagen.V180EquipmentData;
import io.github.sunthemoon.advancedrocketrycommunity.equipment.workstation.SuitWorkstationMenu;
import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.Slot;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Default-font advance estimates, as in StationControllerLayoutTest; not a rendered V1 approval. */
class MachineScreenLayoutTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void allInventorySlotsHaveAnEighteenPixelFrameAndASeparateSixteenPixelRecess() {
        for (int[] layout : new int[][]{{17, 129, 187, 196, 212}, {18, 145, 203, 244, 225},
                {8, SuitWorkstationMenu.INVENTORY_Y, SuitWorkstationMenu.HOTBAR_Y, 176, SuitWorkstationScreen.PANEL_HEIGHT}}) {
            var slots = new ArrayList<Slot>();
            var inventory = new SimpleContainer(36);
            for (int row = 0; row < 4; row++) {
                for (int column = 0; column < 9; column++) {
                    slots.add(new Slot(inventory, row * 9 + column, layout[0] + column * 18,
                            row == 3 ? layout[2] : layout[1] + row * 18));
                }
            }
            var fills = new ArrayList<int[]>();
            ContainerSlotBackground.draw(slots, 20, 30, 1, 2,
                    (x, y, right, bottom, color) -> fills.add(new int[]{x, y, right, bottom, color}));
            assertEquals(72, fills.size());
            for (int i = 0; i < slots.size(); i++) {
                var slot = slots.get(i);
                int[] frame = fills.get(i * 2), recess = fills.get(i * 2 + 1);
                assertArrayEquals(new int[]{20 + slot.x - 1, 30 + slot.y - 1,
                        20 + slot.x + 17, 30 + slot.y + 17, 1}, frame);
                assertArrayEquals(new int[]{20 + slot.x, 30 + slot.y,
                        20 + slot.x + 16, 30 + slot.y + 16, 2}, recess);
                assertTrue(frame[0] > 20 && frame[2] < 20 + layout[3]);
                assertTrue(frame[1] > 30 && frame[3] < 30 + layout[4]);
            }
        }
    }

    @Test void bilingualAssemblerHeadersFitInsideTheFrameAndAboveSlotsAndGauge() throws Exception {
        assertTrue(PrecisionAssemblerScreen.INPUT_LABEL_RIGHT < PrecisionAssemblerScreen.ENERGY_GAUGE_LEFT);
        assertTrue(PrecisionAssemblerScreen.ENERGY_GAUGE_LEFT + PrecisionAssemblerScreen.ENERGY_GAUGE_WIDTH
                < PrecisionAssemblerScreen.OUTPUT_LABEL_LEFT);
        assertTrue(width("FE") <= PrecisionAssemblerScreen.ENERGY_GAUGE_WIDTH);
        assertTrue(PrecisionAssemblerScreen.OUTPUT_LABEL_RIGHT <= 239 - 4);
        for (String locale : new String[]{"en_us", "zh_cn"}) {
            var language = assemblerLanguage(locale);
            assertFalse(BoundedTextLayout.fit(
                    language.get("screen.advancedrocketrycommunity.precision_assembler.outputs").getAsString(),
                    PrecisionAssemblerScreen.OUTPUT_LABEL_RIGHT - PrecisionAssemblerScreen.OUTPUT_LABEL_LEFT,
                    MachineScreenLayoutTest::width).shortened(), locale);
            assertFalse(BoundedTextLayout.fit(
                    language.get("screen.advancedrocketrycommunity.precision_assembler.inputs").getAsString(),
                    PrecisionAssemblerScreen.INPUT_LABEL_RIGHT - PrecisionAssemblerScreen.INPUT_LABEL_LEFT,
                    MachineScreenLayoutTest::width).shortened(), locale);
            assertTrue(PrecisionAssemblerScreen.RESOURCE_LABEL_Y >= 18 + 4);
            assertTrue(PrecisionAssemblerScreen.RESOURCE_LABEL_Y + 9 + 2 <= PrecisionAssemblerScreen.ENERGY_GAUGE_Y);
            assertTrue(PrecisionAssemblerScreen.RESOURCE_LABEL_Y + 9 + 2 <= 35);
            assertEquals(71, PrecisionAssemblerScreen.ENERGY_GAUGE_Y + PrecisionAssemblerScreen.ENERGY_GAUGE_HEIGHT);
        }
    }

    @Test void longAssemblerTextFitsItsOwnRegionWithoutShrinkingTheFont() throws Exception {
        assertTrue(PrecisionAssemblerScreen.PANEL_LABEL_RIGHT < PrecisionAssemblerScreen.PANEL_WIDTH);
        for (String locale : new String[]{"en_us", "zh_cn"}) {
            var language = assemblerLanguage(locale);
            var title = language.get("menu.advancedrocketrycommunity.precision_assembler").getAsString();
            assertLongLabelFits(title, PrecisionAssemblerScreen.PANEL_LABEL_RIGHT
                    - PrecisionAssemblerScreen.TITLE_LABEL_LEFT);
            assertLongLabelFits(title, PrecisionAssemblerScreen.PANEL_LABEL_RIGHT
                    - PrecisionAssemblerScreen.INVENTORY_LABEL_LEFT);
            assertLongLabelFits(language.get("screen.advancedrocketrycommunity.precision_assembler.inputs").getAsString(),
                    PrecisionAssemblerScreen.INPUT_LABEL_RIGHT - PrecisionAssemblerScreen.INPUT_LABEL_LEFT);
            assertLongLabelFits(language.get("screen.advancedrocketrycommunity.precision_assembler.outputs").getAsString(),
                    PrecisionAssemblerScreen.OUTPUT_LABEL_RIGHT - PrecisionAssemblerScreen.OUTPUT_LABEL_LEFT);
            assertLongLabelFits(title, PrecisionAssemblerScreen.PANEL_WIDTH - 2 * PrecisionAssemblerScreen.STATUS_LABEL_INSET);
        }
    }

    @Test void rollingProgressAndRecipeShortcutShareTheDrawnPixels() {
        var area = RollingMachineScreen.progressArea();
        assertArrayEquals(new int[]{96, 43, 47, 12},
                new int[]{area.getX(), area.getY(), area.getWidth(), area.getHeight()});
        for (int y = 42; y <= 55; y++) {
            for (int x = 95; x <= 143; x++) {
                boolean drawn = x >= 96 && x < 143 && y >= 43 && y < 55;
                assertEquals(drawn, RollingMachineScreen.isOverProgress(x, y), x + "," + y);
            }
        }
        assertTrue(RollingMachineScreen.isOverProgress(142.99, 54.99));
        assertFalse(RollingMachineScreen.isOverProgress(95.99, 48.5));
        assertFalse(RollingMachineScreen.isOverProgress(119.5, 42.99));
        assertFalse(RollingMachineScreen.isOverProgress(64, 48));
        assertFalse(RollingMachineScreen.isOverProgress(82, 48));
    }

    @Test void rollingProgressKeepsTheValueWithOrWithoutTheRecipeHint() {
        for (int ticks : new int[]{0, 100}) {
            int progress = ticks == 0 ? 0 : 37;
            var plain = RollingMachineScreen.progressTooltip(progress, ticks, false);
            assertEquals(1, plain.size());
            var value = assertInstanceOf(TranslatableContents.class, plain.get(0).getContents());
            assertEquals("tooltip.advancedrocketrycommunity.rolling_machine.progress", value.getKey());
            assertArrayEquals(new Object[]{progress, ticks}, value.getArgs());

            var withRecipe = RollingMachineScreen.progressTooltip(progress, ticks, true);
            assertEquals(2, withRecipe.size());
            assertEquals(plain.get(0), withRecipe.get(0));
            var hint = assertInstanceOf(TranslatableContents.class, withRecipe.get(1).getContents());
            assertEquals("jei.tooltip.show.recipes", hint.getKey());
        }
    }

    @Test void rollingTooltipReservesTheFrameWhenTheTextAloneFitsOnTheRight() {
        // At 1920 x 1080, scale 4, the observed progress line ends within the last two GUI pixels.
        var position = RollingMachineScreen.PROGRESS_POSITION;
        var edge = position.positionTooltip(480, 270, 261, 78, 206, 30);
        assertTrue(edge.x() >= 5);
        assertEquals(261 - 12, edge.x() + 206);
        var shortLine = position.positionTooltip(480, 270, 261, 78, 110, 20);
        assertEquals(261 + 12, shortLine.x());
        assertEquals(78 - 12, shortLine.y());
    }

    @Test void rollingTooltipWrapsBothLanguagesWithoutDroppingTheShortcutOrClippingTheFrame() throws Exception {
        var font = new TextRenderFixture.MetricsFont();
        for (String locale : List.of("en_us", "zh_cn")) {
            String text = TextRenderFixture.language(locale)
                    .get("tooltip.advancedrocketrycommunity.rolling_machine.progress").formatted(37, 100);
            Component longValue = Component.literal((text + " ").repeat(3).strip());
            Component hint = Component.literal(locale.equals("en_us") ? "Show all recipes" : "显示配方");
            for (int width : new int[]{320, 427, 480, 640}) {
                for (int x : new int[]{4, width / 2, width / 2 + 21, width - 4}) {
                    var lines = RollingMachineScreen.progressLines(font, List.of(longValue, hint), width, x);
                    StringBuilder progress = new StringBuilder();
                    for (var line : lines.subList(0, lines.size() - 1)) {
                        progress.append(TextRenderFixture.string(line));
                    }
                    assertEquals(longValue.getString().replace(" ", ""), progress.toString().replace(" ", ""));
                    assertEquals(hint.getString(), TextRenderFixture.string(lines.get(lines.size() - 1)));
                    int widest = lines.stream().mapToInt(font::width).max().orElseThrow();
                    var pos = RollingMachineScreen.PROGRESS_POSITION.positionTooltip(
                            width, 240, x, 78, widest, 10 * lines.size());
                    assertTrue(pos.x() >= 5 && pos.x() + widest + 5 <= width);
                    assertTrue(pos.x() + widest <= x - 12 || pos.x() >= x + 12);
                }
            }
            var plain = RollingMachineScreen.progressLines(font, List.of(Component.literal(text)), 480, 261);
            assertEquals(1, plain.size());
            assertEquals(text, TextRenderFixture.string(plain.get(0)));
        }
    }

    @Test void assemblerProgressHoverAndRecipeShortcutShareTheDrawnBar() {
        var area = PrecisionAssemblerScreen.progressArea();
        assertArrayEquals(new int[]{18, 71, 212, 11},
                new int[]{area.getX(), area.getY(), area.getWidth(), area.getHeight()});
        // GUI fill bounds are half-open, unlike Rect2i.contains in this Minecraft version.
        for (int y = 70; y <= 82; y++) {
            for (int x = 17; x <= 230; x++) {
                boolean drawnPixel = x >= 18 && x <= 229 && y >= 71 && y <= 81;
                assertEquals(drawnPixel, PrecisionAssemblerScreen.isOverProgress(x, y), x + "," + y);
            }
        }
        assertTrue(PrecisionAssemblerScreen.isOverProgress(157.5, 71.0));
        assertTrue(PrecisionAssemblerScreen.isOverProgress(229.9, 81.9));
        assertFalse(PrecisionAssemblerScreen.isOverProgress(17.9, 71.0));
        assertFalse(PrecisionAssemblerScreen.isOverProgress(157.5, 70.9));
        assertFalse(PrecisionAssemblerScreen.isOverProgress(230.0, 81.9));
        assertFalse(PrecisionAssemblerScreen.isOverProgress(229.9, 82.0));
    }

    @Test void assemblerProgressTooltipKeepsTheValueAndAddsTheRecipeHintOnlyWhenAvailable() {
        var plain = PrecisionAssemblerScreen.progressTooltip(37, 120, false);
        assertEquals(1, plain.size());
        var value = assertInstanceOf(TranslatableContents.class, plain.get(0).getContents());
        assertEquals("tooltip.advancedrocketrycommunity.precision_assembler.progress", value.getKey());
        assertArrayEquals(new Object[]{37, 120}, value.getArgs());

        var withRecipe = PrecisionAssemblerScreen.progressTooltip(37, 120, true);
        assertEquals(2, withRecipe.size());
        assertEquals(plain.get(0), withRecipe.get(0));
        var hint = assertInstanceOf(TranslatableContents.class, withRecipe.get(1).getContents());
        assertEquals("jei.tooltip.show.recipes", hint.getKey());
    }

    private static JsonObject assemblerLanguage(String locale) throws Exception {
        var path = Path.of("src/generated/v1.2/resources/assets/advancedrocketrycommunity_v120/lang", locale + ".json");
        return JsonParser.parseString(Files.readString(path)).getAsJsonObject();
    }

    private static void assertLongLabelFits(String text, int available) {
        var label = (text + " ").repeat(12).stripTrailing();
        assertTrue(width(label) > available);
        var line = BoundedTextLayout.fit(label, available, MachineScreenLayoutTest::width);
        assertTrue(line.shortened());
        assertEquals(1.0F, line.scale());
        assertTrue(line.text().endsWith("...") && width(line.text()) <= available);
    }

    @Test void emptyInstallFeedbackFitsOutsideTheWorkstation() {
        String key = "message.advancedrocketrycommunity.suit.missing_module";
        String english = V180EquipmentData.language(false).get(key);
        String chinese = V180EquipmentData.language(true).get(key);
        assertNotEquals(english, chinese);
        for (int scale : new int[]{2, 3}) {
            int w = (1280 + scale - 1) / scale, h = 720 / scale;
            int top = (h - SuitWorkstationScreen.PANEL_HEIGHT) / 2;
            var notice = ScreenNoticeLayout.forContainer(w, h, (w - 176) / 2, top, 176, SuitWorkstationScreen.PANEL_HEIGHT);
            assertTrue(notice.y() + notice.height() <= top || notice.y() >= top + SuitWorkstationScreen.PANEL_HEIGHT);
            for (String text : java.util.List.of(english, chinese)) {
                assertFalse(text.isBlank());
                assertTrue(width(text) <= notice.width() - 8, text);
            }
        }
    }

    @Test void onlyTheUnmodifiedEmptyModuleNoticeUsesWorkstationPlacement() {
        String key = "message.advancedrocketrycommunity.suit.missing_module";
        assertTrue(ScreenActionMessages.missingModule(Component.translatable(key).copy()));
        assertFalse(ScreenActionMessages.missingModule(Component.literal(key)));
        assertFalse(ScreenActionMessages.missingModule(Component.translatable(key).append(" detail")));
        assertFalse(ScreenActionMessages.missingModule(Component.translatable("screen.advancedrocketrycommunity.suit.install")));
    }

    @Test void workstationNoticeLeavesThePanelAndSurvivalHudClear() {
        int panel = SuitWorkstationScreen.PANEL_HEIGHT;
        for (int h = 240; h <= 540; h++) {
            int top = (h - panel) / 2;
            var notice = ScreenNoticeLayout.forWorkstation(427, h, top, panel);
            assertTrue(notice.y() >= 0 && notice.y() + notice.height() <= h - 52);
            assertTrue(notice.y() + notice.height() <= top || notice.y() >= top + panel);
            if (h - 68 - 8 >= top + panel) {
                assertEquals(h - 68, notice.y() + notice.height() / 2);
            } else if (top + panel + notice.height() <= h - 52) {
                assertEquals(top + panel, notice.y());
            } else {
                assertEquals(0, notice.y());
            }
        }
    }

    @Test void workstationRefusalCoversTheActionBarTextAtBothWideProfiles() {
        int panel = SuitWorkstationScreen.PANEL_HEIGHT;
        for (int[] profile : new int[][]{{1280, 720, 2}, {1280, 720, 3}, {2560, 1440, 4}}) {
            int w = (profile[0] + profile[2] - 1) / profile[2], h = profile[1] / profile[2];
            var notice = ScreenNoticeLayout.forWorkstation(w, h, (h - panel) / 2, panel);
            assertEquals(h == 240 ? 0 : 284, notice.y());
            assertTrue(notice.x() >= 0 && notice.x() + notice.width() <= w);
            for (boolean chinese : new boolean[]{false, true}) {
                String text = V180EquipmentData.language(chinese).get("message.advancedrocketrycommunity.suit.missing_module");
                assertFalse(text.isBlank());
                assertTrue(width(text) <= notice.width() - 8, text);
            }
        }
    }

    @Test void suitHintButtonsAndInventoryTitleOccupySeparateRowsAtScalesTwoAndThree() {
        for (int scale : new int[]{2, 3}) {
            assertTrue(SuitWorkstationScreen.PANEL_HEIGHT * scale <= 720);
            assertTrue(75 + 16 + 2 <= SuitWorkstationScreen.HINT_Y);
            assertTrue(SuitWorkstationScreen.HINT_Y + 9 + 3 <= SuitWorkstationScreen.INVENTORY_TITLE_Y);
            assertTrue(SuitWorkstationScreen.INVENTORY_TITLE_Y + 9 + 2 <= SuitWorkstationMenu.INVENTORY_Y - 1);
            for (boolean chinese : new boolean[]{false, true}) {
                String hint = V180EquipmentData.language(chinese).get("screen.advancedrocketrycommunity.suit.remove_hint");
                assertTrue((8 + width(hint) + 8) * scale <= 176 * scale, hint);
            }
        }
    }

    private static int width(String text) { return text.codePoints().map(MachineScreenLayoutTest::advance).sum(); }

    private static int advance(int character) {
        if (character >= 0x2E80) { return 9; }
        String value = Character.toString(character);
        if ("i!.,:;'|".contains(value)) { return 2; }
        if ("l`".contains(value)) { return 3; }
        if ("tI[] ".contains(value)) { return 4; }
        return "fk(){}<>\"*".contains(value) ? 5 : 6;
    }
}
