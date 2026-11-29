package io.github.sunthemoon.advancedrocketrycommunity.client;

import java.util.ArrayList;
import java.util.List;
import java.util.function.ToIntFunction;
import java.util.regex.Pattern;

/** Pure width arithmetic for single-line labels. A trailing stable reason code is never shortened. */
public final class BoundedTextLayout {
    private static final Pattern NUMBER = Pattern.compile(
            "(?:[\\p{L}]+[:：])?[+-]?\\d+(?:[.,:：]\\d+)*(?:[-/]\\d+(?:[.,:：]\\d+)*)?(?:[\\p{L}°%‰]+)?");
    private BoundedTextLayout() { }

    public record Line(String text, float scale, boolean shortened) { }
    private record Token(int start, int end, String text) { }

    /** Keep fitting text unchanged; otherwise omit whole tokens before a protected trailing group. */
    public static Line label(String text, int available, ToIntFunction<String> width) {
        return label(text, available, width, false);
    }

    /** A reserved final row must omit content even when collapsing explicit breaks would fit. */
    static Line continuedLabel(String text, int available, ToIntFunction<String> width) {
        return label(text, available, width, true);
    }

    private static Line label(String text, int available, ToIntFunction<String> width, boolean continued) {
        if (available <= 0) { throw new IllegalArgumentException("A text box must have positive width"); }
        if (!continued && width.applyAsInt(text) <= available) { return new Line(text, 1, false); }
        String code = reasonSuffix(text);
        String body = (code.isEmpty() ? text : text.substring(0, text.length() - code.length())).stripTrailing();
        List<Token> tokens = tokens(body);
        int tailIndex = trailingGroup(tokens);
        // Protect one preceding token: a whole Latin word or one CJK character.
        if (tailIndex < tokens.size() && tailIndex > 0) {
            tailIndex--;
        }
        String tail = tailIndex < tokens.size() ? body.substring(tokens.get(tailIndex).start()) : "";
        if (!code.isEmpty()) { tail += (tail.isEmpty() ? "" : " ") + code; }
        if (tailIndex == 0) { return scaled(text, available, width); }
        String suffix = "..." + (tail.isEmpty() ? "" : " " + tail);
        // At least one prefix token must be omitted; an ellipsis never stands for zero missing content.
        int last = tailIndex - 1;
        if (width.applyAsInt(suffix) > available) {
            if (!tail.isEmpty()) { return scaled(suffix, available, width); }
            Token first = tokens.get(0);
            if (plainProse(first.text()) && first.text().codePointCount(0, first.text().length()) > 1) {
                return scaled(first.text().substring(0, first.text().offsetByCodePoints(0, 1)) + suffix, available, width);
            }
            return scaled(text, available, width);
        }
        int low = 0, high = last;
        while (low < high) {
            int middle = low + (high - low + 1) / 2;
            if (width.applyAsInt(prefix(body, tokens, middle) + suffix) <= available) { low = middle; }
            else { high = middle - 1; }
        }
        String kept = prefix(body, tokens, low);
        if (low == 0 && plainProse(tokens.get(0).text())) {
            String first = tokens.get(0).text();
            int count = first.codePointCount(0, first.length());
            int end = Math.min(count, tailIndex == 1 ? count - 1 : count);
            int left = 0;
            while (left < end) {
                int middle = left + (end - left + 1) / 2;
                String part = first.substring(0, first.offsetByCodePoints(0, middle));
                if (width.applyAsInt(part + suffix) <= available) { left = middle; } else { end = middle - 1; }
            }
            kept = first.substring(0, first.offsetByCodePoints(0, left));
        }
        if (kept.isEmpty() && tail.isEmpty()) {
            // An indivisible identifier (or a box narrower than one glyph) cannot become a bare ellipsis.
            return scaled(text, available, width);
        }
        return new Line(kept + suffix, 1, true);
    }

    private static Line scaled(String text, int available, ToIntFunction<String> width) {
        int measured = width.applyAsInt(text);
        return new Line(text, measured == 0 ? 1 : Math.min(1, (float) available / measured), true);
    }

    private static String prefix(String body, List<Token> tokens, int count) {
        return count == 0 ? "" : body.substring(0, tokens.get(count - 1).end()).stripTrailing();
    }

    private static boolean plainProse(String token) {
        return token.codePoints().noneMatch(cp -> Character.isDigit(cp) || cp == ':' || cp == '：' || cp == '_');
    }

    private static List<Token> tokens(String text) {
        List<Token> result = new ArrayList<>();
        int start = 0;
        while (start < text.length()) {
            int cp = text.codePointAt(start);
            if (Character.isWhitespace(cp)) { start += Character.charCount(cp); continue; }
            int runEnd = start;
            boolean identifier = false;
            while (runEnd < text.length() && !Character.isWhitespace(text.codePointAt(runEnd))) {
                int next = text.codePointAt(runEnd);
                identifier |= next == ':' || next == '：' || next == '_';
                runEnd += Character.charCount(next);
            }
            if (identifier) {
                result.add(new Token(start, runEnd, text.substring(start, runEnd)));
                start = runEnd;
                continue;
            }
            while (start < runEnd) {
                int end = start + Character.charCount(text.codePointAt(start));
                if (!cjk(text.codePointAt(start))) {
                    while (end < runEnd && !cjk(text.codePointAt(end))) { end += Character.charCount(text.codePointAt(end)); }
                }
                result.add(new Token(start, end, text.substring(start, end)));
                start = end;
            }
        }
        return result;
    }

    private static boolean cjk(int cp) {
        return Character.UnicodeScript.of(cp) == Character.UnicodeScript.HAN
                || Character.UnicodeScript.of(cp) == Character.UnicodeScript.HIRAGANA
                || Character.UnicodeScript.of(cp) == Character.UnicodeScript.KATAKANA
                || Character.UnicodeScript.of(cp) == Character.UnicodeScript.HANGUL;
    }

    private static int trailingGroup(List<Token> tokens) {
        int end = tokens.size();
        int start = fieldStart(tokens, end);
        if (start == end) { return end; }
        while (start > 0) {
            int previous = start;
            String separator = tokens.get(start - 1).text();
            if (separator.equals("/") || separator.equals("-")) { previous--; }
            if (previous == 0 || !number(tokens.get(previous - 1).text())) { break; }
            start = previous - 1;
        }
        return start;
    }

    private static int fieldStart(List<Token> tokens, int end) {
        if (end == 0) { return end; }
        if (number(tokens.get(end - 1).text())) { return end - 1; }
        if (unit(tokens.get(end - 1).text())) {
            int start = end - 1;
            while (start > 0 && tokens.get(start - 1).end() == tokens.get(start).start()
                    && unit(tokens.get(start - 1).text())) { start--; }
            if (start > 0 && number(tokens.get(start - 1).text())) { return start - 1; }
        }
        return end;
    }

    private static boolean number(String text) {
        // A labelled field may share its whitespace run with earlier CJK fields and punctuation.
        int colon = Math.max(text.lastIndexOf(':'), text.lastIndexOf('：'));
        return NUMBER.matcher(text).matches()
                || colon >= 0 && NUMBER.matcher(text.substring(colon + 1)).matches();
    }

    private static boolean unit(String text) {
        return text.codePoints().allMatch(cp -> Character.isLetter(cp) || "°%‰".indexOf(cp) >= 0);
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
