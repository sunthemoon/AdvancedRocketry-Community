package io.github.sunthemoon.advancedrocketrycommunity.client;

import java.util.function.ToIntFunction;

/** Pure width arithmetic for single-line labels. A trailing stable reason code is never shortened. */
public final class BoundedTextLayout {
    private static final java.util.regex.Pattern NUMERIC_FIELD = java.util.regex.Pattern.compile(
            "(?<![\\p{L}\\p{N}_:.+\\-])[+-]?(?:\\d+:\\d+(?::\\d+)?|\\d+(?:[.,]\\d+)*)"
                    + "(?:\\s*(?:/|-)\\s*\\d+(?:[.,]\\d+)*)?(?![\\p{L}\\p{N}_:.])"
                    + "(?:\\s*[\\p{L}\u00b0%\u2030]+)?");
    private static final java.util.regex.Pattern VALUE_TOKEN = java.util.regex.Pattern.compile(
            "[\\p{L}_][\\p{L}\\p{N}_./-]*:[\\p{L}\\p{N}_./-]+"
                    + "|[\\p{L}\\p{N}_:+./%\u00b0\u2030\\-]*\\p{N}[\\p{L}\\p{N}_:+./%\u00b0\u2030\\-]*");
    private static final java.util.regex.Pattern UNIT = java.util.regex.Pattern.compile("^\\s+[\\p{L}\u00b0%\u2030]+");
    private BoundedTextLayout() { }

    public record Line(String text, float scale, boolean shortened) { }

    /** Abbreviate prose from its end, never extracting interior values from their labels. */
    public static Line label(String text, int available, ToIntFunction<String> width) {
        return label(text, available, width, false);
    }

    /** Reserved-row overflow needs an ellipsis even when collapsed explicit breaks would fit on one line. */
    static Line continuedLabel(String text, int available, ToIntFunction<String> width) {
        return label(text, available, width, true);
    }

    private static Line label(String text, int available, ToIntFunction<String> width, boolean continued) {
        Line ordinary = fit(text, available, width);
        if (!ordinary.shortened() && !continued) { return ordinary; }
        String code = reasonSuffix(text);
        String body = (code.isEmpty() ? text : text.substring(0, text.length() - code.length())).stripTrailing();
        // Only a contiguous trailing value group can follow the ellipsis. Keep its adjacent label too.
        var matcher = NUMERIC_FIELD.matcher(body);
        java.util.List<int[]> fields = new java.util.ArrayList<>();
        while (matcher.find()) {
            fields.add(new int[]{matcher.start(), matcher.end()});
        }
        int tailStart = body.length();
        for (int i = fields.size() - 1; i >= 0; i--) {
            int[] field = fields.get(i);
            if (!body.substring(field[1], tailStart).isBlank()) { break; }
            tailStart = field[0];
        }
        if (tailStart < body.length()) {
            int labelEnd = tailStart;
            while (labelEnd > 0 && Character.isWhitespace(body.codePointBefore(labelEnd))) { labelEnd--; }
            int labelStart = labelEnd;
            while (labelStart > 0 && !Character.isWhitespace(body.codePointBefore(labelStart))) {
                labelStart -= Character.charCount(body.codePointBefore(labelStart));
            }
            tailStart = labelStart;
        }
        String prefix = body.substring(0, tailStart).stripTrailing();
        String tail = (tailStart == body.length() ? "" : " " + body.substring(tailStart))
                + (code.isEmpty() ? "" : " " + code);
        String suffix = "..." + tail;
        // Interior coordinates, times and identifiers remain in place, together with their preceding prose.
        // If that safe prefix cannot fit, scale it instead of emitting a misleading partial value.
        int minimum = 0;
        var tokens = VALUE_TOKEN.matcher(prefix);
        while (tokens.find()) {
            minimum = tokens.end();
            var unit = UNIT.matcher(prefix.substring(minimum));
            if (unit.find()) { minimum += unit.end(); }
        }
        int low = minimum;
        int high = prefix.length();
        while (low < high) {
            int middle = low + (high - low + 1) / 2;
            if (width.applyAsInt(prefix.substring(0, middle) + suffix) <= available) {
                low = middle;
            } else { high = middle - 1; }
        }
        if (low < prefix.length() && low > 0 && Character.isLowSurrogate(prefix.charAt(low))) { low--; }
        while (low > minimum && low < prefix.length() && wordPart(prefix.codePointBefore(low))
                && wordPart(prefix.codePointAt(low))) {
            low -= Character.charCount(prefix.codePointBefore(low));
        }
        String displayed = prefix.substring(0, low).stripTrailing() + suffix;
        int measured = width.applyAsInt(displayed);
        return new Line(displayed, measured == 0 ? 1 : Math.min(1, (float) available / measured), true);
    }

    private static boolean wordPart(int c) {
        return c < 0x2E80 && (Character.isLetterOrDigit(c) || "_:./-".indexOf(c) >= 0);
    }

    public static Line fit(String text, int available, ToIntFunction<String> width) {
        if (available <= 0) { throw new IllegalArgumentException("A text box must have positive width"); }
        if (width.applyAsInt(text) <= available) { return new Line(text, 1.0F, false); }
        String code = reasonSuffix(text);
        if (!code.isEmpty() && width.applyAsInt(code) > available) {
            return new Line(code, (float) available / width.applyAsInt(code), true);
        }
        String suffix = code.isEmpty() ? "..." : "... " + code;
        if (width.applyAsInt(suffix) > available) {
            return new Line(code, 1.0F, true);
        }
        String body = code.isEmpty() ? text : text.substring(0, text.length() - code.length()).stripTrailing();
        int count = body.codePointCount(0, body.length());
        int low = 0;
        int high = count;
        while (low < high) {
            int middle = low + (high - low + 1) / 2;
            String candidate = body.substring(0, body.offsetByCodePoints(0, middle)) + suffix;
            if (width.applyAsInt(candidate) <= available) { low = middle; }
            else { high = middle - 1; }
        }
        return new Line(body.substring(0, body.offsetByCodePoints(0, low)) + suffix, 1.0F, true);
    }

    static String reasonSuffix(String text) {
        int start = text.lastIndexOf('[');
        if (start < 0 || !text.endsWith("]")) { return ""; }
        String code = text.substring(start);
        return code.matches("\\[[A-Z][A-Z0-9_]*\\]") ? code : "";
    }
}
