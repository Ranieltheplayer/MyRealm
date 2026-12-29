package com.rpgmetanoia.example.ui;

import com.rpgmetanoia.example.game.Action;
import com.rpgmetanoia.example.game.FixedStepLoop;
import com.rpgmetanoia.example.game.GameWorld;
import com.rpgmetanoia.example.game.Room;
import com.rpgmetanoia.example.model.Position;
import com.rpgmetanoia.example.persistence.SaveRepository;

import javax.swing.AbstractAction;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Draws the game in a window and listens for the player's key presses.
 *
 * <p>This class is like the game's picture book: it paints the board, hero,
 * slime, and potion. It asks {@link GameWorld} what is allowed, so the drawing
 * does not make up its own game rules.</p>
 */
public final class GamePanel extends JPanel {
    /** Width and height of one square on the board, in picture pixels. */
    private static final int TILE_SIZE = 52;
    /** Extra room under the board for health and helpful words. */
    private static final int STATUS_HEIGHT = 110;
    /** The color used to paint places the hero can walk. */
    private static final Color FLOOR = new Color(63, 84, 70);
    /** The color used for stones and other blocked places. */
    private static final Color WALL = new Color(92, 91, 102);

    // The board and save box that this window shows.
    private GameWorld world;
    private final SaveRepository saves;
    // The clock helps the game move in even little steps.
    private final FixedStepLoop loop = new FixedStepLoop();
    // Key presses wait here until the next game step can use them.
    private final Deque<Action> pendingActions = new ArrayDeque<>();
    // This timer asks the window to update and draw again and again.
    private final Timer timer;
    private long previousFrameNanos;
    // Extra words for things like save and load messages.
    private String statusMessage;

    /** Makes the game window, sets its size and controls, and starts its clock. */
    public GamePanel(GameWorld world, SaveRepository saves) {
        this.world = world;
        this.saves = saves;
        // Make room for every board square and the words below the board.
        setPreferredSize(new Dimension(Room.WIDTH * TILE_SIZE, Room.HEIGHT * TILE_SIZE + STATUS_HEIGHT));
        setBackground(new Color(22, 27, 32));
        setFocusable(true);
        installControls();
        previousFrameNanos = System.nanoTime();
        // Ask for a new game picture about every 16 milliseconds.
        timer = new Timer(16, this::onFrame);
        timer.start();
    }

    /** Connects keyboard buttons to the things the player can do. */
    private void installControls() {
        InputMap input = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        bind(input, "pressed W", "up", () -> enqueue(Action.MOVE_UP));
        bind(input, "pressed UP", "up-arrow", () -> enqueue(Action.MOVE_UP));
        bind(input, "pressed S", "down", () -> enqueue(Action.MOVE_DOWN));
        bind(input, "pressed DOWN", "down-arrow", () -> enqueue(Action.MOVE_DOWN));
        bind(input, "pressed A", "left", () -> enqueue(Action.MOVE_LEFT));
        bind(input, "pressed LEFT", "left-arrow", () -> enqueue(Action.MOVE_LEFT));
        bind(input, "pressed D", "right", () -> enqueue(Action.MOVE_RIGHT));
        bind(input, "pressed RIGHT", "right-arrow", () -> enqueue(Action.MOVE_RIGHT));
        bind(input, "pressed SPACE", "interact", () -> enqueue(Action.INTERACT));
        bind(input, "pressed E", "drink", () -> enqueue(Action.DRINK_POTION));
        bind(input, "pressed F", "attack", () -> enqueue(Action.ATTACK));
        bind(input, "pressed F5", "save", this::save);
        bind(input, "pressed F9", "load", this::load);
    }

