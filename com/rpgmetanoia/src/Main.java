package com.rpgmetanoia.src;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class Main extends Application {
    private static final int MAX_HP = 100;
    private static final int MAX_MANA = 50;

    private final BorderPane root = new BorderPane();
    private final List<String> activityEntries = new ArrayList<>();
    private final Label goldText = new Label("245 gold");
    private final Label locationText = new Label("The Emberwilds");

    private int hp = 82;
    private int mana = 34;
    private int gold = 245;
    private boolean potionAvailable = true;

    private final String[] locations = {
        "The Emberwilds", "The Sunken Archive", "Frostfall Pass", "Moonlit Ruins"
    };

    @Override
    public void start(Stage stage) {
        root.setStyle("-fx-background-color: #101318;");
        root.setTop(buildHeader());
        root.setLeft(buildSidebar());
        root.setCenter(scrollable(buildOverview()));

        Scene scene = new Scene(root, 1180, 760);
        stage.setTitle("MyWorld — RPG Prototype");
        stage.setMinWidth(900);
        stage.setMinHeight(620);
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    private HBox buildHeader() {
        Label title = label("MYWORLD", 19, "#f1eee7", true);
        Label subtitle = label("PLAYER  ·  LEVEL 12", 11, "#a6a8af", true);
        VBox branding = new VBox(4, title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label status = label("●  ONLINE", 12, "#8fc49b", true);
        goldText.setStyle("-fx-text-fill: #e7c77b; -fx-font-size: 13px; -fx-font-weight: bold;");

        HBox header = new HBox(24, branding, spacer, status, goldText);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(18, 28, 18, 28));
        header.setStyle("-fx-background-color: #191d24; -fx-border-color: #292e37; -fx-border-width: 0 0 1 0;");
        return header;
    }

    private VBox buildSidebar() {
        Label menuTitle = label("YOUR JOURNEY", 10, "#858a95", true);
        VBox navigation = new VBox(10,
            navButton("Home", () -> show(buildOverview())),
            navButton("⌂   Exploration", () -> show(buildOverview())),
            navButton("♙   Character", () -> show(buildCharacter())),
            navButton("▤   Inventory", () -> show(buildInventory())),
            navButton("✦   Skills", () -> show(buildSkills())),
            navButton("◎   World", () -> show(buildWorld()))
        );

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        VBox player = new VBox(6,
            label("CURRENT LOCATION", 10, "#858a95", true),
            locationText,
            label("A quiet moment before the next quest.", 11, "#a6a8af", false)
        );
        locationText.setStyle("-fx-text-fill: #e7c77b; -fx-font-size: 14px; -fx-font-weight: bold;");
        player.setPadding(new Insets(14));
        player.setStyle(cardStyle());

        VBox sidebar = new VBox(18, menuTitle, navigation, spacer, player);
        sidebar.setPadding(new Insets(24, 16, 18, 16));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #15191f; -fx-border-color: #292e37; -fx-border-width: 0 1 0 0;");
        return sidebar;
    }

    private Button navButton(String text, Runnable action) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setPadding(new Insets(12, 14, 12, 14));
        button.setStyle("-fx-background-color: #20252e; -fx-text-fill: #d8d9dc; -fx-font-size: 13px; -fx-background-radius: 7; -fx-cursor: hand;");
        button.setOnAction(event -> action.run());
        return button;
    }

    private VBox buildOverview() {
        VBox page = page("Welcome back, Rowan", "Your adventure is ready when you are.");

        GridPane stats = new GridPane();
        stats.setHgap(14);
        stats.setVgap(14);
        stats.add(statCard("HEALTH", label(hp + " / " + MAX_HP, 16, "#f1eee7", true), progressBar(hp / (double) MAX_HP, "#8fc49b")), 0, 0);
        stats.add(statCard("MANA", label(mana + " / " + MAX_MANA, 16, "#f1eee7", true), progressBar(mana / (double) MAX_MANA, "#7899d0")), 1, 0);
        stats.add(statCard("GOLD", label(gold + " gold", 16, "#f1eee7", true), label("Ready for trade", 12, "#a6a8af", false)), 2, 0);
        for (int column = 0; column < 3; column++) {
            ColumnConstraints constraints = new ColumnConstraints();
            constraints.setPercentWidth(33.33);
            constraints.setHgrow(Priority.ALWAYS);
            stats.getColumnConstraints().add(constraints);
        }

        VBox lower = new VBox(16, buildLocationCard(), buildActivityCard());

        page.getChildren().addAll(stats, lower);
        return page;
    }

    private VBox statCard(String heading, Node main, Node detail) {
        VBox card = new VBox(11, label(heading, 10, "#9298a3", true), main, detail);
        card.setPadding(new Insets(17));
        card.setMinHeight(116);
        card.setStyle(cardStyle());
        return card;
    }

    private VBox buildLocationCard() {
        Label place = label(locationText.getText(), 21, "#f1eee7", true);
        Label description = label(locationDescription(locationText.getText()), 13, "#b4b7bf", false);
        description.setWrapText(true);

        Button explore = actionButton("Explore the area", "#745d35");
        explore.setOnAction(event -> explore());
        Button rest = actionButton("Take a short rest", "#303743");
        rest.setOnAction(event -> rest());

        VBox card = new VBox(14,
            label("CURRENT ADVENTURE", 10, "#e7c77b", true),
            place,
            description,
            new HBox(9, explore, rest)
        );
        card.setPadding(new Insets(20));
        card.setStyle(cardStyle());
        return card;
    }

    private VBox buildActivityCard() {
        if (activityEntries.isEmpty()) {
            activityEntries.add("Your journey continues.");
            activityEntries.add("Quest updated: A Spark in the Dark");
            activityEntries.add("You arrived in the Emberwilds.");
        }
        VBox entries = new VBox(9);
        for (String message : activityEntries) {
            Label entry = label("•  " + message, 12, "#c5c7cc", false);
            entry.setWrapText(true);
            entries.getChildren().add(entry);
        }
        VBox card = new VBox(12, label("RECENT ACTIVITY", 10, "#9298a3", true), entries);
        card.setPadding(new Insets(20));
        card.setMinWidth(250);
        card.setStyle(cardStyle());
        return card;
    }

    private VBox buildCharacter() {
        VBox page = page("Character", "Rowan · Human Ranger · Level 12");
        GridPane attributes = new GridPane();
        attributes.setHgap(14);
        attributes.setVgap(14);
        String[][] values = {
            {"STRENGTH", "16", "Strong enough to carry the expedition."},
            {"DEXTERITY", "21", "Quick hands and sure footing."},
            {"CONSTITUTION", "17", "Hardy from years on the road."},
            {"INTELLIGENCE", "14", "A practical student of old lore."},
            {"WISDOM", "19", "Reads the signs others overlook."},
            {"CHARISMA", "12", "Quiet, but not without presence."}
        };
        for (int i = 0; i < values.length; i++) {
            VBox stat = new VBox(8,
                label(values[i][0], 10, "#9298a3", true),
                label(values[i][1], 25, "#f1eee7", true),
                label(values[i][2], 12, "#a6a8af", false)
            );
            stat.setPadding(new Insets(17));
            stat.setStyle(cardStyle());
            attributes.add(stat, i % 2, i / 2);
        }
        attributes.getColumnConstraints().addAll(new ColumnConstraints(), new ColumnConstraints());
        page.getChildren().addAll(sectionTitle("Attributes"), attributes,
            sectionTitle("Equipped"), infoCard("Longbow of the Watch", "Weapon · Rare"),
            infoCard("Wayfarer's Mantle", "Armor · Uncommon"));
        return page;
    }

    private VBox buildInventory() {
        VBox page = page("Inventory", "Supplies and discoveries carried on your journey.");
        Button potionButton = potionAvailable ? actionButton("Use", "#426c50") : null;
        if (potionButton != null) potionButton.setDisable(hp >= MAX_HP);
        page.getChildren().addAll(
            inventoryRow("Healing potion", potionAvailable ? (hp >= MAX_HP ? "Restores 30 health · Health is full" : "Restores 30 health") : "Used", potionButton, () -> usePotion()),
            inventoryRow("Traveler's rations", "Food · 3 remaining", actionButton("Inspect", "#303743"), () -> addActivity("Rations: enough to keep you going.")),
            inventoryRow("Silver compass", "Quest item · Points toward the archive", actionButton("Inspect", "#303743"), () -> addActivity("The compass needle trembles toward the north.")),
            inventoryRow("Ashen token", "Key item · Warm to the touch", actionButton("Inspect", "#303743"), () -> addActivity("A faint ember glows at the center of the token."))
        );
        return page;
    }

    private HBox inventoryRow(String name, String description, Button action, Runnable onAction) {
        VBox details = new VBox(6, label(name, 15, "#f1eee7", true), label(description, 12, "#a6a8af", false));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        if (action != null) action.setOnAction(event -> onAction.run());
        HBox row = new HBox(16, details, spacer);
        if (action != null) row.getChildren().add(action);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(16));
        row.setStyle(cardStyle());
        return row;
    }

    private VBox buildSkills() {
        VBox page = page("Skills", "Choose an ability to use. Mana: " + mana + " / " + MAX_MANA);
        page.getChildren().addAll(
            skillRow("Firebolt", "A quick burst of flame", "Cost: 8 mana", 8),
            skillRow("Mend Wounds", "Restore a little health", "Cost: 12 mana", 12),
            skillRow("Hunter's Focus", "Sharpen your senses", "Cost: 6 mana", 6)
        );
        return page;
    }

    private HBox skillRow(String name, String description, String cost, int manaCost) {
        VBox details = new VBox(6,
            label(name, 15, "#f1eee7", true),
            label(description + "  ·  " + cost, 12, "#a6a8af", false)
        );
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Button use = actionButton("Use skill", "#4b5f86");
        use.setOnAction(event -> castSkill(name, manaCost));
        HBox row = new HBox(14, details, spacer, use);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(16));
        row.setStyle(cardStyle());
        return row;
    }

    private VBox buildWorld() {
        VBox page = page("World", "Choose a destination to update your current location.");
        for (String place : locations) {
            Button travel = actionButton("Travel", "#745d35");
            travel.setOnAction(event -> travelTo(place));
            VBox description = new VBox(6,
                label(place, 15, "#f1eee7", true),
                label(place.equals(locationText.getText()) ? "Current location · " + locationDescription(place) : "Unexplored region · A new chapter awaits", 12, "#a6a8af", false)
            );
            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);
            HBox row = new HBox(14, description, spacer, travel);
            row.setAlignment(Pos.CENTER_LEFT);
            row.setPadding(new Insets(16));
            row.setStyle(cardStyle());
            page.getChildren().add(row);
        }
        return page;
    }

    private VBox page(String title, String subtitle) {
        VBox page = new VBox(17);
        page.setPadding(new Insets(28, 30, 30, 30));
        Label heading = label(title, 27, "#f1eee7", true);
        Label subheading = label(subtitle, 13, "#a6a8af", false);
        VBox intro = new VBox(5, heading, subheading);
        intro.setPadding(new Insets(0, 0, 6, 0));
        page.getChildren().add(intro);
        return page;
    }

    private Label sectionTitle(String text) {
        return label(text, 14, "#e7c77b", true);
    }

    private VBox infoCard(String title, String description) {
        return new VBox(6, label(title, 14, "#f1eee7", true), label(description, 12, "#a6a8af", false));
    }

    private Button actionButton(String text, String color) {
        Button button = new Button(text);
        button.setPadding(new Insets(10, 14, 10, 14));
        button.setStyle("-fx-background-color: " + color + "; -fx-text-fill: #f1eee7; -fx-font-size: 12px; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;");
        return button;
    }

    private ProgressBar progressBar(double progress, String color) {
        ProgressBar bar = new ProgressBar(progress);
        bar.setMaxWidth(Double.MAX_VALUE);
        bar.setStyle("-fx-accent: " + color + ";");
        return bar;
    }

    private String locationDescription(String place) {
        switch (place) {
            case "The Emberwilds":
                return "Ancient trees loom over a trail of warm, glowing ash.";
            case "The Sunken Archive":
                return "Flooded halls shelter forgotten records beneath the surface.";
            case "Frostfall Pass":
                return "A narrow mountain trail disappears into the snow.";
            case "Moonlit Ruins":
                return "Pale stone towers catch the light of the night sky.";
            default:
                return "Ancient trees loom over a trail of warm, glowing ash.";
        }
    }

    private String cardStyle() {
        return "-fx-background-color: #1b2028; -fx-background-radius: 9; -fx-border-color: #2b313b; -fx-border-radius: 9;";
    }

    private Label label(String text, int size, String color, boolean bold) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: " + color + "; -fx-font-size: " + size + "px;" + (bold ? " -fx-font-weight: bold;" : ""));
        return label;
    }

    private ScrollPane scrollable(Node content) {
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setPannable(true);
        scrollPane.setStyle("-fx-background: #101318; -fx-background-color: #101318; -fx-border-color: transparent;");
        return scrollPane;
    }

    private void show(Node page) {
        root.setCenter(scrollable(page));
    }

    private void refreshHealth() {
        show(buildOverview());
    }

    private void refreshMana() {
        show(buildOverview());
    }

    private void rest() {
        int recovered = Math.min(20, MAX_HP - hp);
        if (recovered == 0) {
            addActivity("You are already at full health.");
            refreshHealth();
            return;
        }
        hp += recovered;
        addActivity("You rested and recovered " + recovered + " health.");
        refreshHealth();
    }

    private void usePotion() {
        if (!potionAvailable || hp >= MAX_HP) return;
        int recovered = Math.min(30, MAX_HP - hp);
        hp += recovered;
        potionAvailable = false;
        refreshHealth();
        addActivity("Used a healing potion and restored " + recovered + " health.");
        show(buildInventory());
    }

    private void castSkill(String skill, int cost) {
        if ("Mend Wounds".equals(skill) && hp >= MAX_HP) {
            addActivity("Your health is already full; Mend Wounds was not used.");
            show(buildSkills());
            return;
        }
        if (mana < cost) {
            addActivity("Not enough mana to use " + skill + ".");
            show(buildSkills());
            return;
        }
        mana -= cost;
        if ("Mend Wounds".equals(skill)) {
            int recovered = Math.min(20, MAX_HP - hp);
            hp += recovered;
            refreshHealth();
            addActivity("Used Mend Wounds and restored " + recovered + " health.");
        } else if ("Firebolt".equals(skill)) {
            addActivity("Cast Firebolt. A burst of flame lights the way.");
        } else {
            addActivity("Used Hunter's Focus. Your senses sharpen.");
        }
        show(buildSkills());
    }

    private void explore() {
        gold += 10;
        goldText.setText(gold + " gold");
        addActivity("Explored " + locationText.getText() + " and found 10 gold.");
        show(buildOverview());
    }

    private void travelTo(String place) {
        locationText.setText(place);
        addActivity("Traveled to " + place + ".");
        show(buildWorld());
    }

    private void addActivity(String message) {
        activityEntries.add(0, message);
        if (activityEntries.size() > 5) activityEntries.remove(activityEntries.size() - 1);
    }

    public static void main(String[] args) {
        launch(args);
    }
}