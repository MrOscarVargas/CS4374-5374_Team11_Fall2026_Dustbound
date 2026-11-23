package edu.utep.dustbound.actions;

import java.util.List;

import edu.utep.dustbound.model.Card;

/**
 * Command pattern: one GameAction per player-facing verb (open/sell/use/
 * status/quit), replacing the single switch statement GameLoop.run() used
 * to contain through Part 2. */
public interface GameAction {

    boolean execute(GameActionContext context);

    /**
     * Shared by SellDuplicateAction and UseCardAction. Through Part 2 this
     * exact block was duplicated inline in both of GameLoop's switch
     * branches. */
    static Card resolveOwnedCard(GameActionContext context) {
        List<Card> owned = context.player().getCollection().getOwnedCards();
        int index = Integer.parseInt(context.args()[1]) - 1;
        if (index < 0 || index >= owned.size()) {
            context.ui().displayMessage("No such card.");
            return null;
        }
        return owned.get(index);
    }
}
