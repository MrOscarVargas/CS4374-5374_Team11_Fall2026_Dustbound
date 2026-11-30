package edu.utep.dustbound.ui;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.utep.dustbound.economy.Cache;
import edu.utep.dustbound.economy.Player;
import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.Rarity;
import edu.utep.dustbound.model.ToolCard;

/**
 * Adapted from the repo's ConsoleCacheOpenerUITest for this class's command
 * grammar.
 */
class ConsoleCacheOpenerUITest {

    private ByteArrayOutputStream outputBuffer;
    private ConsoleCacheOpenerUI ui;

    private void setupUI(String input) {
        outputBuffer = new ByteArrayOutputStream();
        ui = new ConsoleCacheOpenerUI(
                new Scanner(input),
                new PrintStream(outputBuffer, true, StandardCharsets.UTF_8));
    }

    private String getOutput() {
        return outputBuffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    void displayShopShowsCachePricesAndCardCounts() {
        setupUI("");

        ui.displayShop(List.of(new Cache(50, 3), new Cache(120, 5)));

        assertTrue(getOutput().contains("50 Scrap - 3 cards per open"));
        assertTrue(getOutput().contains("120 Scrap - 5 cards per open"));
    }

    @Test
    void promptActionReturnsUserChoice() {
        setupUI("open 1\n");

        String choice = ui.promptAction();

        assertEquals("open 1", choice);
    }

    @Test
    void promptActionRePromptsOnInvalidInputThenAcceptsValidOne() {
        setupUI("not a real command\nstatus\n");

        String choice = ui.promptAction();

        assertEquals("status", choice);
        assertTrue(getOutput().contains("Invalid action"));
    }

    @Test
    void displayMessageShowsMessage() {
        setupUI("");

        ui.displayMessage("Welcome to Dustbound!");

        assertTrue(getOutput().contains("Welcome to Dustbound!"));
    }

    @Test
    void displayCacheResultsShowsCards() {
        setupUI("");

        Card card = new ToolCard("Rusty Wrench", "An old scavenging tool", Rarity.COMMON, 10, 2, 5);

        ui.displayCacheResults(List.of(card));

        assertTrue(getOutput().contains("Rusty Wrench"));
        assertTrue(getOutput().contains("COMMON"));
        assertTrue(getOutput().contains("base value 10 Scrap"));
    }

    @Test
    void displayCacheResultsPreservesDrawOrderForMultipleCards() {
        setupUI("");

        Card first = new ToolCard("Rusty Wrench", "d", Rarity.COMMON, 10, 2, 5);
        Card second = new ToolCard("Mining Drill", "d", Rarity.UNCOMMON, 25, 8, 150);
        Card third = new ToolCard("Signal Beacon", "d", Rarity.RARE, 45, 11, 130);

        ui.displayCacheResults(List.of(first, second, third));

        String out = getOutput();
        int i1 = out.indexOf("Rusty Wrench");
        int i2 = out.indexOf("Mining Drill");
        int i3 = out.indexOf("Signal Beacon");
        assertTrue(i1 >= 0 && i2 > i1 && i3 > i2,
                "expected cards printed in draw order (Rusty Wrench, Mining Drill, Signal Beacon)");
    }

    @Test
    void displayCacheResultsHandlesEmptyList() {
        setupUI("");

        ui.displayCacheResults(List.of());

        assertEquals("=== You opened the cache and found: ===\n", getOutput());
    }

    @Test
    void displayCollectionStatusShowsScrapAndOwnedCards() {
        setupUI("");

        Player player = new Player(200);

        ui.displayCollectionStatus(player);

        assertTrue(getOutput().contains("Scrap: 200"));
        assertTrue(getOutput().contains("Collection (0 unique cards)"));
    }

    @Test
    void displayCollectionStatusListsOwnedCardsIncludingADuplicate() {
        setupUI("");

        Player player = new Player(75);
        Card card = new ToolCard("Rusty Wrench", "d", Rarity.COMMON, 10, 2, 5);
        player.getCollection().addCard(card);
        player.getCollection().addCard(card);

        ui.displayCollectionStatus(player);

        String out = getOutput();
        assertTrue(out.contains("Scrap: 75"));
        assertTrue(out.contains("Collection (1 unique cards):"));
        assertTrue(out.contains("Rusty Wrench x2"));
    }
}
