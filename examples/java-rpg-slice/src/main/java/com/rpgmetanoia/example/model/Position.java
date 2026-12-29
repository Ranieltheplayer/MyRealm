package com.rpgmetanoia.example.model;

/** Names one spot on the board using a across-count and a down-count. */
public record Position(int x, int y) {
    /**
     * Counts how many up/down/left/right steps are between two spots.
     *
     * <p>Walking diagonally is not counted as one step.</p>
     */
    public int manhattanDistance(Position other) {
        return Math.abs(x - other.x) + Math.abs(y - other.y);
    }
}
