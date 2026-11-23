package edu.utep.dustbound.actions;

/** stops the game loop using "quit" command. */
public final class QuitAction implements GameAction {

    @Override
    public boolean execute(GameActionContext context) {
        return false;
    }
}
