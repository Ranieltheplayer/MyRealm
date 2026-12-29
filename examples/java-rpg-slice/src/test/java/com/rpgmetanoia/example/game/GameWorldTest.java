package com.rpgmetanoia.example.game;

import com.rpgmetanoia.example.model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameWorldTest {
    @Test
    void movementCannotLeaveRoomOrPassThroughWalls() {
        GameWorld world = new GameWorld();
        world.perform(Action.MOVE_UP);
        assertEquals(new Position(1, 1), world.player().position());

        world.player().moveTo(new Position(3, 3));
        world.perform(Action.MOVE_RIGHT);
        assertEquals(new Position(3, 3), world.player().position());
    }

    @Test
    void potionCanBeCollectedAndRestoresHealthWithoutOverhealing() {
        WorldSnapshot injured = new WorldSnapshot(
                new Position(1, 1), 7, 0, new Position(7, 4), 6, true);
        GameWorld world = GameWorld.restore(injured);
        world.player().moveTo(new Position(3, 1));

        world.perform(Action.INTERACT);
        assertEquals(1, world.player().potions());
        assertFalse(world.potionAvailable());

        world.perform(Action.DRINK_POTION);
        assertEquals(10, world.player().health());
        assertEquals(0, world.player().potions());
        world.perform(Action.DRINK_POTION);
        assertEquals(10, world.player().health());
    }

    @Test
    void adjacentAttackDamagesBothCombatantsAndDefeatedSlimeCannotRetaliate() {
        GameWorld world = GameWorld.restore(new WorldSnapshot(
                new Position(6, 4), 10, 0, new Position(7, 4), 6, false));

        world.perform(Action.ATTACK);
        assertEquals(3, world.slime().health());
        assertEquals(9, world.player().health());
        world.perform(Action.ATTACK);
        assertFalse(world.slime().isAlive());
        assertEquals(9, world.player().health());
        world.perform(Action.ATTACK);
        assertEquals(9, world.player().health());
    }

    @Test
    void restoreRejectsEntitiesInsideWalls() {
        WorldSnapshot invalid = new WorldSnapshot(
                new Position(4, 3), 10, 0, new Position(7, 4), 6, false);
        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalArgumentException.class, () -> GameWorld.restore(invalid));
    }
}
