package engine.utils;

import engine.Game;
import engine.entities.Player;
import engine.interfaces.ITurnBehaviour;

public class BasicTurnBehaviour implements ITurnBehaviour {
    @Override
    public void execute(Game game, Player currentPlayer) {
        if(currentPlayer.getCardsToDraw() > 0) {
            // player kaza drawn kaza cards and go to next player
            game.getCardManager().draw(currentPlayer, currentPlayer.getCardsToDraw());
            game.getPlayerManager().goNextTurn();
        } else {
            // take input for card
            // validate

            // applyeffect for the card
        }
    }
}
