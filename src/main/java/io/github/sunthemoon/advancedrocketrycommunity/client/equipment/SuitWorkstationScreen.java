package io.github.sunthemoon.advancedrocketrycommunity.client.equipment;

import io.github.sunthemoon.advancedrocketrycommunity.client.ContainerSlotBackground;
import io.github.sunthemoon.advancedrocketrycommunity.equipment.suit.ArmorEquipment;
import io.github.sunthemoon.advancedrocketrycommunity.equipment.workstation.SuitWorkstationMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import io.github.sunthemoon.advancedrocketrycommunity.client.BoundedContainerScreen;
import io.github.sunthemoon.advancedrocketrycommunity.client.ScreenText;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

/** Physical-client presentation only. Fixed intents never carry item data. */
public final class SuitWorkstationScreen extends BoundedContainerScreen<SuitWorkstationMenu> {
    public static final int PANEL_HEIGHT = 202;
    public static final int HINT_Y = 94;
    public static final int INVENTORY_TITLE_Y = 108;
    private final Button[] removeButtons = new Button[3];
    public SuitWorkstationScreen(SuitWorkstationMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title); imageHeight = PANEL_HEIGHT; inventoryLabelY = INVENTORY_TITLE_Y;
    }
    @Override protected void init() {
        super.init();
        addRenderableWidget(ScreenText.fitButton(Button.builder(Component.translatable("screen.advancedrocketrycommunity.suit.install"),
                button -> minecraft.gameMode.handleInventoryButtonClick(menu.containerId, 0))
                .bounds(leftPos + 56, topPos + 28, 64, 20).build(), font));
        for (int i = 0; i < 3; i++) {
            final int position = i;
            removeButtons[i] = addRenderableWidget(ScreenText.fitButton(Button.builder(Component.literal("-"), button -> minecraft.gameMode.handleInventoryButtonClick(
                    menu.containerId, hasShiftDown() ? position + 4 : position + 1))
                    .bounds(leftPos + 44 + i * 40, topPos + 75, 22, 16).build(), font));
        }
    }
    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        var part = ArmorEquipment.part(menu.getSlot(0).getItem());
        for (int i = 0; i < removeButtons.length; i++) {
            removeButtons[i].visible = part != null && i < part.positions();
        }
        renderBackground(graphics); super.render(graphics, mouseX, mouseY, partialTick); renderTooltip(graphics, mouseX, mouseY);
    }
    @Override protected void renderLabels(GuiGraphics g, int mouseX, int mouseY) {
        super.renderLabels(g, mouseX, mouseY);
        drawLabel(g, Component.translatable("screen.advancedrocketrycommunity.suit.remove_hint"), 8, HINT_Y, 0xff243440);
    }
    @Override protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        g.fill(leftPos, topPos, leftPos + imageWidth, topPos + imageHeight, 0xff243440);
        g.fill(leftPos + 3, topPos + 3, leftPos + imageWidth - 3, topPos + imageHeight - 3, 0xffd2d8cf);
        ContainerSlotBackground.draw(g, menu.slots, leftPos, topPos, 0xff667c7b, 0xff243440);
        var modules = ArmorEquipment.modules(menu.getSlot(0).getItem());
        var part = ArmorEquipment.part(menu.getSlot(0).getItem());
        for (int i = 0; part != null && i < part.positions(); i++) {
            drawSlot(g, leftPos + 44 + i * 40, topPos + 55);
        }
        if (modules != null) { for (var module : modules) {
            g.renderItem(ItemStack.of(module.stack()), leftPos + 45 + module.position() * 40, topPos + 56);
        } }
    }
    private static void drawSlot(GuiGraphics g, int x, int y) {
        g.fill(x, y, x + 18, y + 18, 0xff667c7b);
        g.fill(x + 1, y + 1, x + 17, y + 17, 0xff243440);
    }
}
