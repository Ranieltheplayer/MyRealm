package com.rpgmetanoia.example.game;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FixedStepLoopTest {
    @Test
    void advancesInFixedTicksAndCapsCatchupAfterLongPause() {
        FixedStepLoop loop = new FixedStepLoop();
        AtomicInteger updates = new AtomicInteger();

        loop.advance(0.05, updates::incrementAndGet);
        assertEquals(3, updates.get());
        loop.advance(1.0, updates::incrementAndGet);
        assertEquals(18, updates.get());
    }

    @Test
    void rejectsInvalidElapsedTime() {
        FixedStepLoop loop = new FixedStepLoop();
        assertThrows(IllegalArgumentException.class, () -> loop.advance(Double.NaN, () -> {}));
    }
}
