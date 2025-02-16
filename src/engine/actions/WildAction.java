package engine.actions;

import engine.Game;
import engine.cards.SpecialCard;
import engine.constants.CardColor;
import engine.interfaces.IActionBehaviour;

public class WildAction implements IActionBehaviour {
    private static final WildAction INSTANCE = new WildAction();

    private WildAction() {}

    public static WildAction getInstance() {
        return INSTANCE;
    }

    @Override
    public void execute(Game game) {
        String color = game.getInput().takeWildColor();
        game.getCardManager().discardCard(new SpecialCard(CardColor.valueOf(color), NoAction.getInstance()));
    }
}
