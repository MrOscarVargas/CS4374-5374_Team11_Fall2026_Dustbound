package edu.utep.dustbound.actions;

/** re-displays the player's Scrap and Collection using "status" command. */
public final class StatusAction implements GameAction {

    @Override
    public boolean execute(GameActionContext context) {
        context.ui().displayCollectionStatus(context.player());
        return true;
    }
}
