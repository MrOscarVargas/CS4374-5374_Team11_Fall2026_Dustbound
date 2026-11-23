package edu.utep.dustbound.ui.fx;

import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import edu.utep.dustbound.economy.Cache;
import edu.utep.dustbound.economy.Player;
import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.ConsumableCard;
import edu.utep.dustbound.model.ToolCard;
import edu.utep.dustbound.model.Rarity;
import edu.utep.dustbound.ui.CacheOpenerUI;

/**
 * JavaFX implementation of CacheOpenerUI (SDD section 5).
 * THREADING: GameLoop.run is synchronous/blocking, JavaFX is event-driven,
 * so GameLoop runs on its own background thread and
 * actionQueue bridges the two, button/click handlers push an
 * action and return instantly, promptAction() blocks
 * on actionQueue.take() until one arrives. Every display method below
 * only touches JavaFX Nodes, so each is wrapped in Platform.runLater.
 */
public class FxCacheOpenerUI implements CacheOpenerUI {

    private final BlockingQueue<String> actionQueue = new LinkedBlockingQueue<>();

    private static final double DRAWN_CARD_ICON_SIZE = 150;
    private static final double COLLECTION_CARD_ICON_SIZE = 48;

    private final Label scrapLabel = new Label("Scrap: 0");
    private final VBox cachesColumn = new VBox(18);
    private final FlowPane drawnBox = new FlowPane(26, 26);
    private final Label emptyTableLabel = new Label("The table is empty - open a cache to draw cards.");
    private final FlowPane collectionBox = new FlowPane(12, 12);
    private final VBox collectionDrawer = new VBox();
    private final Label toastLabel = new Label();
    private final PauseTransition toastPause = new PauseTransition(Duration.seconds(2.2));
    private final FadeTransition toastFade = new FadeTransition(Duration.millis(600), toastLabel);

    private boolean collectionOpen = false;

    public FxCacheOpenerUI() {
        drawnBox.setAlignment(Pos.CENTER);
        collectionBox.setAlignment(Pos.CENTER);

        toastPause.setOnFinished(e -> toastFade.play());
        toastFade.setFromValue(1);
        toastFade.setToValue(0);
        toastLabel.setOpacity(0);
        toastLabel.setMouseTransparent(true);
    }

    /** Builds the root layout. Must be called on the FX thread. */
    public StackPane buildRoot() {
        Region hudSpacer = new Region();
        HBox.setHgrow(hudSpacer, Priority.ALWAYS);

        scrapLabel.setStyle("-fx-text-fill: #E8C074; -fx-font-size: 16px; -fx-font-weight: bold;");

        Button collectionToggle = new Button("Collection");
        collectionToggle.setOnAction(e -> toggleCollectionDrawer());
        styleGhostButton(collectionToggle);

        Button quitButton = new Button("Quit");
        quitButton.setOnAction(e -> actionQueue.offer("quit"));
        styleGhostButton(quitButton);

        HBox hudBar = new HBox(14, scrapLabel, hudSpacer, collectionToggle, quitButton);
        hudBar.setAlignment(Pos.CENTER_LEFT);
        hudBar.setPadding(new Insets(14, 20, 10, 20));

        cachesColumn.setAlignment(Pos.CENTER);
        cachesColumn.setPadding(new Insets(0, 10, 0, 20));

        emptyTableLabel.setStyle("-fx-text-fill: #8D7259; -fx-font-size: 13px; -fx-font-style: italic;");

        StackPane drawnArea = new StackPane(emptyTableLabel, drawnBox);
        HBox.setHgrow(drawnArea, Priority.ALWAYS);

        HBox tableCenter = new HBox(30, cachesColumn, drawnArea);
        tableCenter.setAlignment(Pos.CENTER);
        tableCenter.setPadding(new Insets(10, 30, 10, 20));

        BorderPane tableRoot = new BorderPane();
        tableRoot.setTop(hudBar);
        tableRoot.setCenter(tableCenter);
        tableRoot.setStyle("-fx-background-color: linear-gradient(to bottom, #3B2A1E, #1C140D);");

        Region vignette = new Region();
        vignette.setMouseTransparent(true);
        vignette.setStyle("-fx-background-color: radial-gradient(center 50% 45%, radius 80%, "
                + "transparent 55%, rgba(0,0,0,0.45) 100%);");

        ScrollPane collectionScroll = new ScrollPane(collectionBox);
        collectionScroll.setFitToWidth(true);
        collectionScroll.setPrefViewportHeight(180);
        collectionScroll.setStyle("-fx-background-color: transparent; -fx-background-insets: 0;");

        Label collectionTitle = new Label("Collection");
        collectionTitle.setStyle("-fx-text-fill: #E8C074; -fx-font-size: 14px; -fx-font-weight: bold;");

        Button closeDrawerButton = new Button("Close");
        closeDrawerButton.setOnAction(e -> toggleCollectionDrawer());
        styleGhostButton(closeDrawerButton);

        Region drawerSpacer = new Region();
        HBox.setHgrow(drawerSpacer, Priority.ALWAYS);
        HBox drawerHeader = new HBox(10, collectionTitle, drawerSpacer, closeDrawerButton);
        drawerHeader.setAlignment(Pos.CENTER_LEFT);

        collectionDrawer.getChildren().addAll(drawerHeader, collectionScroll);
        collectionDrawer.setSpacing(10);
        collectionDrawer.setPadding(new Insets(14, 20, 18, 20));
        collectionDrawer.setMaxWidth(Double.MAX_VALUE);
        collectionDrawer.setStyle("-fx-background-color: #241910; -fx-background-radius: 14 14 0 0; "
                + "-fx-border-color: #6D4C34; -fx-border-width: 2 0 0 0;");
        collectionDrawer.setVisible(false);
        collectionDrawer.setManaged(false);

        toastLabel.setStyle("-fx-background-color: rgba(0,0,0,0.55); -fx-text-fill: #F4E9D8; "
                + "-fx-font-size: 13px; -fx-padding: 8 16 8 16; -fx-background-radius: 6;");

        StackPane root = new StackPane(tableRoot, vignette, collectionDrawer, toastLabel);
        StackPane.setAlignment(collectionDrawer, Pos.BOTTOM_CENTER);
        StackPane.setAlignment(toastLabel, Pos.TOP_CENTER);
        StackPane.setMargin(toastLabel, new Insets(56, 0, 0, 0));
        return root;
    }

