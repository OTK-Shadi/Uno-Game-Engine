package engine.actions;

import engine.Game;
import engine.interfaces.IActionBehaviour;

public class ReverseAction implements IActionBehaviour {
    private static final ReverseAction INSTANCE = new ReverseAction();

    private ReverseAction() {}

    public static ReverseAction getInstance() {
        return INSTANCE;
    }

    @Override
    public void execute(Game game) {
        game.getPlayerManager().reverseGameDirection();
    }
}
