package io.github.sunthemoon.advancedrocketrycommunity.client;

import io.github.sunthemoon.advancedrocketrycommunity.satellite.mission.MissionStatus;
import io.github.sunthemoon.advancedrocketrycommunity.satellite.mission.RewardEntry;
import io.github.sunthemoon.advancedrocketrycommunity.satellite.mission.SatelliteOperationCode;
import io.github.sunthemoon.advancedrocketrycommunity.satellite.model.SatelliteKind;
import io.github.sunthemoon.advancedrocketrycommunity.satellite.network.SatelliteTerminalViewCache;
import io.github.sunthemoon.advancedrocketrycommunity.satellite.network.SatelliteTerminalViewPacket;
import io.github.sunthemoon.advancedrocketrycommunity.satellite.terminal.SatelliteTerminalBlockEntity;
import io.github.sunthemoon.advancedrocketrycommunity.satellite.terminal.SatelliteTerminalMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.ForgeRegistries;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/** Community-authored telemetry console with visible mission and discovery progress. */
public final class SatelliteTerminalScreen extends AbstractContainerScreen<SatelliteTerminalMenu> {
    private final ScreenText text = new ScreenText();
    private static final int PANEL_TOP = 0xFF18303A;
    private static final int PANEL_BOTTOM = 0xFF0B151B;
    private static final int EDGE = 0xFF5CA8B8;
    private static final int RECESS = 0xFF071014;
    private static final int TEXT = 0xFFDCECF0;
    private static final int MUTED = 0xFF87A4AC;
    private static final int CYAN = 0xFF52D7E8;
    private static final int GOLD = 0xFFFFC857;
    private static final int GREEN = 0xFF6DDB9C;
    private static final int RED = 0xFFFF6B66;
    /** ADR-051 delivery panel to the right of the console. */
    private static final int PANEL_X = 228;
    private static final int PANEL_WIDTH = 118;
    private static final String DELIVERY = "screen.advancedrocketrycommunity.satellite.delivery.";

    public SatelliteTerminalScreen(SatelliteTerminalMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 352;
        imageHeight = 234;
        titleLabelX = 9;
        titleLabelY = 7;
        inventoryLabelX = 31;
        inventoryLabelY = 141;
    }

    @Override
    protected void init() {
        super.init();
        addRenderableWidget(button(10, 83, 18, "<", SatelliteTerminalMenu.BUTTON_PREVIOUS));
        addRenderableWidget(button(196, 83, 18, ">", SatelliteTerminalMenu.BUTTON_NEXT));
        addRenderableWidget(button(6, 105, 44,
                "screen.advancedrocketrycommunity.satellite.assemble_short",
                SatelliteTerminalMenu.BUTTON_ASSEMBLE));
        Button launch = button(52, 105, 46, "screen.advancedrocketrycommunity.satellite.launch_short",
                SatelliteTerminalMenu.BUTTON_LAUNCH);
        launch.setTooltip(net.minecraft.client.gui.components.Tooltip.create(
                launch.getMessage().copy().append("\n").append(Component.translatable("screen.advancedrocketrycommunity.satellite.launch"))));
        addRenderableWidget(launch);
        addRenderableWidget(button(100, 105, 46,
                "screen.advancedrocketrycommunity.satellite.claim",
                SatelliteTerminalMenu.BUTTON_CLAIM));
        addRenderableWidget(button(148, 105, 66,
                "screen.advancedrocketrycommunity.satellite.cancel",
                SatelliteTerminalMenu.BUTTON_CANCEL));
        Button decommission = button(10, 123, 76,
                "screen.advancedrocketrycommunity.satellite.decommission",
                SatelliteTerminalMenu.BUTTON_DECOMMISSION);
        decommission.setTooltip(net.minecraft.client.gui.components.Tooltip.create(
                decommission.getMessage().copy().append("\n").append(Component.translatable("tooltip.advancedrocketrycommunity.satellite.decommission"))));
        addRenderableWidget(decommission);
        Button unlink = button(90, 123, 76,
                "screen.advancedrocketrycommunity.satellite.unlink",
                SatelliteTerminalMenu.BUTTON_UNLINK);
        unlink.setTooltip(net.minecraft.client.gui.components.Tooltip.create(
                unlink.getMessage().copy().append("\n").append(Component.translatable("tooltip.advancedrocketrycommunity.satellite.unlink"))));
        addRenderableWidget(unlink);
        addRenderableWidget(button(PANEL_X, 18, 16, "<", SatelliteTerminalMenu.BUTTON_OPTION_PREVIOUS));
        addRenderableWidget(button(PANEL_X + PANEL_WIDTH - 16, 18, 16, ">", SatelliteTerminalMenu.BUTTON_OPTION_NEXT));
        addRenderableWidget(button(PANEL_X, 128, 58, DELIVERY + "withdraw", SatelliteTerminalMenu.BUTTON_WITHDRAW));
        addRenderableWidget(button(PANEL_X + 60, 128, 58, DELIVERY + "page", SatelliteTerminalMenu.BUTTON_PAGE));
    }