    private void toggleCollectionDrawer() {
        collectionOpen = !collectionOpen;
        collectionDrawer.setVisible(collectionOpen);
        collectionDrawer.setManaged(collectionOpen);
    }

    private void styleGhostButton(Button b) {
        b.setStyle("-fx-background-color: transparent; -fx-text-fill: #E8C074; -fx-border-color: #6D4C34; "
                + "-fx-border-width: 1; -fx-border-radius: 4; -fx-background-radius: 4; "
                + "-fx-font-size: 11px; -fx-cursor: hand;");
    }

    /** Small lift effect on hover. */
    private void attachHoverLift(VBox tile) {
        tile.setOnMouseEntered(e -> playScale(tile, 1.08));
        tile.setOnMouseExited(e -> playScale(tile, 1.0));
    }

    private void playScale(VBox tile, double target) {
        ScaleTransition st = new ScaleTransition(Duration.millis(120), tile);
        st.setToX(target);
        st.setToY(target);
        st.play();
    }

    /** A Cache rendered as a clickable object sitting on the table. */
    private VBox buildCacheTile(Cache cache, int actionIndex) {
        VBox tile = new VBox(8, PixelIcons.render(PixelIcons.CACHE_BOX, Color.web("#8D6E63"), 48));
        tile.setAlignment(Pos.CENTER);
        tile.setStyle("-fx-cursor: hand;");

        Label label = new Label(String.format("%d Scrap\n(%d cards)", cache.getPrice(), cache.getCardsPerCache()));
        label.setWrapText(true);
        label.setAlignment(Pos.CENTER);
        label.setMaxWidth(90);
        label.setStyle("-fx-text-fill: #D7B98E; -fx-font-size: 11px; -fx-text-alignment: center;");
        tile.getChildren().add(label);

        tile.setOnMouseClicked(e -> {
            CacheRevealOverlay.shake(tile);
            actionQueue.offer("open " + actionIndex);
        });
        attachHoverLift(tile);
        return tile;
    }

