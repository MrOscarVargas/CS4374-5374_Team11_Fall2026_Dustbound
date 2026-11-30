package edu.utep.dustbound.actions;

import edu.utep.dustbound.model.Card;

/** sell a duplicate owned Card for Scrap using the "sell" command. */
public final class SellDuplicateAction implements GameAction {

    @Override
    public boolean execute(GameActionContext context) {
        Card card = GameAction.resolveOwnedCard(context);
        if (card == null) {
            return true;
        }
        int credited = context.player().sellDuplicate(card);
        if (credited > 0) {
            context.ui().displayMessage("Sold a duplicate " + card.getName() + " for " + credited + " Scrap.");
        } else {
            context.ui().displayMessage("You don't have a duplicate of that card to sell.");
        }
        return true;
    }
}
