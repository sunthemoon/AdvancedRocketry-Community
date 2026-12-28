package io.github.sunthemoon.advancedrocketrycommunity.client;

import io.github.sunthemoon.advancedrocketrycommunity.testsupport.UnstartedServer;
import java.util.Map;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;

/** Menu scalars without Forge registration; real menu view and screen adapter methods still execute. */
final class ScreenAdapterFixture {
    static <T> T menu(Class<T> type, ContainerData data) {
        T menu = UnstartedServer.allocate(type);
        UnstartedServer.set(type, menu, "data", data);
        return menu;
    }
    static Inventory inventory() {
        return new Inventory(null) {
            @Override public Component getDisplayName() { return Component.literal("Inventory"); }
        };
    }
    static void font(Screen screen) {
        UnstartedServer.set(Screen.class, screen, "font", new TextRenderFixture.MetricsFont());
    }
    static void language(Map<String, String> strings) {
        Language.inject(new Language() {
            @Override public String getOrDefault(String key, String fallback) { return strings.getOrDefault(key, fallback); }
            @Override public boolean has(String key) { return strings.containsKey(key); }
            @Override public boolean isDefaultRightToLeft() { return false; }
            @Override public FormattedCharSequence getVisualOrder(FormattedText text) {
                return FormattedCharSequence.forward(text.getString(), Style.EMPTY);
            }
        });
    }
    private ScreenAdapterFixture() { }
}
