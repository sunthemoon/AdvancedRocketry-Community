package io.github.sunthemoon.advancedrocketrycommunity.client;

import io.github.sunthemoon.advancedrocketrycommunity.machine.menu.RecipeMenuReason;
import io.github.sunthemoon.advancedrocketrycommunity.machine.multiblock.lifecycle.MultiblockFormationState;
import io.github.sunthemoon.advancedrocketrycommunity.machine.multiblock.pattern.PatternDiagnosticReason;
import io.github.sunthemoon.advancedrocketrycommunity.machine.multiblock.pattern.PatternPosition;
import io.github.sunthemoon.advancedrocketrycommunity.machine.process.ProcessFailureCode;
import io.github.sunthemoon.advancedrocketrycommunity.machine.process.ProcessMachineState;
import io.github.sunthemoon.advancedrocketrycommunity.machine.rolling.RollingMachineMenu;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.client.gui.screens.inventory.tooltip.DefaultTooltipPositioner;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;

/** Original code-drawn industrial panel; it renders only server-synchronized menu state. */
public final class RollingMachineScreen extends BoundedContainerScreen<RollingMachineMenu> {
    private static final int PANEL_TOP = 0xFF26343A;
    private static final int PANEL_BOTTOM = 0xFF131B1E;
    private static final int PANEL_EDGE = 0xFF8AA0A8;
    private static final int RECESS = 0xFF091014;
    private static final int SLOT_EDGE = 0xFFAEBCC0;
    private static final int STEEL = 0xFFCCD7DA;
    private static final int MUTED = 0xFF91A4AA;
    private static final int ALERT = 0xFFFF6B5F;
    private static final int ENERGY = 0xFFF0A342;
    private static final int WATER = 0xFF3A9BD9;
    private static final int PROGRESS = 0xFF62D7C9;
    private static final int PROGRESS_LEFT = 96;
    private static final int PROGRESS_TOP = 43;
    private static final int PROGRESS_WIDTH = 47;
    private static final int PROGRESS_HEIGHT = 12;
    private static final int TOOLTIP_OFFSET = 12;
    private static final int TOOLTIP_EDGE = 5;
    // Vanilla switches sides based on the text width, excluding the frame and its outer margin.
    static final ClientTooltipPositioner PROGRESS_POSITION = (width, height, x, y, textWidth, textHeight) ->
            DefaultTooltipPositioner.INSTANCE.positionTooltip(
                    width - TOOLTIP_EDGE, height, x, y, textWidth, textHeight);
    private static boolean recipeShortcutAvailable;

    public RollingMachineScreen(RollingMachineMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 196;
        imageHeight = 212;
        titleLabelX = 8;
        titleLabelY = 7;
        inventoryLabelX = 17;
        inventoryLabelY = 117;
    }

    public static Rect2i progressArea() {
        return new Rect2i(PROGRESS_LEFT, PROGRESS_TOP, PROGRESS_WIDTH, PROGRESS_HEIGHT);
    }

    public static boolean isOverProgress(double x, double y) {
        return x >= PROGRESS_LEFT && x < PROGRESS_LEFT + PROGRESS_WIDTH
                && y >= PROGRESS_TOP && y < PROGRESS_TOP + PROGRESS_HEIGHT;
    }

    public static void setRecipeShortcutAvailable(boolean available) {
        recipeShortcutAvailable = available;
    }

    static List<Component> progressTooltip(int progress, int totalTicks, boolean showShortcut) {
        Component value = Component.translatable(
                "tooltip.advancedrocketrycommunity.rolling_machine.progress", progress, totalTicks);
        return showShortcut ? List.of(value, Component.translatable("jei.tooltip.show.recipes")) : List.of(value);
    }

