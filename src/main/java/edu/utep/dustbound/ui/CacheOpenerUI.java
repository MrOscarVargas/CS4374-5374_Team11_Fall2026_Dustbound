
package edu.utep.dustbound.ui;

import java.util.List;

import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.economy.Player;

/**
 * Defines the user interface operations for Dustbound.
 *
 * The interface separates presentation from game logic,
 * allowing different UI implementations in the future.
 */
public interface CacheOpenerUI {

    /** Displays the available game actions. */
    void displayShop();

    /** Displays cards obtained from opening a Supply Cache. */
    void displayCacheResults(List<Card> cards);

    /** Displays the player's Scrap balance and collection summary. */
    void displayCollectionStatus(Player player);

    /** Prompts the player to choose an action. */
    String promptAction();

    /** Displays a general message to the player. */
    void displayMessage(String message);
}
