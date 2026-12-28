package io.github.sunthemoon.advancedrocketrycommunity.client;

import static org.junit.jupiter.api.Assertions.*;

import io.github.sunthemoon.advancedrocketrycommunity.testsupport.MinecraftBootstrap;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class LongNumericLabelTest {
    @BeforeAll static void bootstrap() { MinecraftBootstrap.initialize(); }

    @Test void numericTokensCannotOverflowAOneMiBStack() throws InterruptedException {
        var failure = new AtomicReference<Throwable>();
        Thread worker = new Thread(null, () -> {
            try {
                var font = new TextRenderFixture.MetricsFont();
                for (String number : new String[]{"1" + ".1".repeat(1893), "1" + ":1".repeat(6233),
                        "1" + ".1".repeat(30000)}) {
                    var line = BoundedTextLayout.label("Version " + number, 100, font::width);
                    assertTrue(line.text().contains(number) || !line.text().contains("1"), line.toString());
                    assertTrue(font.width(line.text()) * line.scale() <= 100.001F);
                }
            } catch (Throwable error) { failure.set(error); }
        }, "bounded-number-label", 1L << 20);
        worker.start();
        worker.join();
        assertNull(failure.get(), () -> "1 MiB stack worker failed: " + failure.get());
    }
}