    /**
     * Makes one key run one small job.
     *
     * <p>The key's name is connected to a job, then Swing runs that job when
     * the player presses the key.</p>
     */
    private void bind(InputMap input, String keyStroke, String actionName, Runnable action) {
        input.put(KeyStroke.getKeyStroke(keyStroke), actionName);
        getActionMap().put(actionName, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                action.run();
            }
        });
    }

    /** Puts a player's move in line to happen during the next game step. */
    private void enqueue(Action action) {
        statusMessage = null;
        pendingActions.addLast(action);
    }

    /** Updates the game clock, handles a waiting move, and asks the window to redraw. */
    private void onFrame(ActionEvent event) {
        long now = System.nanoTime();
        // Find out how much time passed since the last picture.
        double elapsedSeconds = (now - previousFrameNanos) / 1_000_000_000.0;
        previousFrameNanos = now;
        // The clock runs the game in little even steps and takes the oldest waiting move.
        loop.advance(elapsedSeconds, () -> world.update(
                FixedStepLoop.STEP_SECONDS, pendingActions.pollFirst()));
        repaint();
    }

    /** Saves the game and shows whether the save worked. */
    private void save() {
        try {
            saves.save(world);
            statusMessage = "Game saved.";
        } catch (IOException exception) {
            statusMessage = "Save failed: " + exception.getMessage();
            System.err.println(statusMessage);
        }
        repaint();
    }

    /** Loads the saved game and clears moves that were waiting for the old game. */
    private void load() {
        try {
            world = saves.load();
            // Do not carry old key presses into the newly loaded game.
            pendingActions.clear();
            statusMessage = world.message();
        } catch (IOException | IllegalArgumentException exception) {
            statusMessage = "Load failed: " + exception.getMessage();
            System.err.println(statusMessage);
        }
        repaint();
    }

    /** Paints a fresh picture of the board and everything shown below it. */
    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        // Draw on a copy so the window's own paint tools stay untouched.
        Graphics2D canvas = (Graphics2D) graphics.create();
        canvas.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Paint the floor first, then the things that sit on top of it.
        drawRoom(canvas);
        drawPotion(canvas);
        drawSlime(canvas);
        drawPlayer(canvas);
        drawStatus(canvas);
        canvas.dispose();
    }

    /** Colors every board square as floor or wall. */
    private void drawRoom(Graphics2D canvas) {
        for (int y = 0; y < Room.HEIGHT; y++) {
            for (int x = 0; x < Room.WIDTH; x++) {
                Position tile = new Position(x, y);
                canvas.setColor(world.room().isWalkable(tile) ? FLOOR : WALL);
                // Turn the board's square number into a place on the window.
                canvas.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE - 2, TILE_SIZE - 2);
            }
        }
    }

    /** Draws the potion if the hero has not picked it up yet. */
    private void drawPotion(Graphics2D canvas) {
        if (!world.potionAvailable()) {
            return;
        }
        // Move from the board spot to the matching place in the window picture.
        Position position = world.potionPosition();
        int x = position.x() * TILE_SIZE;
        int y = position.y() * TILE_SIZE;
        canvas.setColor(new Color(67, 180, 240));
        canvas.fillRoundRect(x + 17, y + 14, 18, 26, 8, 8);
        canvas.setColor(Color.WHITE);
        canvas.fillRect(x + 21, y + 10, 10, 7);
    }

    /** Draws the slime, its health, and a tiny up-and-down wiggle. */
    private void drawSlime(Graphics2D canvas) {
        if (!world.slime().isAlive()) {
            return;
        }
        Position position = world.slime().position();
        // A sine wave makes the slime gently bob instead of staying still.
        int bob = (int) (Math.sin(world.animationTime() * 5) * 2);
        int x = position.x() * TILE_SIZE;
        int y = position.y() * TILE_SIZE + bob;
        canvas.setColor(new Color(145, 210, 91));
        canvas.fillOval(x + 10, y + 14, 32, 30);
        canvas.setColor(Color.DARK_GRAY);
        canvas.fillOval(x + 18, y + 23, 4, 5);
        canvas.fillOval(x + 30, y + 23, 4, 5);
        canvas.setColor(Color.WHITE);
        canvas.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        canvas.drawString("HP " + world.slime().health(), x + 7, y + 10);
    }

    /** Draws the hero and a tiny breathing-like wiggle. */
    private void drawPlayer(Graphics2D canvas) {
        Position position = world.player().position();
        // Change the size just a little as the game clock moves.
        int pulse = (int) ((Math.sin(world.animationTime() * 4) + 1) * 2);
        int x = position.x() * TILE_SIZE;
        int y = position.y() * TILE_SIZE;
        canvas.setColor(new Color(101, 155 + pulse, 255));
        canvas.fillRoundRect(x + 13, y + 10 - pulse, 27, 36 + pulse, 10, 10);
        canvas.setColor(Color.WHITE);
        canvas.fillOval(x + 20, y + 20 - pulse, 4, 5);
        canvas.fillOval(x + 30, y + 20 - pulse, 4, 5);
    }

    /** Draws the hero's health, potion count, key guide, and latest message. */
    private void drawStatus(Graphics2D canvas) {
        int top = Room.HEIGHT * TILE_SIZE;
        canvas.setColor(new Color(22, 27, 32));
        canvas.fillRect(0, top, getWidth(), STATUS_HEIGHT);
        canvas.setColor(Color.WHITE);
        canvas.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        canvas.drawString("Health " + world.player().health() + "/" + world.player().maximumHealth()
                + "    Potions " + world.player().potions(), 14, top + 25);
        canvas.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        canvas.drawString("WASD/arrows move | Space pickup | E drink | F attack | F5 save | F9 load",
                14, top + 51);
        canvas.drawString(statusMessage == null ? world.message() : statusMessage, 14, top + 78);
    }
}
