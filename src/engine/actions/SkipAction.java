package engine.actions;

import engine.Game;
import engine.entities.Player;
import engine.interfaces.IActionBehaviour;

public class SkipAction implements IActionBehaviour {
    private static final SkipAction INSTANCE = new SkipAction();

    private SkipAction() {}

    public static SkipAction getInstance() {
        return INSTANCE;
    }

    @Override
    public void execute(Game game) {
        game.getPlayerManager().goNextTurn();
    }
}
