package com.rpgmetanoia.example.game;

import com.rpgmetanoia.example.model.Position;

import java.util.Set;

public final class Room {
    public static final int WIDTH = 10;
    public static final int HEIGHT = 8;

    private static final Set<Position> WALLS = Set.of(
            new Position(4, 2),
            new Position(4, 3),
            new Position(4, 4),
            new Position(7, 2));

    public boolean contains(Position position) {
        return position.x() >= 0 && position.x() < WIDTH
                && position.y() >= 0 && position.y() < HEIGHT;
    }

    public boolean isWalkable(Position position) {
        return contains(position)
                && position.x() > 0 && position.x() < WIDTH - 1
                && position.y() > 0 && position.y() < HEIGHT - 1
                && !WALLS.contains(position);
    }

    public boolean isWall(Position position) {
        return WALLS.contains(position);
    }
}
