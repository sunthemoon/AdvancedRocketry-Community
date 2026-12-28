package io.github.sunthemoon.advancedrocketrycommunity.client;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import io.github.sunthemoon.advancedrocketrycommunity.ModIdentity;

/** Per-render label bounds and full-text tooltips, in container-local coordinates. */
@Mod.EventBusSubscriber(modid = ModIdentity.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ScreenText {
    private static final int MAX_CACHED_LABELS = 64;
    private static volatile long fontGeneration;
    private final List<Label> shortened = new ArrayList<>();
    private final List<Fit> fits = new ArrayList<>();
    private int fitIndex;
    private long generation = fontGeneration;

    public void clear() { shortened.clear(); fitIndex = 0; }

    @SubscribeEvent public static void registerFontInvalidation(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener((ResourceManagerReloadListener) manager -> invalidateFits());
    }

    static void invalidateFits() { fontGeneration++; }

    private BoundedTextLayout.Line fit(String text, int width, Font font, boolean continued) {
        if (generation != fontGeneration) { fits.clear(); generation = fontGeneration; }
        int index = fitIndex++;
        if (index < fits.size()) {
            Fit fit = fits.get(index);
            if (fit.font() == font && fit.width() == width && fit.continued() == continued && fit.text().equals(text)) {
                return fit.line();
            }
        }
        var line = continued ? BoundedTextLayout.continuedLabel(text, width, font::width)
                : BoundedTextLayout.label(text, width, font::width);
        if (index < MAX_CACHED_LABELS) {
            var fit = new Fit(text, width, font, continued, line);
            if (index < fits.size()) { fits.set(index, fit); } else { fits.add(fit); }
        }
        return line;
    }

    public void draw(GuiGraphics graphics, Font font, Component full, int x, int y, int width, int color) {
        draw(graphics, font, full, x, y, width, color, false);
    }

    public void centered(GuiGraphics graphics, Font font, Component full, int x, int y, int width, int color) {
        draw(graphics, font, full, x, y, width, color, true);
    }

    public void rightAligned(GuiGraphics graphics, Font font, Component full, int x, int y, int width, int color) {
        draw(graphics, font, full, x, y, width, color, false, false, true);
    }

    /** Preserve vanilla's shadow and integer centering when the complete line fits. */
    public void centeredShadow(GuiGraphics graphics, Font font, Component full, int x, int y, int width, int color) {
        if (font.width(full) <= width) {
            graphics.drawCenteredString(font, full, x + width / 2, y, color);
        } else { draw(graphics, font, full, x, y, width, color, true, true, false); }
    }

    /** These status rows historically scale the complete text, rather than abbreviating it. */
    public void centeredScaled(GuiGraphics graphics, Font font, Component full, int center, int y, int width, int color) {
        int measured = font.width(full);
        if (measured <= width) { graphics.drawCenteredString(font, full, center, y, color); return; }
        float scale = (float) width / measured;
        graphics.pose().pushPose();
        try {
            graphics.pose().translate(center, y, 0);
            graphics.pose().scale(scale, scale, 1);
            graphics.drawCenteredString(font, full, 0, 0, color);
        } finally { graphics.pose().popPose(); }
        shortened.add(new Label(full, center - width / 2, y, width, font.lineHeight));
    }

    /** Wrap within an explicitly reserved rectangle; overflow retains the full component on hover. */
    public void wrapped(GuiGraphics graphics, Font font, Component full, int x, int y, int width, int rows, int color) {
        wrapped(graphics, font, full, x, y, width, rows, font.lineHeight, color);
    }

    public void wrapped(GuiGraphics graphics, Font font, Component full, int x, int y, int width, int rows,
                        int lineHeight, int color) {
        if (rows <= 0 || lineHeight <= 0) { throw new IllegalArgumentException("Reserved rows must be positive"); }
        var lines = font.split(full, width);
        boolean overflow = lines.size() > rows;
        for (int index = 0; index < Math.min(rows, lines.size()); index++) {
            if (overflow && index == rows - 1) {
                // Locate the remaining logical text before visual ordering; never join split reason-code fragments.
                var logical = font.getSplitter().splitLines(full, width, net.minecraft.network.chat.Style.EMPTY);
                String text = full.getString();
                int start = 0;
                for (int previous = 0; previous < index; previous++) {
                    String row = logical.get(previous).getString();
                    start = text.indexOf(row, start) + row.length();
                }
                Component remainder = Component.literal(text.substring(start).stripLeading().replace('\n', ' '));
                int registered = shortened.size();
                draw(graphics, font, remainder, x, y + index * lineHeight, width, color, false, false, false,
                        fit(remainder.getString(), width, font, true));
                shortened.subList(registered, shortened.size()).clear();
                shortened.add(new Label(full, x, y, width, rows * lineHeight));
            } else {
                graphics.drawString(font, lines.get(index), x, y + index * lineHeight, color, false);
            }
        }
    }

    private void draw(GuiGraphics graphics, Font font, Component full, int x, int y, int width, int color,
                      boolean centered) {
        draw(graphics, font, full, x, y, width, color, centered, false, false);
    }

    private void draw(GuiGraphics graphics, Font font, Component full, int x, int y, int width, int color,
                      boolean centered, boolean shadow, boolean rightAligned) {
        draw(graphics, font, full, x, y, width, color, centered, shadow, rightAligned,
                fit(full.getString(), width, font, false));
    }

    private void draw(GuiGraphics graphics, Font font, Component full, int x, int y, int width, int color,
                      boolean centered, boolean shadow, boolean rightAligned, BoundedTextLayout.Line line) {
        Component displayed = line.shortened() ? Component.literal(line.text()) : full;
        int measured = font.width(displayed);
        // A styled server notice can be wider than its plain string (for example bold text).
        float scale = measured == 0 ? 1 : Math.min(line.scale(), (float) width / measured);
        float offset = rightAligned ? width - measured * scale : centered ? (width - measured * scale) / 2 : 0;
        graphics.pose().pushPose();
        try {
            graphics.pose().translate(x + offset, y, 0);
            graphics.pose().scale(scale, scale, 1);
            graphics.drawString(font, displayed, 0, 0, color, shadow);
        } finally { graphics.pose().popPose(); }
        if (line.shortened() || scale < 1) { shortened.add(new Label(full, x, y, width, font.lineHeight)); }
    }

    public boolean renderTooltip(GuiGraphics graphics, Font font, int left, int top, int mouseX, int mouseY,
                                 List<Component> details) {
        var full = shortenedAt(mouseX - left, mouseY - top);
        if (full.isEmpty()) { return false; }
        List<Component> lines = new ArrayList<>();
        lines.add(full.orElseThrow());
        lines.addAll(details);
        graphics.renderComponentTooltip(font, lines, mouseX, mouseY);
        return true;
    }

    public boolean renderTooltip(GuiGraphics graphics, Font font, int left, int top, int mouseX, int mouseY) {
        return renderTooltip(graphics, font, left, top, mouseX, mouseY, List.of());
    }

    Optional<Component> shortenedAt(int x, int y) {
        for (Label label : shortened) {
            if (x >= label.x() && x < label.x() + label.width()
                    && y >= label.y() && y < label.y() + label.height()) {
                return Optional.of(label.full());
            }
        }
        return Optional.empty();
    }

    public static Button button(Component label, Button.OnPress press, int x, int y, int width, int height, Font font) {
        return new LabelButton(label, press, x, y, width, height, font);
    }

    /** No vanilla scrolling/scissoring: the full label remains the narration and tooltip. */
    private static final class LabelButton extends Button {
        private final Font metrics;
        private final ScreenText labels = new ScreenText();
        private Tooltip screenTooltip;

        private LabelButton(Component label, OnPress press, int x, int y, int width, int height, Font font) {
            super(x, y, width, height, label, press, DEFAULT_NARRATION);
            metrics = font;
            setMessage(label);
        }

        @Override public void setMessage(Component message) {
            super.setMessage(message);
            updateTooltip();
        }

        @Override public void setTooltip(Tooltip tooltip) {
            screenTooltip = tooltip;
            updateTooltip();
        }

        private void updateTooltip() {
            if (metrics == null) { return; }
            super.setTooltip(screenTooltip != null ? screenTooltip
                    : metrics.width(getMessage()) > getWidth() - 6 ? Tooltip.create(getMessage()) : null);
        }

        @Override public void renderString(GuiGraphics graphics, Font font, int color) {
            if (font.width(getMessage()) <= getWidth() - 6) {
                // Same draw position and shadow as vanilla; keep the component overload for styled text.
                graphics.drawString(font, getMessage(), getX() + getWidth() / 2 - font.width(getMessage()) / 2,
                        getY() + (getHeight() - 9) / 2 + 1, color, true);
                return;
            }
            labels.clear();
            labels.centeredShadow(graphics, font, getMessage(), getX() + 3,
                    getY() + (getHeight() - 9) / 2 + 1, Math.max(1, getWidth() - 6), color);
        }
    }

    private record Label(Component full, int x, int y, int width, int height) { }
    private record Fit(String text, int width, Font font, boolean continued, BoundedTextLayout.Line line) { }
}
