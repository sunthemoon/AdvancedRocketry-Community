package io.github.sunthemoon.advancedrocketrycommunity.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

/** Shared label lifecycle for code-drawn container panels. Slot rendering stays vanilla. */
public abstract class BoundedContainerScreen<T extends AbstractContainerMenu> extends AbstractContainerScreen<T> {
    protected final ScreenText labels = new ScreenText();

    protected BoundedContainerScreen(T menu, Inventory inventory, Component title) { super(menu, inventory, title); }

    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        labels.clear();
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTextTooltips(graphics, mouseX, mouseY);
    }

    protected void renderTextTooltips(GuiGraphics graphics, int mouseX, int mouseY) {
        if (!labels.renderTooltip(graphics, font, leftPos, topPos, mouseX, mouseY)) {
            renderPanelTooltip(graphics, mouseX, mouseY);
        }
    }

    protected void renderPanelTooltip(GuiGraphics graphics, int mouseX, int mouseY) { }

    @Override protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        drawLabel(graphics, title, titleLabelX, titleLabelY, 0x404040);
        drawLabel(graphics, playerInventoryTitle, inventoryLabelX, inventoryLabelY, 0x404040);
    }

    protected void drawLabel(GuiGraphics graphics, Component full, int x, int y, int color) {
        labels.draw(graphics, font, full, x, y, Math.max(1, imageWidth - x - 8), color);
    }

    protected void drawLabel(GuiGraphics graphics, String full, int x, int y, int color) {
        drawLabel(graphics, Component.literal(full), x, y, color);
    }
}
