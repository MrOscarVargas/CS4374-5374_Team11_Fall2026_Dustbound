
package edu.utep.dustbound.ui;

import java.io.PrintStream;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.economy.Player;

/**
 * Console implementation of the Dustbound UI.
 *
 * Responsible for displaying information and receiving
 * input. Game rules are handled by the economy and
 * model subsystems.
 */
public class ConsoleCacheOpenerUI implements CacheOpenerUI {

    private final Scanner scanner;
    private final PrintStream output;

    /**
     * Creates a console UI using standard input and output.
     */
    public ConsoleCacheOpenerUI() {
        this(new Scanner(System.in), System.out);
    }

    /**
     * Allows input and output to be injected for testing.
     */
    public ConsoleCacheOpenerUI(
            Scanner scanner,
            PrintStream output) {

        this.scanner = Objects.requireNonNull(scanner);
        this.output = Objects.requireNonNull(output);
    }

    @Override
    public void displayShop() {
        output.println();
        output.println("================================");
        output.println("       DUSTBOUND - SHOP         ");
        output.println("================================");
        output.println("1. Open Supply Cache");
        output.println("2. View Collection Status");
        output.println("3. Sell Duplicate Cards");
        output.println("4. Exit Game");
        output.println("================================");
    }

    @Override
    public void displayCacheResults(List<Card> cards) {
        Objects.requireNonNull(cards, "Cards cannot be null");

        output.println();
        output.println("===== SUPPLY CACHE RESULTS =====");

        if (cards.isEmpty()) {
            output.println("No cards were obtained.");
        } else {
            for (int i = 0; i < cards.size(); i++) {
                Card card = Objects.requireNonNull(
                    cards.get(i), "Card cannot be null"
                );

                output.printf(
                    "%d. %s [%s] - %d Scrap value%n",
                    i + 1,
                    card.getName(),
                    card.getRarity(),
                    card.getBaseValue()
                );
            }
        }

        output.println("================================");
    }

    @Override
    public void displayCollectionStatus(Player player) {
        Objects.requireNonNull(player, "Player cannot be null");

        output.println();
        output.println("===== COLLECTION STATUS =====");
        output.println("Scrap Balance: " + player.getScrap());
        output.println(
            "Unique Cards: " +
            player.getCollection().getUniqueCount()
        );
        output.println("=============================");
    }

    @Override
    public String promptAction() {
        output.print("Enter your choice: ");

        if (!scanner.hasNextLine()) {
            return "";
        }

        return scanner.nextLine().trim();
    }

    @Override
    public void displayMessage(String message) {
        output.println(Objects.requireNonNull(message));
    }
}
