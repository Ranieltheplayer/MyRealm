package com.rpgmetanoia.example.game;

/** The things the player can ask their character to do. */
public enum Action {
    /** Try to walk one spot up. */
    MOVE_UP,
    /** Try to walk one spot down. */
    MOVE_DOWN,
    /** Try to walk one spot left. */
    MOVE_LEFT,
    /** Try to walk one spot right. */
    MOVE_RIGHT,
    /** Try to pick up something on the same spot. */
    INTERACT,
    /** Try to hit the slime standing next door. */
    ATTACK,
    /** Try to drink one healing potion. */
    DRINK_POTION
}
