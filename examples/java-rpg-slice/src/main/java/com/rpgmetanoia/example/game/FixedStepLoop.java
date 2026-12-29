package com.rpgmetanoia.example.game;

public final class FixedStepLoop {
    public static final double STEP_SECONDS = 1.0 / 60.0;
    private static final double MAX_FRAME_SECONDS = 0.25;

    private double accumulatedSeconds;

    public double advance(double elapsedSeconds, Runnable update) {
        if (!Double.isFinite(elapsedSeconds) || elapsedSeconds < 0) {
            throw new IllegalArgumentException("Elapsed time must be finite and non-negative.");
        }
        if (update == null) {
            throw new IllegalArgumentException("Update callback cannot be null.");
        }
        accumulatedSeconds += Math.min(elapsedSeconds, MAX_FRAME_SECONDS);
        while (accumulatedSeconds >= STEP_SECONDS) {
            update.run();
            accumulatedSeconds -= STEP_SECONDS;
        }
        return accumulatedSeconds / STEP_SECONDS;
    }
}
