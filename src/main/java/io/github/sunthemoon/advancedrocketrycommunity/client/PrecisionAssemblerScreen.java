package io.github.sunthemoon.advancedrocketrycommunity.client;

import io.github.sunthemoon.advancedrocketrycommunity.machine.menu.RecipeMenuReason;
import io.github.sunthemoon.advancedrocketrycommunity.machine.multiblock.lifecycle.MultiblockFormationState;
import io.github.sunthemoon.advancedrocketrycommunity.machine.multiblock.pattern.PatternPosition;
import io.github.sunthemoon.advancedrocketrycommunity.machine.precision.PrecisionAssemblerMenu;
import io.github.sunthemoon.advancedrocketrycommunity.machine.process.ProcessFailureCode;
import io.github.sunthemoon.advancedrocketrycommunity.machine.process.ProcessMachineState;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

/** Code-drawn panel; only the server menu supplies machine state and resources. */
public final class PrecisionAssemblerScreen extends BoundedContainerScreen<PrecisionAssemblerMenu> {
    public static final int RESOURCE_LABEL_Y = 23;
    public static final int OUTPUT_LABEL_RIGHT = 230;
    public static final int ENERGY_GAUGE_Y = 34;
    public static final int ENERGY_GAUGE_HEIGHT = 37;
    static final int PANEL_WIDTH = 244;
    static final int TITLE_LABEL_LEFT = 9;
    static final int INVENTORY_LABEL_LEFT = 18;
    static final int PANEL_LABEL_RIGHT = PANEL_WIDTH - 9;
    static final int ENERGY_GAUGE_LEFT = 151;
    static final int ENERGY_GAUGE_WIDTH = 14;
    static final int INPUT_LABEL_LEFT = 18;
    static final int INPUT_LABEL_RIGHT = ENERGY_GAUGE_LEFT - 4;
    static final int OUTPUT_LABEL_LEFT = ENERGY_GAUGE_LEFT + ENERGY_GAUGE_WIDTH + 4;
    public static final int INPUT_LABEL_WIDTH = INPUT_LABEL_RIGHT - INPUT_LABEL_LEFT;
    public static final int OUTPUT_LABEL_WIDTH = OUTPUT_LABEL_RIGHT - OUTPUT_LABEL_LEFT;
    static final int STATUS_LABEL_INSET = 6;
    private static final int PROGRESS_LEFT = 18;
    private static final int PROGRESS_TOP = 71;
    private static final int PROGRESS_WIDTH = 212;
    private static final int PROGRESS_HEIGHT = 11;
    private static final int PANEL_TOP = 0xFF253541;
    private static final int PANEL_BOTTOM = 0xFF111A22;
    private static final int PANEL_EDGE = 0xFF91AEB9;
    private static final int RECESS = 0xFF08141B;
    private static final int SLOT_EDGE = 0xFFC4D7DC;
    private static final int TEXT = 0xFFDFEBEC;
    private static final int MUTED = 0xFF9AB1B8;
    private static final int ALERT = 0xFFFF746C;
    private static final int ENERGY = 0xFFF0B15A;
    private static final int ACTIVE = 0xFF61D7D3;
    // Set by the optional recipe browser's client-thread runtime callbacks.
    private static boolean recipeShortcutAvailable;
    @Nullable private Component drawnLocation;

    public PrecisionAssemblerScreen(PrecisionAssemblerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = PANEL_WIDTH;
        imageHeight = 225;
        titleLabelX = TITLE_LABEL_LEFT;
        titleLabelY = 7;
        inventoryLabelX = INVENTORY_LABEL_LEFT;
        inventoryLabelY = 133;
    }

    public static Rect2i progressArea() {
        return new Rect2i(PROGRESS_LEFT, PROGRESS_TOP, PROGRESS_WIDTH, PROGRESS_HEIGHT);
    }

    public static void setRecipeShortcutAvailable(boolean available) {
        recipeShortcutAvailable = available;
    }

    public static boolean isOverProgress(double x, double y) {
        return x >= PROGRESS_LEFT && x < PROGRESS_LEFT + PROGRESS_WIDTH
                && y >= PROGRESS_TOP && y < PROGRESS_TOP + PROGRESS_HEIGHT;
    }