    @Override
    public void removed() {
        super.removed();
        SatelliteTerminalViewCache.clear();
    }

    /** The server-selected view for this menu, once it has arrived (ADR-049 section 10). */
    private Optional<SatelliteTerminalViewPacket> view() {
        return SatelliteTerminalViewCache.view(menu.containerId);
    }

    private Button button(int x, int y, int width, String label, int buttonId) {
        Component text = label.length() == 1 ? Component.literal(label) : Component.translatable(label);
        return ScreenText.fitButton(Button.builder(text, ignored -> {
            if (minecraft != null && minecraft.gameMode != null) {
                minecraft.gameMode.handleInventoryButtonClick(menu.containerId, buttonId);
            }
        }).bounds(leftPos + x, topPos + y, width, 16).build(), font);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        text.clear();
        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
        if (isHovering(181, 19, 32, 31, mouseX, mouseY)) {
            graphics.renderTooltip(
                    font,
                    Component.translatable(
                            "tooltip.advancedrocketrycommunity.energy",
                            menu.energyStored(),
                            menu.energyCapacity()
                    ),
                    mouseX,
                    mouseY
            );
        }
        text.renderTooltip(graphics, font, leftPos, topPos, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;
        graphics.fillGradient(x, y, x + imageWidth, y + imageHeight, PANEL_TOP, PANEL_BOTTOM);
        graphics.renderOutline(x, y, imageWidth, imageHeight, EDGE);
        graphics.fill(x + 6, y + 17, x + 218, y + 83, 0xC9081116);
        graphics.renderOutline(x + 6, y + 17, 212, 66, 0xFF355D67);
        graphics.fill(x + PANEL_X - 3, y + 4, x + PANEL_X + PANEL_WIDTH + 3, y + imageHeight - 4, 0xC9081116);
        graphics.renderOutline(x + PANEL_X - 3, y + 4, PANEL_WIDTH + 6, imageHeight - 8, 0xFF355D67);

        drawOrbit(graphics, x + 149, y + 34);
        drawEnergy(graphics, x + 181, y + 19);
        ContainerSlotBackground.draw(graphics, menu.slots, x, y, 0xFF7897A0, RECESS);
        graphics.fill(x + 96, y + 61, x + 105, y + 65, MUTED);
        graphics.fill(x + 158, y + 61, x + 178, y + 65, MUTED);
        graphics.fill(x + 176, y + 59, x + 179, y + 67, MUTED);

        int remaining = menu.remainingSeconds();
        int duration = menu.missionDurationSeconds();
        int progressWidth = duration <= 0
                ? 0
                : Math.max(2, 158 - Math.min(158, remaining * 158 / duration));
        graphics.fill(x + 10, y + 139, x + 168, y + 141, RECESS);
        if (menu.missionStatus().isPresent()) {
            graphics.fill(x + 10, y + 139, x + 10 + progressWidth, y + 141,
                    menu.missionStatus().orElseThrow() == MissionStatus.READY ? GOLD : CYAN);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        text.draw(graphics, font, title, titleLabelX, titleLabelY, 209, TEXT);
        text.draw(graphics, font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, 187, MUTED);
        text.draw(graphics,
                font,
                Component.translatable(
                        "screen.advancedrocketrycommunity.satellite.research",
                        menu.researchBalance()
                ),
                10,
                23,
                112,
                GOLD
        );
        text.draw(graphics,
                font,
                Component.translatable(
                        "screen.advancedrocketrycommunity.satellite.power_short",
                        menu.energyStored()
                ),
                10,
                35,
                112,
                menu.energyStored() >= SatelliteTerminalBlockEntity.LAUNCH_POWER_THRESHOLD ? GREEN : RED
        );

        ResourceLocation target = menu.selectedTarget()
                .or(() -> view().flatMap(value -> value.target().id()))
                .orElse(null);
        Component targetName = target == null
                ? Component.translatable("screen.advancedrocketrycommunity.satellite.no_target")
                : BodyDisplayNames.bodyName(target.toString());
        Component targetDisplay = target == null
                ? targetName
                : Component.empty()
                        .append(targetName)
                        .append(" / ")
                        .append(Component.translatable(menu.targetDiscovered()
                                ? "screen.advancedrocketrycommunity.satellite.discovered"
                                : "screen.advancedrocketrycommunity.satellite.unknown"));
        text.centered(graphics,
                font,
                targetDisplay,
                SatelliteScreenLayout.TERMINAL_SELECTION_X,
                SatelliteScreenLayout.TERMINAL_TARGET_Y,
                SatelliteScreenLayout.TERMINAL_SELECTION_WIDTH,
                menu.targetDiscovered() ? GREEN : GOLD
        );

        Component mission = menu.missionStatus()
                .<Component>map(status -> Component.translatable(
                        "screen.advancedrocketrycommunity.satellite.mission."
                                + status.name().toLowerCase(Locale.ROOT),
                        Math.max(0, menu.remainingSeconds())
                ))
                .or(this::kindLine)
                .orElse(Component.translatable("screen.advancedrocketrycommunity.satellite.mission.none"));
        text.draw(graphics, font, mission, 10, 73, 204, MUTED);

        SatelliteOperationCode status = menu.status();
        text.draw(graphics,
                font,
                Component.translatable(status.translationKey()).append(" [" + status.name() + "]"),
                SatelliteScreenLayout.TERMINAL_SELECTION_X,
                SatelliteScreenLayout.TERMINAL_STATUS_Y,
                SatelliteScreenLayout.TERMINAL_SELECTION_WIDTH,
                isError(status) || !menu.ownedByViewer() ? RED : MUTED
        );
        view().ifPresent(current -> renderDelivery(graphics, current));
    }

    /** ADR-051: the selected instance or product, the reward buffer and this terminal's bound missions. */
    private void renderDelivery(GuiGraphics graphics, SatelliteTerminalViewPacket view) {
        text(graphics, Component.translatable(DELIVERY + "title"), 7, CYAN);
        int y = 38;
        if (view.instanceView().isPresent()) {
            ResourceLocation type = view.instance().id().orElseThrow();
            centered(graphics, Component.translatable(DELIVERY + "instance", Component.translatableWithFallback(
                    "asteroid_type." + type.getNamespace() + "." + type.getPath(), type.toString()),
                    view.instance().position() + 1, view.instance().size()), 22, TEXT);
            text(graphics, Component.translatable(DELIVERY + "expires", view.instanceView().orElseThrow().expiresInSeconds()),
                    y, MUTED);
            y = entries(graphics, view.instanceView().orElseThrow().yield(), y + 9, 4);
        } else if (view.product().id().isPresent()) {
            centered(graphics, Component.translatable(DELIVERY + "product", itemName(view.product().id().orElseThrow()),
                    view.product().position() + 1, view.product().size()), 22, TEXT);
        } else {
            centered(graphics, Component.translatable(DELIVERY + "none_short"), 22, MUTED);
        }
        int items = view.buffer().stream().mapToInt(RewardEntry::count).sum();
        text(graphics, Component.translatable(DELIVERY + "buffer", items, SatelliteTerminalViewPacket.MAX_BUFFER_ITEMS), 88,
                items > 0 ? GOLD : MUTED);
        entries(graphics, view.buffer(), 99, 3);
        text(graphics, Component.translatable(DELIVERY + "deliveries", view.missionPages() == 0 ? 0 : view.missionPage() + 1,
                view.missionPages()), 148, CYAN);
        if (view.missions().isEmpty()) {
            text(graphics, Component.translatable(DELIVERY + "no_deliveries"), 159, MUTED);
        }
        int line = 159;
        for (SatelliteTerminalViewPacket.MissionSummary mission : view.missions()) {
            text(graphics, Component.translatable(DELIVERY + "mission",
                    Component.translatable("mission_kind.advancedrocketrycommunity." + mission.kind().id()),
                    mission.status().name(), mission.remainingSeconds(), mission.rewardItems()), line,
                    mission.status() == MissionStatus.READY ? GOLD : TEXT);
            line += 9;
        }
    }

    private int entries(GuiGraphics graphics, List<RewardEntry> entries, int y, int maximum) {
        int shown = entries.size() > maximum ? maximum - 1 : entries.size();
        for (int index = 0; index < shown; index++) {
            text(graphics, Component.translatable(DELIVERY + "entry", entries.get(index).count(),
                    itemName(entries.get(index).item())), y, TEXT);
            y += 9;
        }
        if (entries.size() > maximum) {
            text(graphics, Component.translatable(DELIVERY + "more", entries.size() - shown), y, MUTED);
            y += 9;
        }
        return y;
    }

    private void text(GuiGraphics graphics, Component component, int y, int color) {
        text.draw(graphics, font, component, PANEL_X, y, PANEL_WIDTH, color);
    }

    private void centered(GuiGraphics graphics, Component component, int y, int color) {
        text.centered(graphics, font, component, PANEL_X + 18, y, PANEL_WIDTH - 36, color);
    }

    private static Component itemName(ResourceLocation id) {
        Item item = ForgeRegistries.ITEMS.getValue(id);
        return item == null || item == Items.AIR ? Component.literal(id.toString())
                : new ItemStack(item).getHoverName();
    }

    /** A non-data satellite has no data mission: show its kind and orbit instead. */
    private Optional<Component> kindLine() {
        SatelliteTerminalViewPacket current = view().orElse(null);
        if (current == null || current.kind().isEmpty() || current.kind().orElseThrow() == SatelliteKind.DATA) {
            return Optional.empty();
        }
        Component kind = Component.translatable("satellite_kind.advancedrocketrycommunity."
                + current.kind().orElseThrow().id());
        return Optional.of(current.orbitBody()
                .<Component>map(body -> Component.translatable("screen.advancedrocketrycommunity.satellite.kind_orbit",
                        kind, BodyDisplayNames.bodyName(body.toString())))
                .orElse(Component.translatable("screen.advancedrocketrycommunity.satellite.kind_idle", kind)));
    }

    private static void drawOrbit(GuiGraphics graphics, int centerX, int centerY) {
        graphics.renderOutline(centerX - 23, centerY - 12, 46, 25, 0xFF325B68);
        graphics.fill(centerX - 5, centerY - 5, centerX + 6, centerY + 6, 0xFF3E9BC2);
        graphics.fill(centerX + 17, centerY - 2, centerX + 21, centerY + 2, GOLD);
        graphics.fill(centerX + 19, centerY - 5, centerX + 20, centerY + 5, 0xFFB7903D);
    }

    private void drawEnergy(GuiGraphics graphics, int x, int y) {
        graphics.renderOutline(x, y, 32, 31, 0xFF517580);
        graphics.fill(x + 3, y + 25, x + 29, y + 28, RECESS);
        int width = menu.energyCapacity() <= 0
                ? 0
                : Math.min(26, menu.energyStored() * 26 / menu.energyCapacity());
        graphics.fill(x + 3, y + 25, x + 3 + width, y + 28, CYAN);
        graphics.fill(x + 14, y + 5, x + 18, y + 14, GOLD);
        graphics.fill(x + 11, y + 11, x + 15, y + 20, GOLD);
    }

    private static boolean isError(SatelliteOperationCode code) {
        return switch (code) {
            case SUCCESS, IDEMPOTENT, PENDING_DISCOVERY, ALREADY_CLAIMED, REGISTRY_PENDING -> false;
            default -> true;
        };
    }
}
