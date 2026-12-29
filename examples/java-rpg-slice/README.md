# Java RPG vertical slice

A small, runnable 2D RPG example built with Java 17+, Swing, and Maven. It is
deliberately separate from the experimental `proto` and `cprototype` trees.
The example demonstrates a complete path through game rules, a fixed-step
update loop, rendering, input, persistence, and tests without requiring a game
engine or third-party runtime libraries.

## Run

From this directory:

```sh
mvn test
mvn package
java -jar target/java-rpg-slice-1.0-SNAPSHOT.jar
```

The last command can also be run after compilation with:

```sh
mvn exec:java -Dexec.mainClass=com.rpgmetanoia.example.Main
```

To play the same game in a terminal instead of opening the Swing window:

```sh
java -cp target/java-rpg-slice-1.0-SNAPSHOT.jar com.rpgmetanoia.example.TextMain
```

Pass a save-file path as the first argument to either entry point.

The game creates `myrealm-example-save.properties` in the current directory
when saved. Set a different save path as the first argument to the application.

## Controls and rules

- **WASD / arrow keys**: move one tile; room boundaries, stone, and the slime block movement.
- **Space**: collect the potion while standing on it.
- **E**: drink one potion to restore up to five health.
- **F**: attack an adjacent slime for three damage. A surviving slime retaliates for one damage.
- **F5 / F9**: save / load.

Health is bounded by its maximum, inventory cannot go negative, dead enemies
cannot be attacked, and movement is resolved against the room before changing
the player position. These rules live in the model rather than the Swing view.

## Design notes

- `GameWorld` owns the rules and model entities; `GamePanel` translates input,
  runs updates, and paints a read-only view.
- The Swing timer feeds a fixed-step accumulator. Elapsed time is capped to
  avoid a catch-up spiral after a pause.
- The room uses simple procedural shapes instead of external art assets. The
  player has a small time-based idle animation; replacing the drawing with a
  sprite sheet is a renderer/resource-loading exercise, not a gameplay rule.
- Saves use Java `Properties` with an explicit schema version, strict value
  validation, and an atomic replace where the filesystem supports it. The
  format is intentionally simple so migration behavior is visible.
- JUnit tests cover movement, combat, consumable rules, save/load, and invalid
  save data, plus terminal command handling. Neither interface is needed to
  run tests.

## Suggested next steps

Add a structured asset manager and sprite-sheet animation, then expand rules
only after writing down their invariants and tests. For a larger game, choose
one of `proto` or `cprototype` as the authoritative implementation and migrate
features into a conventional build rather than combining duplicate models
implicitly.
