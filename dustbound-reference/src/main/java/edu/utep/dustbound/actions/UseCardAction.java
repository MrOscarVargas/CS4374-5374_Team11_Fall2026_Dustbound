package edu.utep.dustbound.actions;

import edu.utep.dustbound.model.Card;
import edu.utep.dustbound.model.ConsumableCard;

/** activate an owned ConsumableCard using "use" command. */
public final class UseCardAction implements GameAction {

    @Override
    public boolean execute(GameActionContext context) {
        Card card = GameAction.resolveOwnedCard(context);
        if (card == null) {
            return true;
        }
        if (card instanceof ConsumableCard consumable) {
            if (context.player().useConsumable(card)) {
                context.ui().displayMessage("Used " + consumable.getName() + " - gained "
                        + consumable.getEffectAmount() + " Scrap.");
            } else {
                context.ui().displayMessage("That card can't be used.");
            }
        } else {
            context.ui().displayMessage("That card can't be used.");
        }
        return true;
    }
}
