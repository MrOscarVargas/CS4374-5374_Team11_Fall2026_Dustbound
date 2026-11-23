package edu.utep.dustbound.ui.fx;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import edu.utep.dustbound.GameLoop;
import edu.utep.dustbound.StarterContent;
import edu.utep.dustbound.economy.Player;

/** JavaFX launcher */
public class FxApp extends Application {

    @Override
    public void start(Stage stage) {
        FxCacheOpenerUI ui = new FxCacheOpenerUI();
        StackPane root = ui.buildRoot();

        stage.setTitle("Dustbound");
        stage.setScene(new Scene(root, 1100, 760));
        stage.show();

        Thread gameThread = new Thread(() -> {
            Player player = new Player(200);
            GameLoop.run(StarterContent.buildPool(), StarterContent.buildShop(), player, ui);
            Platform.exit();
        }, "dustbound-game-loop");
        gameThread.setDaemon(true);
        gameThread.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
