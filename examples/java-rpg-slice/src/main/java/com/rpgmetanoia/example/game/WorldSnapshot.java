package com.rpgmetanoia.example.game;

import com.rpgmetanoia.example.model.Position;

public record WorldSnapshot(
        Position playerPosition,
        int playerHealth,
        int potions,
        Position slimePosition,
        int slimeHealth,
        boolean potionAvailable) {
}
