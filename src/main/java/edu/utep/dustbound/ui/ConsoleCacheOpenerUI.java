package edu.utep.dustbound.ui;

import java.io.PrintStream;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

import edu.utep.dustbound.economy.Cache;
import edu.utep.dustbound.economy.Player;
import edu.utep.dustbound.model.Card;

/**
 * SDD section 5.3 - ConsoleCacheOpenerUI. Concrete text/console
 * implementation of CacheOpenerUI, with input/output constructor-injectable.
 */
public class ConsoleCacheOpenerUI implements CacheOpenerUI {

    private final Scanner scanner;
    private final PrintStream output;

    public ConsoleCacheOpenerUI() {
        this(new Scanner(System.in), System.out);
    }

    public ConsoleCacheOpenerUI(Scanner scanner, PrintStream output) {
        this.scanner = Objects.requireNonNull(scanner);
        this.output = Objects.requireNonNull(output);
    }

    /** Contract 5.3.1. Pre: none. Post: Cache list text printed to the console. */
    @Override
    public void displayShop(List<Cache> available) {
        output.println("=== Cache Shop ===");
        for (int i = 0; i < available.size(); i++) {
            Cache cache = available.get(i);
            output.printf("  [%d] %d Scrap - %d cards per open%n",
                    i + 1, cache.getPrice(), cache.getCardsPerCache());
        }
    }

    /**
     * Contract 5.3.2. Pre: none. Post: drawn-Cards text printed to the console, in
     * draw order.
     */
    @Override
    public void displayCacheResults(List<Card> drawn) {
        output.println("=== You opened the cache and found: ===");
        for (Card card : drawn) {
            output.printf("  - %s [%s] (base value %d Scrap)%n",
                    card.getName(), card.getRarity(), card.getBaseValue());
        }
    }

    /**
     * Contract 5.3.3. Pre: none. Post: status text printed to the console.
     * Prints the unique-card count and the owned-card list, indexed for
     * "sell <#>", since this method takes no CardPool to compare against.
     */
    @Override
    public void displayCollectionStatus(Player player) {
        output.printf("Scrap: %d%n", player.getScrap());
        List<Card> owned = player.getCollection().getOwnedCards();
        output.printf("Collection (%d unique cards):%n", owned.size());
        for (int i = 0; i < owned.size(); i++) {
            Card card = owned.get(i);
            output.printf("  [%d] %s x%d%n", i + 1, card.getName(), player.getCollection().getCount(card));
        }
    }

    /**
     * Contract 5.3.4. Pre: none. Post: returns a validated action string;
     * invalid input causes a re-prompt rather than a crash.
     * Accepted actions: "open <#>", "sell <#>", "use <#>", "status", "quit".
     */
    @Override
    public String promptAction() {
        while (true) {
            output.print("> ");
            if (!scanner.hasNextLine()) {
                return "quit";
            }
            String line = scanner.nextLine().trim().toLowerCase();
            if (line.matches("open \\d+") || line.matches("sell \\d+") || line.matches("use \\d+")
                    || line.equals("status") || line.equals("quit")) {
                return line;
            }
            output.println("Invalid action. Try: \"open <#>\", \"sell <#>\", \"use <#>\", \"status\", or \"quit\".");
        }
    }

    /** Contract 5.3.5. Pre: none. Post: message printed to the console. */
    @Override
    public void displayMessage(String message) {
        output.println(Objects.requireNonNull(message));
    }
}
