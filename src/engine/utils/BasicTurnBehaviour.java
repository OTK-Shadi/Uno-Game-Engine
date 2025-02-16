package engine.utils;

import engine.Game;
import engine.cards.Card;
import engine.entities.Player;
import engine.interfaces.ITurnBehaviour;

public class BasicTurnBehaviour implements ITurnBehaviour {
    @Override
    public void execute(Game game, Player currentPlayer) {
        if(currentPlayer.getCardsToDraw() > 0) {
            game.getCardManager().playerDraw(currentPlayer, currentPlayer.getCardsToDraw());
            return;
        }

        if(!game.getPlayerManager().isCurrentPlayerHasValidCard()) {
            game.getCardManager().playerDraw(currentPlayer, 1);
            return;
        }

        Card playerCard;
        while(true) {
            playerCard = game.getInput().takePlayerCard(game.getCardFactory());
            Card topCard = game.getCardManager().getTopCard();
            if(!game.getRuleManager().isValidPlay(playerCard, topCard)) {
                System.out.println("Your card doesn't match with the last card played");
                continue;
            }
            if(!currentPlayer.haveCard(playerCard)) {
                System.out.println("Your card doesn't match with any of cards on your hands");
                continue;
            }
            game.getCardManager().discardCard(playerCard);
            currentPlayer.removeFromHand(playerCard);
            break;
        }
        playerCard.performAction(game);
    }
}
