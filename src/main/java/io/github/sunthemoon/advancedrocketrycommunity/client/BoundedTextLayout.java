package io.github.sunthemoon.advancedrocketrycommunity.client;

import java.util.function.ToIntFunction;

/** Pure width arithmetic for single-line labels. A trailing stable reason code is never shortened. */
public final class BoundedTextLayout {
    private static final java.util.regex.Pattern NUMERIC_FIELD = java.util.regex.Pattern.compile(
            "(?<![\\p{L}\\p{N}_:.])[+-]?\\d+(?:[.,]\\d+)*"
                    + "(?:\\s*(?:/|-)\\s*\\d+(?:[.,]\\d+)*)?(?:\\s*(?:FE|mB|km|\\u00b0|%|\\u2030))?");
    private BoundedTextLayout() { }

    public record Line(String text, float scale, boolean shortened) { }

    /** Screen labels retain complete numeric fields as well as stable reason codes. */
    public static Line label(String text, int available, ToIntFunction<String> width) {
        Line ordinary = fit(text, available, width);
        if (!ordinary.shortened()) { return ordinary; }
        String code = reasonSuffix(text);
        String body = code.isEmpty() ? text : text.substring(0, text.length() - code.length());
        // Keep ranges, counters, signs, decimals and units together; never show a partial number.
        var matcher = NUMERIC_FIELD.matcher(body);
        StringBuilder prose = new StringBuilder();
        java.util.List<String> values = new java.util.ArrayList<>();
        int end = 0;
        while (matcher.find()) {
            prose.append(body, end, matcher.start());
            values.add(matcher.group());
            end = matcher.end();
        }
        prose.append(body.substring(end));
        String tail = (values.isEmpty() ? "" : " " + String.join(" ", values))
                + (code.isEmpty() ? "" : " " + code);
        String suffix = "..." + tail;
        int measured = width.applyAsInt(suffix);
        if (measured > available) { return new Line(suffix, (float) available / measured, true); }
        String prefix = prose.toString().stripTrailing();
        int low = 0;
        int high = prefix.codePointCount(0, prefix.length());
        while (low < high) {
            int middle = low + (high - low + 1) / 2;
            if (width.applyAsInt(prefix.substring(0, prefix.offsetByCodePoints(0, middle)) + suffix) <= available) {
                low = middle;
            } else { high = middle - 1; }
        }
        return new Line(prefix.substring(0, prefix.offsetByCodePoints(0, low)) + suffix, 1, true);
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
