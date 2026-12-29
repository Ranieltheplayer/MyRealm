package com.rpgmetanoia.example.game;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Checks that the game clock takes fair little steps. */
class FixedStepLoopTest {
    @Test
    /** A long pause is capped so the clock does not try to do too much at once. */
    void advancesInFixedTicksAndCapsCatchupAfterLongPause() {
        FixedStepLoop loop = new FixedStepLoop();
        AtomicInteger updates = new AtomicInteger();

        // A short wait should run three little game steps.
        loop.advance(0.05, updates::incrementAndGet);
        assertEquals(3, updates.get());
        // Even a very long wait can only add fifteen more steps.
        loop.advance(1.0, updates::incrementAndGet);
        assertEquals(18, updates.get());
    }

    @Test
    /** The clock should say "no" to time that does not make sense. */
    void rejectsInvalidElapsedTime() {
        FixedStepLoop loop = new FixedStepLoop();
        assertThrows(IllegalArgumentException.class, () -> loop.advance(Double.NaN, () -> {}));
    }
}
