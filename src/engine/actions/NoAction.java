package engine.actions;

import engine.Game;
import engine.cards.Card;
import engine.entities.Player;
import engine.interfaces.IActionBehaviour;

public class NoAction implements IActionBehaviour {
    private static final NoAction INSTANCE = new NoAction();

    private NoAction() {}

    public static NoAction getInstance() {
        return INSTANCE;
    }
    @Override
    public void execute(Game game) {
        // do nothing
    }
}
