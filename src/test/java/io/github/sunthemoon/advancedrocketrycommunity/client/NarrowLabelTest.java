package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class NarrowLabelTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void spacesBelowOneCharacterAndEllipsisScaleOnlyThatCharacterAndEllipsis() {
        var font = new TextRenderFixture.MetricsFont();
        for (String text : List.of("Assemble", "控制器", "𠮷星控制器", "Launch Launch", "Non-breathable", ". status")) {
            String first = text.substring(0, text.offsetByCodePoints(0, 1));
            String minimal = first + (first.equals(".") ? " " : "") + "...";
            for (int width = 1; width < font.width(minimal); width++) {
                var line = BoundedTextLayout.label(text, width, font::width);
                assertEquals(minimal, line.text(), width + " |" + text + "| -> " + line);
                assertEquals((float) width / font.width(minimal), line.scale(), 0.0001F);
                assertTrue(line.shortened());
            }
        }
    }
}