    static List<Component> progressTooltip(int progress, int totalTicks, boolean showShortcut) {
        Component value = Component.translatable(
                "tooltip.advancedrocketrycommunity.precision_assembler.progress", progress, totalTicks);
        return showShortcut ? List.of(value, Component.translatable("jei.tooltip.show.recipes")) : List.of(value);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderTextTooltips(GuiGraphics graphics, int mouseX, int mouseY) {
        // Use the coordinates drawn with this diagnostic, not a second read of the menu during hover.
        List<Component> details = drawnLocation != null && isHovering(8, 109, 228, 11, mouseX, mouseY)
                ? List.of(drawnLocation) : List.of();
        if (labels.renderTooltip(graphics, font, leftPos, topPos, mouseX, mouseY, details)) {
            return;
        }
        if (isOverProgress(mouseX - leftPos, mouseY - topPos)) {
            graphics.renderComponentTooltip(font,
                    progressTooltip(menu.progress(), menu.totalProcessingTicks(), recipeShortcutAvailable),
                    mouseX, mouseY);
        } else if (isHovering(151, ENERGY_GAUGE_Y, 14, ENERGY_GAUGE_HEIGHT, mouseX, mouseY)) {
            graphics.renderTooltip(font, Component.translatable(
                    "tooltip.advancedrocketrycommunity.energy",
                    menu.energyStored(), menu.energyCapacity()), mouseX, mouseY);
        } else if (drawnLocation != null && isHovering(8, 109, 228, 21, mouseX, mouseY)) {
            graphics.renderTooltip(font, drawnLocation, mouseX, mouseY);
        }
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;
        graphics.fillGradient(x, y, x + imageWidth, y + imageHeight, PANEL_TOP, PANEL_BOTTOM);
        graphics.renderOutline(x, y, imageWidth, imageHeight, PANEL_EDGE);
        graphics.fill(x + 4, y + 18, x + imageWidth - 4, y + 131, 0xB508141B);
        graphics.renderOutline(x + 4, y + 18, imageWidth - 8, 113, 0xFF536F79);

        ContainerSlotBackground.draw(graphics, menu.slots, x, y, SLOT_EDGE, RECESS);
        drawVerticalGauge(graphics, x + ENERGY_GAUGE_LEFT, y + ENERGY_GAUGE_Y, ENERGY_GAUGE_WIDTH, ENERGY_GAUGE_HEIGHT,
                menu.energyStored(), menu.energyCapacity(), ENERGY);

        int barX = x + PROGRESS_LEFT;
        int barY = y + PROGRESS_TOP;
        graphics.fill(barX, barY, barX + PROGRESS_WIDTH, barY + PROGRESS_HEIGHT, SLOT_EDGE);
        graphics.fill(barX + 1, barY + 1, barX + PROGRESS_WIDTH - 1, barY + PROGRESS_HEIGHT - 1, RECESS);
        int width = scale(menu.progress(), menu.totalProcessingTicks(), PROGRESS_WIDTH - 4);
        if (width > 0) {
            graphics.fill(barX + 2, barY + 2, barX + 2 + width, barY + PROGRESS_HEIGHT - 2, ACTIVE);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        labels.draw(graphics, font, title, titleLabelX, titleLabelY, PANEL_LABEL_RIGHT - titleLabelX, TEXT);
        labels.draw(graphics, font, playerInventoryTitle, inventoryLabelX, inventoryLabelY,
                PANEL_LABEL_RIGHT - inventoryLabelX, MUTED);
        drawResourceLabels(graphics, font, labels, Component.translatable(
                "screen.advancedrocketrycommunity.precision_assembler.inputs"),
                Component.translatable("screen.advancedrocketrycommunity.precision_assembler.outputs"));
        for (int slot = 0; slot < 5; slot++) {
            graphics.drawCenteredString(font, Integer.toString(slot), 26 + slot * 22, 56, MUTED);
        }
        for (int slot = 0; slot < 2; slot++) {
            graphics.drawCenteredString(font, Integer.toString(slot), 195 + slot * 22, 56, MUTED);
        }

        drawStatus(graphics, Component.translatable(
                "screen.advancedrocketrycommunity.precision_assembler.formation",
                Component.translatable(statusKey("formation", menu.formationState().name()))),
                88, menu.formationState() == MultiblockFormationState.FORMED ? ACTIVE : ALERT);
        ProcessMachineState state = menu.processState();
        drawStatus(graphics, Component.translatable(
                "screen.advancedrocketrycommunity.precision_assembler.process",
                Component.translatable(statusKey("process", state.name()))),
                99, processColor(state));

        drawnLocation = null;
        menu.diagnosticReason().ifPresentOrElse(
                reason -> {
                    drawStatus(graphics, Component.translatable(statusKey("diagnostic", reason.name())),
                            110, ALERT);
                    drawnLocation = diagnosticLocation();
                    drawCenteredFit(graphics, drawnLocation, 121, MUTED);
                },
                () -> {
                    ProcessFailureCode failure = menu.processFailure();
                    if (failure != ProcessFailureCode.NONE) {
                        drawStatus(graphics,
                                menu.recipeReason() == RecipeMenuReason.NONE
                                        ? Component.translatable(statusKey("failure", failure.name()))
                                        : Component.translatable(menu.recipeReason().translationKey()),
                                110, ALERT);
                    }
                }
        );
    }

    private Component diagnosticLocation() {
        BlockPos world = menu.diagnosticWorldPosition().orElse(BlockPos.ZERO);
        PatternPosition local = menu.diagnosticLocalPosition().orElse(new PatternPosition(0, 0, 0));
        return Component.translatable(
                "screen.advancedrocketrycommunity.precision_assembler.diagnostic_location",
                world.getX(), world.getY(), world.getZ(), local.x(), local.y(), local.z());
    }

    static void drawResourceLabels(GuiGraphics graphics, net.minecraft.client.gui.Font font, ScreenText labels,
                                   Component inputs, Component outputs) {
        labels.draw(graphics, font, inputs, INPUT_LABEL_LEFT, RESOURCE_LABEL_Y, INPUT_LABEL_WIDTH, MUTED);
        labels.rightAligned(graphics, font, outputs, OUTPUT_LABEL_LEFT,
                RESOURCE_LABEL_Y, OUTPUT_LABEL_WIDTH, MUTED);
        labels.centered(graphics, font, Component.literal("FE"), ENERGY_GAUGE_LEFT,
                RESOURCE_LABEL_Y, ENERGY_GAUGE_WIDTH, MUTED);
    }

    private static int processColor(ProcessMachineState state) {
        return switch (state) {
            case RUNNING -> ACTIVE;
            case RECOVERY_REQUIRED, UNSUPPORTED_DATA, INVALID_RECIPE -> ALERT;
            default -> MUTED;
        };
    }

    private static String statusKey(String group, String name) {
        return "status.advancedrocketrycommunity.precision_assembler."
                + group + "." + name.toLowerCase(Locale.ROOT);
    }

    private void drawStatus(GuiGraphics graphics, Component value, int y, int color) {
        labels.centeredShadow(graphics, font, value, STATUS_LABEL_INSET, y, imageWidth - 2 * STATUS_LABEL_INSET, color);
    }

    /** Coordinates are a single value: keep both triples visible and offer the unscaled line on hover. */
    private void drawCenteredFit(GuiGraphics graphics, Component value, int y, int color) {
        labels.centeredScaled(graphics, font, value, imageWidth / 2, y, imageWidth - 2 * STATUS_LABEL_INSET, color);
    }

    private static void drawVerticalGauge(
            GuiGraphics graphics,
            int x,
            int y,
            int width,
            int height,
            int value,
            int capacity,
            int color
    ) {
        graphics.fill(x, y, x + width, y + height, SLOT_EDGE);
        graphics.fill(x + 1, y + 1, x + width - 1, y + height - 1, RECESS);
        int fillHeight = scale(value, capacity, height - 2);
        if (fillHeight > 0) {
            graphics.fill(x + 2, y + height - 1 - fillHeight,
                    x + width - 2, y + height - 1, color);
        }
    }

    private static int scale(int value, int maximum, int pixels) {
        if (maximum <= 0 || value <= 0) {
            return 0;
        }
        return Math.min(pixels, (int) ((long) value * pixels / maximum));
    }
}