    static List<FormattedCharSequence> progressLines(Font font, List<Component> messages, int width, int mouseX) {
        int room = Math.max(mouseX, width - mouseX) - TOOLTIP_OFFSET - TOOLTIP_EDGE;
        var lines = new ArrayList<FormattedCharSequence>();
        for (Component message : messages) {
            lines.addAll(font.split(message, Math.max(1, room)));
        }
        return lines;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderPanelTooltip(GuiGraphics graphics, int mouseX, int mouseY) {
        if (isHovering(58, 27, 12, 43, mouseX, mouseY)) {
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
        } else if (isHovering(76, 27, 12, 43, mouseX, mouseY)) {
            graphics.renderTooltip(
                    font,
                    Component.translatable(
                            "tooltip.advancedrocketrycommunity.water",
                            menu.waterAmount(),
                            menu.waterCapacity()
                    ),
                    mouseX,
                    mouseY
            );
        } else if (isOverProgress(mouseX - leftPos, mouseY - topPos)) {
            var messages = progressTooltip(menu.progress(), menu.totalProcessingTicks(), recipeShortcutAvailable);
            graphics.renderTooltip(font, progressLines(font, messages, graphics.guiWidth(), mouseX),
                    PROGRESS_POSITION, mouseX, mouseY);
        }
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;
        graphics.fillGradient(x, y, x + imageWidth, y + imageHeight, PANEL_TOP, PANEL_BOTTOM);
        graphics.renderOutline(x, y, imageWidth, imageHeight, PANEL_EDGE);
        graphics.fill(x + 4, y + 17, x + imageWidth - 4, y + 113, 0xB5091014);
        graphics.renderOutline(x + 4, y + 17, imageWidth - 8, 96, 0xFF53676E);

        ContainerSlotBackground.draw(graphics, menu.slots, x, y, SLOT_EDGE, RECESS);
        drawVerticalGauge(
                graphics,
                x + 58,
                y + 27,
                12,
                43,
                menu.energyStored(),
                menu.energyCapacity(),
                ENERGY
        );
        drawVerticalGauge(
                graphics,
                x + 76,
                y + 27,
                12,
                43,
                menu.waterAmount(),
                menu.waterCapacity(),
                WATER
        );

        int barX = x + PROGRESS_LEFT;
        int barY = y + PROGRESS_TOP;
        graphics.fill(barX, barY, barX + PROGRESS_WIDTH, barY + PROGRESS_HEIGHT, SLOT_EDGE);
        graphics.fill(barX + 1, barY + 1, barX + PROGRESS_WIDTH - 1, barY + PROGRESS_HEIGHT - 1, RECESS);
        int width = scale(menu.progress(), menu.totalProcessingTicks(), PROGRESS_WIDTH - 4);
        if (width > 0) {
            graphics.fill(barX + 2, barY + 2, barX + 2 + width, barY + PROGRESS_HEIGHT - 2, PROGRESS);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        drawLabel(graphics, title, titleLabelX, titleLabelY, STEEL);
        drawLabel(graphics, playerInventoryTitle, inventoryLabelX, inventoryLabelY, MUTED);

        Component formation = Component.translatable(
                "screen.advancedrocketrycommunity.rolling_machine.formation",
                Component.translatable(enumKey("formation", menu.formationState().name()))
        );
        drawCenteredFit(graphics, formation, 74, formationColor());

        ProcessMachineState state = menu.processState();
        ProcessFailureCode failure = menu.processFailure();
        Component process = Component.translatable(
                "screen.advancedrocketrycommunity.rolling_machine.process",
                Component.translatable(enumKey("process", state.name()))
        );
        drawCenteredFit(graphics, process, 84, processColor(state));

        menu.diagnosticReason().ifPresentOrElse(
                reason -> drawDiagnostic(graphics, reason),
                () -> {
                    if (failure != ProcessFailureCode.NONE) {
                        drawCenteredFit(
                                graphics,
                                menu.recipeReason() == RecipeMenuReason.NONE
                                        ? Component.translatable(enumKey("failure", failure.name()))
                                        : Component.translatable(menu.recipeReason().translationKey()),
                                94,
                                ALERT
                        );
                    }
                }
        );
    }

    private void drawDiagnostic(GuiGraphics graphics, PatternDiagnosticReason reason) {
        BlockPos world = menu.diagnosticWorldPosition().orElse(BlockPos.ZERO);
        PatternPosition local = menu.diagnosticLocalPosition().orElse(new PatternPosition(0, 0, 0));
        drawCenteredFit(
                graphics,
                Component.translatable(enumKey("diagnostic", reason.name())),
                94,
                ALERT
        );
        Component location = Component.translatable(
                "screen.advancedrocketrycommunity.rolling_machine.diagnostic_location",
                world.getX(),
                world.getY(),
                world.getZ(),
                local.x(),
                local.y(),
                local.z()
        );
        drawCenteredFit(graphics, location, 104, MUTED);
    }

    private int formationColor() {
        return menu.formationState() == MultiblockFormationState.FORMED
                ? PROGRESS
                : ALERT;
    }

    private static int processColor(ProcessMachineState state) {
        return switch (state) {
            case RUNNING -> PROGRESS;
            case RECOVERY_REQUIRED, UNSUPPORTED_DATA, INVALID_RECIPE -> ALERT;
            default -> MUTED;
        };
    }

    private static String enumKey(String group, String name) {
        return "status.advancedrocketrycommunity.rolling_machine."
                + group
                + "."
                + name.toLowerCase(Locale.ROOT);
    }

    private void drawCenteredFit(GuiGraphics graphics, Component text, int y, int color) {
        labels.centeredScaled(graphics, font, text, imageWidth / 2, y, imageWidth - 12, color);
    }

    private static void drawVerticalGauge(
            GuiGraphics graphics,
            int x,
            int y,
            int width,
            int height,
            int value,
            int maximum,
            int color
    ) {
        graphics.fill(x, y, x + width, y + height, SLOT_EDGE);
        graphics.fill(x + 1, y + 1, x + width - 1, y + height - 1, RECESS);
        int fillHeight = scale(value, maximum, height - 2);
        if (fillHeight > 0) {
            graphics.fill(
                    x + 2,
                    y + height - 1 - fillHeight,
                    x + width - 2,
                    y + height - 1,
                    color
            );
        }
    }

    private static int scale(int value, int maximum, int pixels) {
        if (maximum <= 0 || value <= 0) {
            return 0;
        }
        return Math.min(pixels, (int) ((long) value * pixels / maximum));
    }
}