    /** physical card tiles. */
    private VBox buildCardTile(Card card, int count, boolean showSellButton, int sellActionIndex, double iconSize) {
        boolean large = iconSize >= 100;
        double borderWidth = large ? 5 : 3;
        double padding = large ? 18 : 10;
        String nameFontSize = large ? "20px" : "11px";
        String countFontSize = large ? "14px" : "10px";

        Color rarityColor = PixelIcons.colorFor(card.getRarity());
        boolean legendary = card.getRarity() == Rarity.LEGENDARY;
        VBox tile = new VBox(large ? 12 : 6,
                PixelIcons.render(PixelIcons.iconFor(card), rarityColor, iconSize, legendary));
        tile.setAlignment(Pos.CENTER);
        tile.setPadding(new Insets(padding, padding - 2, padding, padding - 2));
        tile.setPrefWidth(iconSize + (large ? 50 : 32));
        tile.setStyle(String.format(
                "-fx-background-color: #F4E9D8; -fx-border-color: %s; -fx-border-width: %s; "
                        + "-fx-background-radius: 10; -fx-border-radius: 10;",
                toCssHex(rarityColor), borderWidth));

        Label nameLabel = new Label(card.getName());
        nameLabel.setWrapText(true);
        nameLabel.setMaxWidth(iconSize + (large ? 40 : 20));
        nameLabel.setAlignment(Pos.CENTER);
        nameLabel.setStyle("-fx-font-size: " + nameFontSize + "; -fx-font-weight: bold; "
                + "-fx-text-alignment: center; -fx-text-fill: #3E2723;");
        tile.getChildren().add(nameLabel);

        if (card instanceof ConsumableCard consumable) {
            Label effectLabel = new Label(effectHint(consumable));
            effectLabel.setStyle("-fx-font-size: " + (large ? "13px" : "9px")
                    + "; -fx-text-fill: #8D5A2B; -fx-font-style: italic;");
            tile.getChildren().add(effectLabel);
        } else if (card instanceof ToolCard tool) {
            Label statsLabel = new Label(statsHint(tool));
            statsLabel.setStyle("-fx-font-size: " + (large ? "13px" : "9px")
                    + "; -fx-text-fill: #8D5A2B; -fx-font-style: italic;");
            tile.getChildren().add(statsLabel);
        }

        if (showSellButton) {
            Label countLabel = new Label("x" + count);
            countLabel.setStyle("-fx-font-size: " + countFontSize + "; -fx-text-fill: #6D4C41;");
            tile.getChildren().add(countLabel);

            // Only ConsumableCard gets a Use button: the SDD gives ToolCard
            // no player-facing activation (see ToolCard's Javadoc), so there's
            // no "use" action for the game loop to send for one.
            if (card instanceof ConsumableCard) {
                Button useButton = new Button("Use");
                useButton.setStyle("-fx-font-size: 9px;");
                useButton.setOnAction(e -> actionQueue.offer("use " + sellActionIndex));
                tile.getChildren().add(useButton);
            }

            Button sellButton = new Button("Sell dup.");
            sellButton.setStyle("-fx-font-size: 9px;");
            sellButton.setDisable(count <= 1);
            sellButton.setOnAction(e -> actionQueue.offer("sell " + sellActionIndex));
            tile.getChildren().add(sellButton);
        }
        attachHoverLift(tile);
        return tile;
    }

    /** description text shown under a ConsumableCard's name. */
    private String effectHint(ConsumableCard consumable) {
        return "+" + consumable.getEffectAmount() + " Scrap";
    }

    /**
     * Short stat readout shown under a ToolCard's name, called attackPower and
     * durability (Contracts 3.4.1/3.4.2), and displayed as plain stats.
     */
    private String statsHint(ToolCard tool) {
        return "ATK " + tool.getAttackPower() + " / DUR " + tool.getDurability();
    }

    /** Contract 5.2.1 equivalent. */
    @Override
    public void displayShop(List<Cache> available) {
        Platform.runLater(() -> {
            cachesColumn.getChildren().clear();
            for (int i = 0; i < available.size(); i++) {
                cachesColumn.getChildren().add(buildCacheTile(available.get(i), i + 1));
            }
        });
    }

    @Override
    public void displayCacheResults(List<Card> drawn) {
        Platform.runLater(() -> {
            drawnBox.getChildren().clear();
            for (int i = 0; i < drawn.size(); i++) {
                VBox tile = buildCardTile(drawn.get(i), 1, false, 0, DRAWN_CARD_ICON_SIZE);
                drawnBox.getChildren().add(tile);
                CacheRevealOverlay.flipReveal(tile, i);
            }
            emptyTableLabel.setVisible(drawn.isEmpty());
            emptyTableLabel.setManaged(drawn.isEmpty());

            StringBuilder names = new StringBuilder("Drew: ");
            for (int i = 0; i < drawn.size(); i++) {
                if (i > 0) {
                    names.append(", ");
                }
                names.append(drawn.get(i).getName());
            }
            showToast(names.toString());
        });
    }

    @Override
    public void displayCollectionStatus(Player player) {
        Platform.runLater(() -> {
            scrapLabel.setText("Scrap: " + player.getScrap());

            List<Card> owned = player.getCollection().getOwnedCards();
            collectionBox.getChildren().clear();
            for (int i = 0; i < owned.size(); i++) {
                Card card = owned.get(i);
                int count = player.getCollection().getCount(card);
                collectionBox.getChildren().add(buildCardTile(card, count, true, i + 1, COLLECTION_CARD_ICON_SIZE));
            }
        });
    }

    /**
     * Blocks the BACKGROUND game-loop thread until a button/click handler above
     * pushes an action.
     */
    @Override
    public String promptAction() {
        try {
            return actionQueue.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "quit";
        }
    }

    @Override
    public void displayMessage(String message) {
        Platform.runLater(() -> showToast(message));
    }

    private void showToast(String message) {
        toastPause.stop();
        toastFade.stop();
        toastLabel.setText(message);
        toastLabel.setOpacity(1);
        toastPause.playFromStart();
    }

    private static String toCssHex(Color c) {
        return String.format("#%02X%02X%02X",
                (int) Math.round(c.getRed() * 255),
                (int) Math.round(c.getGreen() * 255),
                (int) Math.round(c.getBlue() * 255));
    }
}
