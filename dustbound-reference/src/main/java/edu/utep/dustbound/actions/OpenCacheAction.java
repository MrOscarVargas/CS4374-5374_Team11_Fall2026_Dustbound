package edu.utep.dustbound.actions;

import java.util.List;

import edu.utep.dustbound.economy.InsufficientScrapException;
import edu.utep.dustbound.model.Card;

/** buy and open a Cache from the shop using "open" command */
public final class OpenCacheAction implements GameAction {

    @Override
    public boolean execute(GameActionContext context) {
        int index = Integer.parseInt(context.args()[1]) - 1;
        if (index < 0 || index >= context.shop().size()) {
            context.ui().displayMessage("No such cache.");
            return true;
        }
        try {
            List<Card> drawn = context.player().openCache(context.shop().get(index), context.pool());
            context.ui().displayCacheResults(drawn);
        } catch (InsufficientScrapException e) {
            context.ui().displayMessage(e.getMessage());
        }
        return true;
    }
}
