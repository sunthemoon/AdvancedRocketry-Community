package io.github.sunthemoon.advancedrocketrycommunity.client;

import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.StringSplitter;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;

/** Shared headless draw recorder, using the repository's ASCII/CJK advance model and vanilla splitter. */
final class TextRenderFixture {
    static final class MetricsFont extends Font {
        private final StringSplitter splitter = new StringSplitter((codePoint, style) -> advance(codePoint));
        MetricsFont() { super(id -> { throw new AssertionError("No GPU font textures"); }, false); }
        @Override public int width(String text) { return Mth.ceil(splitter.stringWidth(text)); }
        @Override public int width(FormattedText text) { return Mth.ceil(splitter.stringWidth(text)); }
        @Override public int width(FormattedCharSequence text) { return Mth.ceil(splitter.stringWidth(text)); }
        @Override public StringSplitter getSplitter() { return splitter; }
        @Override public List<FormattedCharSequence> split(FormattedText text, int width) {
            return splitter.splitLines(text, width, Style.EMPTY).stream()
                    .map(line -> FormattedCharSequence.forward(line.getString(), Style.EMPTY)).toList();
        }
        private static int advance(int c) {
            return c >= 0x2E80 ? 9 : "i!.,:;'|".indexOf(c) >= 0 ? 2 : "l`".indexOf(c) >= 0 ? 3
                    : "tI[] ".indexOf(c) >= 0 ? 4 : "fk(){}<>\"*".indexOf(c) >= 0 ? 5 : 6;
        }
    }

    record Draw(String text, float x, float y, float scale, int color, boolean shadow) { }
    static final class Graphics extends GuiGraphics {
        final List<Draw> draws = new ArrayList<>();
        final List<List<Component>> tooltips = new ArrayList<>();
        Graphics() { super(null, null); }
        private int record(Font font, String text, int x, int y, int color, boolean shadow) {
            var pose = pose().last().pose();
            draws.add(new Draw(text, pose.m30() + x * pose.m00(), pose.m31() + y * pose.m11(),
                    pose.m00(), color, shadow));
            return font.width(text);
        }
        @Override public int drawString(Font f, Component t, int x, int y, int c, boolean s) {
            return record(f, t.getString(), x, y, c, s);
        }
        @Override public int drawString(Font f, FormattedCharSequence t, int x, int y, int c, boolean s) {
            return record(f, string(t), x, y, c, s);
        }
        @Override public int drawString(Font f, String t, int x, int y, int c, boolean s) {
            return record(f, t, x, y, c, s);
        }
        @Override public void fill(int x, int y, int r, int b, int c) { }
        @Override public void renderComponentTooltip(Font font, List<Component> lines, int x, int y) {
            tooltips.add(List.copyOf(lines));
        }
        @Override public void renderTooltip(Font font, Component line, int x, int y) {
            tooltips.add(List.of(line));
        }
    }

    static String string(FormattedCharSequence text) {
        var result = new StringBuilder();
        text.accept((index, style, codePoint) -> { result.appendCodePoint(codePoint); return true; });
        return result.toString();
    }

    static Map<String, String> language(String locale) throws Exception {
        Map<String, String> result = new HashMap<>();
        for (String root : List.of("src/generated", "src/main/resources")) {
            try (var files = Files.walk(Path.of(root))) {
                for (Path file : files.filter(p -> p.endsWith(Path.of("lang", locale + ".json"))).sorted().toList()) {
                    JsonParser.parseString(Files.readString(file)).getAsJsonObject().entrySet()
                            .forEach(entry -> result.put(entry.getKey(), entry.getValue().getAsString()));
                }
            }
        }
        return result;
    }
    private TextRenderFixture() { }
}
