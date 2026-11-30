
package edu.utep.dustbound.ui;

/**
 * Temporary preview for testing the console UI
 * before integration with the game logic.
 */
public class ConsoleUIPreview {

    public static void main(String[] args) {

        CacheOpenerUI ui = new ConsoleCacheOpenerUI();

        ui.displayMessage("Welcome to Dustbound!");

        boolean running = true;

        while (running) {

            ui.displayShop(java.util.Collections.emptyList());

            String choice = ui.promptAction();

            switch (choice) {

                case "1":
                    ui.displayMessage(
                        "Supply Cache opening is not connected yet."
                    );
                    break;

                case "2":
                    ui.displayMessage(
                        "Collection status will be available after integration."
                    );
                    break;

                case "3":
                    ui.displayMessage(
                        "Selling duplicates is not connected yet."
                    );
                    break;

                case "4":
                    ui.displayMessage("Thanks for playing Dustbound!");
                    running = false;
                    break;

                default:
                    ui.displayMessage(
                        "Invalid choice. Please select 1-4."
                    );
            }
        }
    }
}
