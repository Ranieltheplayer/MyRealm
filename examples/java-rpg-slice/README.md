# Little Java RPG

A small game with a hero, a slime, and a potion. You can play in a window or
type commands in a terminal. The Java files show how the game works, from
moving the hero to saving and loading a game.

You need Java 17 or newer and Maven to build and run it. This example is kept
separate from the other experimental game folders.

## Run

Open a terminal in this folder. Then ask Maven to check the game and make it:

```sh
mvn test
mvn package
java -jar target/java-rpg-slice-1.0-SNAPSHOT.jar
```

The last line opens the picture-window game. You can also start it this way:

```sh
mvn exec:java -Dexec.mainClass=com.rpgmetanoia.example.Main
```

To play by typing words instead of using the picture window:

```sh
java -cp target/java-rpg-slice-1.0-SNAPSHOT.jar com.rpgmetanoia.example.TextMain
```

You can give either game a different save-file name as its first extra word.

When you save, the game makes `myrealm-example-save.properties` in this folder.
Give the game a different first extra word if you want the save in another file.

## Buttons and game rules

- **WASD / arrow keys**: walk one spot. The edge, stones, and slime stop you.
- **Space**: pick up the potion when you stand on it.
- **E**: drink a potion to get back up to five health.
- **F**: hit a slime next to you. It loses three health and, if it is still up, hits back for one.
- **F5 / F9**: put the game in the save box / bring it back.

Health cannot go below zero or above its biggest number. You cannot carry fewer
than zero potions, hit a slime that is already down, or walk through a wall.
These rules live with the game pieces, not in the window pictures.

## Design notes

- `GameWorld` is the referee: it checks the rules. `GamePanel` listens for
  buttons and draws what the referee says is happening.
- A small clock makes the game take evenly spaced steps. If the computer pauses,
  the clock does not try to do too many steps at once.
- The room and characters are drawn from simple shapes, so no picture files are
  needed. The hero and slime wiggle a little while they wait.
- A save is a little text note with a version number. The game checks the note
  before using it, and tries to replace old saves safely.
- The tests pretend to play and check walking, fighting, potions, saving, and
  typing commands. You do not need to open either game to run the tests.

## Suggested next steps

Try adding picture files for the characters, or give the hero another thing to
do. Before adding a new rule, write down what should happen and add a test that
checks it. For a bigger game, choose one of `proto` or `cprototype` to grow;
do not quietly mix two copies of the same game pieces.
