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

public final class GamePanel extends JPanel {
    private static final int TILE_SIZE = 52;
    private static final int STATUS_HEIGHT = 110;
    private static final Color FLOOR = new Color(63, 84, 70);
    private static final Color WALL = new Color(92, 91, 102);

    private GameWorld world;
    private final SaveRepository saves;
    private final FixedStepLoop loop = new FixedStepLoop();
    private final Deque<Action> pendingActions = new ArrayDeque<>();
    private final Timer timer;
    private long previousFrameNanos;
    private String statusMessage;

    public GamePanel(GameWorld world, SaveRepository saves) {
        this.world = world;
        this.saves = saves;
        setPreferredSize(new Dimension(Room.WIDTH * TILE_SIZE, Room.HEIGHT * TILE_SIZE + STATUS_HEIGHT));
        setBackground(new Color(22, 27, 32));
        setFocusable(true);
        installControls();
        previousFrameNanos = System.nanoTime();
        timer = new Timer(16, this::onFrame);
        timer.start();
    }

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

    private void bind(InputMap input, String keyStroke, String actionName, Runnable action) {
        input.put(KeyStroke.getKeyStroke(keyStroke), actionName);
        getActionMap().put(actionName, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                action.run();
            }
        });
    }

    private void enqueue(Action action) {
        statusMessage = null;
        pendingActions.addLast(action);
    }

    private void onFrame(ActionEvent event) {
        long now = System.nanoTime();
        double elapsedSeconds = (now - previousFrameNanos) / 1_000_000_000.0;
        previousFrameNanos = now;
        loop.advance(elapsedSeconds, () -> world.update(
                FixedStepLoop.STEP_SECONDS, pendingActions.pollFirst()));
        repaint();
    }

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

    private void load() {
        try {
            world = saves.load();
            pendingActions.clear();
            statusMessage = world.message();
        } catch (IOException | IllegalArgumentException exception) {
            statusMessage = "Load failed: " + exception.getMessage();
            System.err.println(statusMessage);
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D canvas = (Graphics2D) graphics.create();
        canvas.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        drawRoom(canvas);
        drawPotion(canvas);
        drawSlime(canvas);
        drawPlayer(canvas);
        drawStatus(canvas);
        canvas.dispose();
    }

    private void drawRoom(Graphics2D canvas) {
        for (int y = 0; y < Room.HEIGHT; y++) {
            for (int x = 0; x < Room.WIDTH; x++) {
                Position tile = new Position(x, y);
                canvas.setColor(world.room().isWalkable(tile) ? FLOOR : WALL);
                canvas.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE - 2, TILE_SIZE - 2);
            }
        }
    }

    private void drawPotion(Graphics2D canvas) {
        if (!world.potionAvailable()) {
            return;
        }
        Position position = world.potionPosition();
        int x = position.x() * TILE_SIZE;
        int y = position.y() * TILE_SIZE;
        canvas.setColor(new Color(67, 180, 240));
        canvas.fillRoundRect(x + 17, y + 14, 18, 26, 8, 8);
        canvas.setColor(Color.WHITE);
        canvas.fillRect(x + 21, y + 10, 10, 7);
    }

    private void drawSlime(Graphics2D canvas) {
        if (!world.slime().isAlive()) {
            return;
        }
        Position position = world.slime().position();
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

    private void drawPlayer(Graphics2D canvas) {
        Position position = world.player().position();
        int pulse = (int) ((Math.sin(world.animationTime() * 4) + 1) * 2);
        int x = position.x() * TILE_SIZE;
        int y = position.y() * TILE_SIZE;
        canvas.setColor(new Color(101, 155 + pulse, 255));
        canvas.fillRoundRect(x + 13, y + 10 - pulse, 27, 36 + pulse, 10, 10);
        canvas.setColor(Color.WHITE);
        canvas.fillOval(x + 20, y + 20 - pulse, 4, 5);
        canvas.fillOval(x + 30, y + 20 - pulse, 4, 5);
    }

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
