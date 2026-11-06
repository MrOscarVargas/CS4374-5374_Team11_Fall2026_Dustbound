
package edu.utep.dustbound.ui;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.Rarity;
import edu.utep.dustbound.model.ToolCard;

class ConsoleCacheOpenerUITest {

    private ByteArrayOutputStream outputBuffer;
    private ConsoleCacheOpenerUI ui;

    private void setupUI(String input) {
        outputBuffer = new ByteArrayOutputStream();

        ui = new ConsoleCacheOpenerUI(
            new Scanner(input),
            new PrintStream(outputBuffer, true, StandardCharsets.UTF_8)
        );
    }

    private String getOutput() {
        return outputBuffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    void displayShopShowsMenuOptions() {
        setupUI("");

        ui.displayShop();

        assertTrue(getOutput().contains("Open Supply Cache"));
        assertTrue(getOutput().contains("View Collection Status"));
        assertTrue(getOutput().contains("Sell Duplicate Cards"));
        assertTrue(getOutput().contains("Exit Game"));
    }

    @Test
    void promptActionReturnsUserChoice() {
        setupUI("  1  \n");

        String choice = ui.promptAction();

        assertEquals("1", choice);
    }

    @Test
    void displayMessageShowsMessage() {
        setupUI("");

        ui.displayMessage("Welcome to Dustbound!");

        assertTrue(
            getOutput().contains("Welcome to Dustbound!")
        );
    }

    @Test
    void displayCacheResultsShowsCards() {
        setupUI("");

        Card card = new ToolCard(
            "Rusty Wrench",
            "An old scavenging tool",
            Rarity.COMMON,
            10,
            2,
            5
        );

        ui.displayCacheResults(List.of(card));

        assertTrue(getOutput().contains("Rusty Wrench"));
        assertTrue(getOutput().contains("COMMON"));
        assertTrue(getOutput().contains("10 Scrap value"));
    }

    @Test
    void displayCacheResultsHandlesEmptyList() {
        setupUI("");

        ui.displayCacheResults(List.of());

        assertTrue(
            getOutput().contains("No cards were obtained.")
        );
    }
}
