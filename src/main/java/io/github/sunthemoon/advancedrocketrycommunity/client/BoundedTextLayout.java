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
    private record Token(int start, int end, String text, boolean value) {
        private Token(int start, int end, String text) { this(start, end, text, false); }
    }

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
            if (plainProse(first.text()) && (first.end() < body.length()
                    || first.text().codePointCount(0, first.text().length()) > 1)) {
                return scaled(omitted(first.text().substring(0, first.text().offsetByCodePoints(0, 1)), suffix), available, width);
            }
            return scaled(text, available, width);
        }
        int low = 0, high = last;
        while (low < high) {
            int middle = low + (high - low + 1) / 2;
            if (width.applyAsInt(omitted(prefix(body, tokens, middle), suffix)) <= available) { low = middle; }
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
                if (width.applyAsInt(omitted(part, suffix)) <= available) { left = middle; } else { end = middle - 1; }
            }
            kept = first.substring(0, first.offsetByCodePoints(0, left));
        }
        if (kept.isEmpty() && tail.isEmpty()) {
            Token first = tokens.get(0);
            if (plainProse(first.text()) && (first.end() < body.length()
                    || first.text().codePointCount(0, first.text().length()) > 1)) {
                return scaled(omitted(first.text().substring(0, first.text().offsetByCodePoints(0, 1)), suffix), available, width);
            }
            // An indivisible identifier cannot become a bare ellipsis.
            return scaled(text, available, width);
        }
        return new Line(omitted(kept, suffix), 1, true);
    }

    private static String omitted(String prefix, String suffix) {
        // Preserve terminal punctuation (including a numeric token's period) without four adjacent dots.
        return prefix + (prefix.endsWith(".") ? " " : "") + suffix;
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
        return valueTokens(text, result);
    }

    private static List<Token> valueTokens(String text, List<Token> raw) {
        List<Token> result = new ArrayList<>();
        for (int start = 0; start < raw.size();) {
            int end = fieldEnd(raw, start);
            if (end == start) { result.add(raw.get(start++)); continue; }
            while (end < raw.size()) {
                String previous = raw.get(end - 1).text(), next = raw.get(end).text();
                int following;
                if (previous.endsWith(",") || previous.endsWith("，")) { following = end; }
                else if (next.equals(",") || next.equals("，") || next.equals("/") || next.equals("-")) {
                    following = end + 1;
                } else { break; }
                int joined = fieldEnd(raw, following);
                if (joined == following) { break; }
                end = joined;
            }
            int from = raw.get(start).start(), to = raw.get(end - 1).end();
            result.add(new Token(from, to, text.substring(from, to), true));
            start = end;
        }
        return result;
    }

    private static int fieldEnd(List<Token> tokens, int start) {
        if (start >= tokens.size()) { return start; }
        String text = tokens.get(start).text();
        String numeric = text.endsWith(",") || text.endsWith("，") ? text.substring(0, text.length() - 1) : text;
        if (!number(numeric)) { return start; }
        int end = start + 1;
        int last = numeric.codePointBefore(numeric.length());
        // An attached unit or trailing punctuation already completes this field.
        if (!text.equals(numeric) || Character.isLetter(last) || "°%‰".indexOf(last) >= 0) { return end; }
        if (end < tokens.size()) {
            StringBuilder unit = new StringBuilder();
            int matched = end;
            for (int i = end; i < tokens.size() && (i == end || unit.length() < 4
                    && tokens.get(i - 1).end() == tokens.get(i).start()); i++) {
                String part = tokens.get(i).text();
                if (!withoutPunctuation(part).codePoints()
                        .allMatch(cp -> Character.isLetter(cp) || "°%‰/".indexOf(cp) >= 0)) { break; }
                unit.append(part);
                String candidate = withoutPunctuation(unit.toString());
                if (unit(candidate) && (i + 1 == tokens.size() || interiorUnit(candidate))) { matched = i + 1; }
            }
            if (matched > end) { return matched; }
        }
        return end;
    }

    private static String withoutPunctuation(String text) {
        int end = text.length();
        while (end > 0 && ",，.。;；".indexOf(text.charAt(end - 1)) >= 0) { end--; }
        return text.substring(0, end);
    }

    private static boolean interiorUnit(String text) {
        // Keep ordinary following prose out of interior values; trailing units retain the existing broad rule.
        return switch (text) {
            case "FE", "mB", "B", "FE/t", "mB/t", "t", "g", "kg", "m", "km", "s", "ms", "K", "Pa", "kPa",
                    "°", "%", "‰", "tick", "ticks", "second", "seconds", "minute", "minutes", "hour", "hours",
                    "day", "days" -> true;
            default -> text.codePoints().anyMatch(BoundedTextLayout::cjk) && unit(text);
        };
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
            // Adjacent bare numbers keep the old trailing-group rule; separate unit-bearing fields do not
            // become one group merely because each field is now an indivisible token.
            if (previous == 0 || !tokens.get(previous - 1).value()
                    || !number(tokens.get(previous - 1).text())) { break; }
            start = previous - 1;
        }
        return start;
    }

    private static int fieldStart(List<Token> tokens, int end) {
        if (end == 0) { return end; }
        return tokens.get(end - 1).value() ? end - 1 : end;
    }

    private static boolean number(String text) {
        // Java's repeated-group matcher consumes stack; longer numeric-looking tokens stay opaque and atomic.
        if (text.length() > 64) { return false; }
        // A labelled field may share its whitespace run with earlier CJK fields and punctuation.
        int colon = Math.max(text.lastIndexOf(':'), text.lastIndexOf('：'));
        return NUMBER.matcher(text).matches()
                || colon >= 0 && NUMBER.matcher(text.substring(colon + 1)).matches();
    }

    private static boolean unit(String text) {
        if (text.isEmpty()) { return false; }
        // CJK prose has no spaces: only known units may be joined to a number, not arbitrary following words.
        if (text.codePoints().anyMatch(BoundedTextLayout::cjk)) {
            return switch (text) {
                case "秒", "分钟", "小时", "天", "千米", "米", "毫秒", "刻", "件", "桶" -> true;
                default -> false;
            };
        }
        return text.codePoints().allMatch(cp -> Character.isLetter(cp) || "°%‰/".indexOf(cp) >= 0)
                && !text.startsWith("/") && !text.endsWith("/");
    }

    public static Line fit(String text, int available, ToIntFunction<String> width) {
        return fit(text, available, width, true);
    }

    /** Fits ordinary display text without treating bracketed words as reason codes. */
    public static Line fitPlain(String text, int available, ToIntFunction<String> width) {
        return fit(text, available, width, false);
    }

    private static Line fit(String text, int available, ToIntFunction<String> width, boolean keepReasonCode) {
        if (available <= 0) { throw new IllegalArgumentException("A text box must have positive width"); }
        if (width.applyAsInt(text) <= available) { return new Line(text, 1.0F, false); }
        String code = keepReasonCode ? reasonSuffix(text) : "";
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
