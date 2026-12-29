package com.rpgmetanoia.example.game;

import com.rpgmetanoia.example.model.Position;

/**
 * A little note with the important game pieces written down for saving.
 *
 * <p>It keeps where the hero and slime are, their health, the hero's potions,
 * and whether the floor potion is still there.</p>
 */
public record WorldSnapshot(
        /** Where the hero is standing. */
        Position playerPosition,
        /** How much health the hero has. */
        int playerHealth,
        /** How many potions the hero is carrying. */
        int potions,
        /** Where the slime is standing. */
        Position slimePosition,
        /** How much health the slime has. */
        int slimeHealth,
        /** Whether the potion is still on the floor. */
        boolean potionAvailable) {
}
