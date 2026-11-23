package edu.utep.dustbound;

import java.util.List;
import java.util.Map;

import edu.utep.dustbound.actions.GameAction;
import edu.utep.dustbound.actions.GameActionContext;
import edu.utep.dustbound.actions.OpenCacheAction;
import edu.utep.dustbound.actions.QuitAction;
import edu.utep.dustbound.actions.SellDuplicateAction;
import edu.utep.dustbound.actions.StatusAction;
import edu.utep.dustbound.actions.UseCardAction;
import edu.utep.dustbound.economy.Cache;
import edu.utep.dustbound.economy.Player;
import edu.utep.dustbound.model.CardPool;
import edu.utep.dustbound.ui.CacheOpenerUI;

/**
 * The game loop, pulled out of Main.
 *
 * Only ConsumableCard is wired up to a player-facing "use" action.
 *
 * Part 3 refactor: action dispatch (open/sell/use/status/quit) was
 * previously one inline switch statement here. It is now the Command pattern.
 */
public final class GameLoop {

    private static final Map<String, GameAction> ACTIONS = Map.of(
            "open", new OpenCacheAction(),
            "sell", new SellDuplicateAction(),
            "use", new UseCardAction(),
            "status", new StatusAction(),
            "quit", new QuitAction());

    private GameLoop() {
    }

    public static void run(CardPool pool, List<Cache> shop, Player player, CacheOpenerUI ui) {
        ui.displayMessage("Welcome to Dustbound! You have " + player.getScrap() + " Scrap to start.");

        boolean running = true;
        while (running) {
            ui.displayShop(shop);
            ui.displayCollectionStatus(player);
            String line = ui.promptAction();
            String[] parts = line.split("\\s+");

            GameAction action = ACTIONS.get(parts[0]);
            if (action == null) {
                ui.displayMessage("Unknown action.");
                continue;
            }
            running = action.execute(new GameActionContext(pool, shop, player, ui, parts));
        }
        ui.displayMessage("Thanks for playing!");
    }
}
