package engine.utils;

import engine.Game;
import engine.cards.Card;
import engine.cards.WildCard;
import engine.cards.WildDrawFourCard;
import engine.interfaces.IFirstCardBehaviour;

public class BasicFirstCardBehaviour implements IFirstCardBehaviour {
    private Game game;

    public BasicFirstCardBehaviour(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        Card firstCard = null;
        while(game.getCardManager().getDeckSize() > 0) {
            Card drawCard = game.getCardManager().getDeck().pop();
            if (!(drawCard instanceof WildCard) && !(drawCard instanceof WildDrawFourCard)) {
                firstCard = drawCard;
                break;
            }
        }
        if(firstCard == null) {
            throw new RuntimeException("The deck does not have a valid card to start the game.");
        }
        game.getCardManager().discardCard(firstCard);
    }
}
