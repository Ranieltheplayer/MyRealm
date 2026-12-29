package com.rpgmetanoia.example.game;

/**
 * Helps the game take evenly spaced little steps, even if the computer gets busy.
 */
public final class FixedStepLoop {
    /** One game step lasts 1/60 of a second, like one tiny tick of a clock. */
    public static final double STEP_SECONDS = 1.0 / 60.0;
    /** Do not try to catch up more than a quarter of a second after a long pause. */
    private static final double MAX_FRAME_SECONDS = 0.25;

    // Time waits here until there is enough for another whole game step.
    private double accumulatedSeconds;

    /**
     * Adds time and runs as many whole game steps as are ready.
     *
     * @param elapsedSeconds how long the computer took since the last check
     * @param update what to do for each little game step
     * @return how much of the next step is already waiting
     */
    public double advance(double elapsedSeconds, Runnable update) {
        // Bad time or no update job would make the clock unsafe to use.
        if (!Double.isFinite(elapsedSeconds) || elapsedSeconds < 0) {
            throw new IllegalArgumentException("Elapsed time must be finite and non-negative.");
        }
        if (update == null) {
            throw new IllegalArgumentException("Update callback cannot be null.");
        }
        // Keep a very long wait from making the game do too many steps at once.
        accumulatedSeconds += Math.min(elapsedSeconds, MAX_FRAME_SECONDS);
        // A step runs only when enough time has collected.
        while (accumulatedSeconds >= STEP_SECONDS) {
            update.run();
            accumulatedSeconds -= STEP_SECONDS;
        }
        // Tell the picture painter how far we are toward the next step.
        return accumulatedSeconds / STEP_SECONDS;
    }
}
