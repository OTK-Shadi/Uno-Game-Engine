package engine.actions;

import engine.Game;
import engine.cards.Card;
import engine.cards.SpecialCard;
import engine.constants.CardColor;
import engine.entities.Player;
import engine.interfaces.IActionBehaviour;

public class WildDrawFourAction implements IActionBehaviour {
    private static final WildDrawFourAction INSTANCE = new WildDrawFourAction();

    private WildDrawFourAction() {}

    public static WildDrawFourAction getInstance() {
        return INSTANCE;
    }

    @Override
    public void execute(Game game) {
        String color = game.getInput().takeWildColor();
        game.getCardManager().discardCard(new SpecialCard(CardColor.valueOf(color), NoAction.getInstance()));
        Player nextPlayer = game.getPlayerManager().getNextTurn().player;
        Player currentPlayer = game.getPlayerManager().getCurrentTurnPlayer();
        nextPlayer.setCardsToDraw(currentPlayer.getCardsToDraw() + 4);
        currentPlayer.setCardsToDraw(0);
    }
}
