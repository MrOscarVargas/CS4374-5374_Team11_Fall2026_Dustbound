package edu.utep.dustbound.ui;

import java.util.List;
import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.economy.Player;

/** Interface for console now and a potential JavaFX UI later. */
public interface CacheOpenerUI {
    void displayShop();
    void displayCacheResults(List<Card> cards);
    void displayCollectionStatus(Player player);
    String promptAction();
    void displayMessage(String message);
}
