package edu.utep.dustbound.ui;

import java.util.List;
import java.util.Scanner;
import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.economy.Player;

public class ConsoleCacheOpenerUI implements CacheOpenerUI {
    private final Scanner scanner = new Scanner(System.in);
    public void displayShop() { throw new UnsupportedOperationException("TODO: displayShop"); }
    public void displayCacheResults(List<Card> cards) { throw new UnsupportedOperationException("TODO: displayCacheResults"); }
    public void displayCollectionStatus(Player player) { throw new UnsupportedOperationException("TODO: displayCollectionStatus"); }
    public String promptAction() { return scanner.nextLine(); }
    public void displayMessage(String message) { System.out.println(message); }
}
