package io.github.sunthemoon.advancedrocketrycommunity.client.compat.jei;

import io.github.sunthemoon.advancedrocketrycommunity.client.BoundedTextLayout;
import java.util.Optional;
import java.util.function.ToIntFunction;
import net.minecraft.network.chat.Component;

/** Geometry and overflow policy shared by the recipe draw and hover handlers. */
final class PrecisionRecipeCostCaption {
    static final int CARD_WIDTH = 190;
    static final int CARD_HEIGHT = 61;
    static final int LEFT = 5;
    static final int TOP = 48;
    static final int WIDTH = CARD_WIDTH - 2 * LEFT;

    private PrecisionRecipeCostCaption() { }

    static Component text(int durationTicks, int energyPerTick) {
        return Component.translatable("jei.advancedrocketrycommunity.process_cost", durationTicks, energyPerTick);
    }

    static BoundedTextLayout.Line fit(Component caption, ToIntFunction<String> width) {
        return BoundedTextLayout.fitPlain(caption.getString(), WIDTH, width);
    }

    static boolean contains(double x, double y, int lineHeight) {
        return x >= LEFT && x < LEFT + WIDTH && y >= TOP && y < Math.min(CARD_HEIGHT, TOP + lineHeight);
    }

    static Optional<Component> overflowTooltip(
            Component caption, ToIntFunction<String> width, double x, double y, int lineHeight
    ) {
        if (!contains(x, y, lineHeight) || width.applyAsInt(caption.getString()) <= WIDTH) {
            return Optional.empty();
        }
        return Optional.of(caption);
    }
}
