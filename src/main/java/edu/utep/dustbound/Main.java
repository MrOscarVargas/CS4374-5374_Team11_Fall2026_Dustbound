package edu.utep.dustbound;

import edu.utep.dustbound.economy.Player;
import edu.utep.dustbound.ui.CacheOpenerUI;
import edu.utep.dustbound.ui.ConsoleCacheOpenerUI;

/**
 * Console entry point. Builds the same starter content as the JavaFX
 * entry point (FxApp) and runs it through the shared GameLoop, just with
 * ConsoleCacheOpenerUI instead of FxCacheOpenerUI, but both are driven by the
 * exact same game logic, so the two are equivalent except for how they
 * look.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        Player player = new Player(200);
        CacheOpenerUI ui = new ConsoleCacheOpenerUI();
        GameLoop.run(StarterContent.buildPool(), StarterContent.buildShop(), player, ui);
    }
}
