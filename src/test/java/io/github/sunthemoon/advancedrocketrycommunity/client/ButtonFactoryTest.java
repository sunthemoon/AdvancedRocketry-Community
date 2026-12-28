package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;
import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.narration.NarrationThunk;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ButtonFactoryTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }
    @Test void factoryUsesTheVisibleButtonAndFullMessageForPressTooltipAndNarration() throws Exception {
        var pressed = new AtomicReference<Button>();
        Button button = button("An extremely long action label", pressed::set);
        var tooltip = Tooltip.create(Component.literal("Screen explanation"));
        button.setTooltip(tooltip);
        button.setMessage(Component.literal("Another complete action label"));
        button.onPress();
        assertSame(button, pressed.get());
        assertSame(tooltip, button.getTooltip());
        var narration = new ArrayList<String>();
        button.updateNarration(new NarrationElementOutput() {
            @Override public void add(NarratedElementType type, NarrationThunk<?> text) { text.getText(narration::add); }
            @Override public NarrationElementOutput nest() { return this; }
        });
        assertTrue(narration.stream().anyMatch(s -> s.contains(button.getMessage().getString())), narration.toString());
        button.setTooltip(null);
        assertNotNull(button.getTooltip());
        button.setMessage(Component.literal("OK"));
        assertNull(button.getTooltip());
    }
    @Test void fittingFactoryButtonDrawsExactlyLikeVanilla() throws Exception {
        var font = new TextRenderFixture.MetricsFont();
        Button actual = button("OK", ignored -> { });
        Button vanilla = Button.builder(Component.literal("OK"), ignored -> { }).bounds(7, 11, 60, 20).build();
        var expected = new TextRenderFixture.Graphics(); var graphics = new TextRenderFixture.Graphics();
        vanilla.renderString(expected, font, -1); actual.renderString(graphics, font, -1);
        assertEquals(expected.draws, graphics.draws);
    }
    @Test void productionFactoryHasNoReflectiveCallbackCopyOrOldCallers() throws Exception {
        Path root = Path.of("src/main/java/io/github/sunthemoon/advancedrocketrycommunity/client");
        try (var files = Files.walk(root)) {
            for (Path path : files.filter(p -> p.toString().endsWith(".java")).toList()) {
                String code = Files.readString(path);
                assertFalse(code.contains("fitButton("), path.toString());
                if (path.endsWith("ScreenText.java")) {
                    for (String forbidden : List.of("java.lang.reflect", "ObfuscationReflectionHelper", "f_93717_", "f_252416_")) {
                        assertFalse(code.contains(forbidden), forbidden);
                    }
                }
            }
        }
    }
    // Resolve reflectively only in this regression test, so the unchanged baseline can run and report method absence.
    private static Button button(String label, Button.OnPress press) throws Exception {
        return (Button) ScreenText.class.getMethod("button", Component.class, Button.OnPress.class,
                int.class, int.class, int.class, int.class, Font.class).invoke(null,
                Component.literal(label), press, 7, 11, 60, 20, new TextRenderFixture.MetricsFont());
    }
}
