package engine.actions;

import engine.Game;
import engine.interfaces.IActionBehaviour;

public class WildAction implements IActionBehaviour {
    private static final WildAction INSTANCE = new WildAction();

    private WildAction() {}

    public static WildAction getInstance() {
        return INSTANCE;
    }
    @Override
    public void execute(Game game) {
        // when the input is done
    }
}
