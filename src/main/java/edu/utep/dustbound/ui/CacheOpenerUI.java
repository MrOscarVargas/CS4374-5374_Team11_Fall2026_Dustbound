package edu.utep.dustbound.ui;

import java.util.List;

import edu.utep.dustbound.economy.Cache;
import edu.utep.dustbound.economy.Player;
import edu.utep.dustbound.model.Card;

/**
 * SDD section 5.2 - CacheOpenerUI. Presents the Cache shop, cache-opening
 * results, and Collection/Scrap status, and collects the player's next
 * action.
 */
public interface CacheOpenerUI {

    /**
     * Contract 5.2.1. Pre: none. Post: available Caches + prices presented to the
     * player.
     */
    void displayShop(List<Cache> available);

    /** Contract 5.2.2. Pre: none. Post: drawn Cards presented in draw order. */
    void displayCacheResults(List<Card> drawn);

    /**
     * Contract 5.2.3. Pre: none. Post: Scrap balance + Collection summary
     * presented.
     */
    void displayCollectionStatus(Player player);

    /**
     * Contract 5.2.4. Pre: none. Post: returns a validated action string, example:
     * "open 1", "sell 3", "use 2", "status", "quit".
     */
    String promptAction();

    /** Contract 5.2.5. Pre: none. Post: message is presented to the player. */
    void displayMessage(String message);
}
