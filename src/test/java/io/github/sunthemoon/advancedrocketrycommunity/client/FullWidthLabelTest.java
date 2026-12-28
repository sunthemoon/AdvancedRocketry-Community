package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class FullWidthLabelTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }
    private final TextRenderFixture.MetricsFont font = new TextRenderFixture.MetricsFont();

    @Test void allFortyFiveCommittedColonValuesKeepParityAtEveryWidth() throws Exception {
        var english = TextRenderFixture.language("en_us");
        var chinese = TextRenderFixture.language("zh_cn");
        var lastNumber = Pattern.compile("(\\d[\\d.,:/]*)(?:\\s*[\\p{L}°%‰]{1,6})?\\s*[。.]?$");
        var checks = new ArrayList<org.junit.jupiter.api.function.Executable>();
        int compared = 0;
        for (String key : chinese.keySet().stream().sorted().toList()) {
            if (!english.containsKey(key)) { continue; }
            String zh = sample(chinese.get(key)), en = sample(english.get(key));
            if (!zh.matches(".*：\\d[^\\s]*(\\s*[\\p{L}°%‰]{1,6})?$")) { continue; }
            var zm = lastNumber.matcher(zh);
            var em = lastNumber.matcher(en);
            if (!zm.find() || !em.find()) { continue; }
            compared++;
            String zhValue = zh.substring(zm.start()), enValue = en.substring(em.start());
            for (int width = 46; width <= 156; width++) {
                var zl = BoundedTextLayout.label(zh, width, font::width);
                var el = BoundedTextLayout.label(en, width, font::width);
                if (el.text().endsWith(enValue)) {
                    String context = key + " width=" + width + " |" + zh + "| -> " + zl;
                    checks.add(() -> assertTrue(zl.text().endsWith(zhValue), context));
                }
            }
        }
        assertEquals(45, compared, "The bilingual corpus selected by W524 must actually be exercised");
        assertAll(checks);
    }

    @Test void fullWidthColonProtectsCompleteRangesAndIdentifiers() {
        for (String text : List.of("火箭燃料：4000 / 16000 mB", "你信任的力场所有者：3 / 16")) {
            String value = text.substring(text.indexOf('：') + 1);
            for (int width = 46; width <= 156; width++) {
                assertTrue(BoundedTextLayout.label(text, width, font::width).text().endsWith(value), text);
            }
        }
        for (String id : List.of("标签：中文目的地", "pack：𠮷星")) {
            for (int width : new int[]{40, 60, 80, 120}) {
                var line = BoundedTextLayout.label("Destination " + id + " selected", width, font::width);
                String prefix = line.text().split("\\.\\.\\.", 2)[0];
                if (prefix.length() > "Destination".length()) { assertTrue(prefix.contains(id), line.toString()); }
            }
        }
    }

    private static String sample(String template) {
        return template.replaceAll("%(\\d+\\$)?d", "24000").replaceAll("%(\\d+\\$)?s", "12")
                .replace("%%", "%").replace('\t', ' ').replace('\n', ' ');
    }
}
