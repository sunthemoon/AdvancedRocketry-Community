package io.github.sunthemoon.advancedrocketrycommunity.client;

import java.util.Optional;

/** A bounded notice rectangle below a panel, or inset in its unused bottom area on short windows. */
public final class ScreenNoticeLayout {
    private static final int HEIGHT = 17;
    private static final int GAP = 4;
    private static final int HUD_RESERVE = 52; // Hotbar, survival meters and armor.
    private static final int ACTION_BAR_CENTER_FROM_BOTTOM = 68;

    private ScreenNoticeLayout() { }

    public static Bounds bottom(int width, int height) {
        return new Bounds(8, height - 24, width - 16, HEIGHT);
    }

    /** Cover the dim action-bar copy unless the workstation already covers it. */
    static Bounds forWorkstation(int width, int height, int top, int panelHeight) {
        int y = Math.max(top + panelHeight, height - ACTION_BAR_CENTER_FROM_BOTTOM - HEIGHT / 2);
        return new Bounds(8, y + HEIGHT <= height - HUD_RESERVE ? y : 0, width - 16, HEIGHT);
    }

    /** Container slots remain clickable under a notice, so never put the notice over the panel. */
    public static Bounds forContainer(int width, int height, int left, int top, int panelWidth, int panelHeight) {
        Bounds bottom = bottom(width, height);
        boolean intersects = bottom.x() < left + panelWidth && bottom.x() + bottom.width() > left
                && bottom.y() < top + panelHeight && bottom.y() + bottom.height() > top;
        return intersects ? new Bounds(8, 0, width - 16, HEIGHT) : bottom;
    }

    /** The terminal already renders this status, including its code and full-text hover. */
    static Optional<Bounds> forTerminalStatus(int width, int height, int left, int top, int panelWidth, int panelHeight) {
        // Stay within the panel columns, clear of recipe browsers on either side.
        if (left < 0 || left + panelWidth > width) { return Optional.empty(); }
        int below = top + panelHeight + GAP;
        if (below + HEIGHT <= height - HUD_RESERVE) {
            return Optional.of(new Bounds(left, below, panelWidth, HEIGHT));
        }
        // At 270 logical pixels the margin above the terminal is only 18 pixels.
        if (top > HEIGHT) {
            return Optional.of(new Bounds(left, Math.max(0, top - HEIGHT - GAP), panelWidth, HEIGHT));
        }
        return Optional.empty();
    }

    public static Optional<Bounds> forPanel(int width, int height, int left, int top, int panelWidth,
                                           int panelHeight, int contentBottom) {
        Bounds bottom = bottom(width, height);
        if (bottom.y() >= top + panelHeight + GAP) { return Optional.of(bottom); }
        Bounds inset = new Bounds(left + GAP, top + panelHeight - GAP - HEIGHT, panelWidth - 2 * GAP, HEIGHT);
        // The panel already shows countdown/status. Do not cover it when a resource pack needs all status rows.
        return inset.y() >= contentBottom + GAP && inset.x() >= 0 && inset.y() >= 0
                && inset.x() + inset.width() <= width && inset.y() + inset.height() <= height
                ? Optional.of(inset) : Optional.empty();
    }

    public record Bounds(int x, int y, int width, int height) { }
}
