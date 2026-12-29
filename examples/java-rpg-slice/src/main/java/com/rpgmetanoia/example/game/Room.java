package com.rpgmetanoia.example.game;

import com.rpgmetanoia.example.model.Position;

import java.util.Set;

/** The little board where the hero, slime, and potion live. */
public final class Room {
    /** How many spots fit across the board. */
    public static final int WIDTH = 10;
    /** How many spots fit from top to bottom. */
    public static final int HEIGHT = 8;

    // These spots have stones that the hero cannot walk through.
    private static final Set<Position> WALLS = Set.of(
            new Position(4, 2),
            new Position(4, 3),
            new Position(4, 4),
            new Position(7, 2));

    /** Says whether a spot is somewhere inside the board's edges. */
    public boolean contains(Position position) {
        return position.x() >= 0 && position.x() < WIDTH
                && position.y() >= 0 && position.y() < HEIGHT;
    }

    /**
     * Says whether the hero may stand on a spot.
     *
     * <p>The edge and stone spots are not walkable.</p>
     */
    public boolean isWalkable(Position position) {
        return contains(position)
                && position.x() > 0 && position.x() < WIDTH - 1
                && position.y() > 0 && position.y() < HEIGHT - 1
                && !WALLS.contains(position);
    }

    /** Says whether a spot is one of the stone places inside the room. */
    public boolean isWall(Position position) {
        return WALLS.contains(position);
    }
}
