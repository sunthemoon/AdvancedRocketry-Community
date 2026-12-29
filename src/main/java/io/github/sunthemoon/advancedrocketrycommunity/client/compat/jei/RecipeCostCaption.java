package io.github.sunthemoon.advancedrocketrycommunity.client.compat.jei;

import io.github.sunthemoon.advancedrocketrycommunity.client.BoundedTextLayout;
import java.util.Optional;
import java.util.function.ToIntFunction;
import net.minecraft.network.chat.Component;

/** Geometry and overflow policy shared by the recipe draw and hover handlers. */
record RecipeCostCaption(int left, int top, int cardWidth, int bottomLimit) {
    static final RecipeCostCaption PRECISION = new RecipeCostCaption(5, 48, 190, 61);
    static final RecipeCostCaption ROLLING = new RecipeCostCaption(5, 37, 146, 55);

    int width() {
        return cardWidth - 2 * left;
    }

    static Component text(int durationTicks, int energyPerTick) {
        return Component.translatable("jei.advancedrocketrycommunity.process_cost", durationTicks, energyPerTick);
    }

    BoundedTextLayout.Line fit(Component caption, ToIntFunction<String> measure) {
        return BoundedTextLayout.fitPlain(caption.getString(), width(), measure);
    }

    Component display(Component caption, ToIntFunction<String> measure) {
        var line = fit(caption, measure);
        return line.shortened() ? Component.literal(line.text()) : caption;
    }

    boolean contains(double x, double y, int lineHeight) {
        return x >= left && x < left + width() && y >= top && y < Math.min(bottomLimit, top + lineHeight);
    }

    Optional<Component> overflowTooltip(
            Component caption, ToIntFunction<String> measure, double x, double y, int lineHeight
    ) {
        if (!contains(x, y, lineHeight) || measure.applyAsInt(caption.getString()) <= width()) {
            return Optional.empty();
        }
        return Optional.of(caption);
    }
}
