package engine.managers;

import engine.Game;
import engine.cards.Card;
import engine.entities.Player;
import engine.interfaces.IActionBehaviour;
import engine.interfaces.IFinishBehaviour;
import engine.interfaces.IFirstCardBehaviour;
import engine.interfaces.ITurnBehaviour;
import engine.interfaces.managers.IRuleManager;

public class RuleManager implements IRuleManager {

    private Game game;

    public RuleManager(Game game) {
        this.game = game;
    }

    @Override
    public boolean isValidPlay(Card card, Card topCard) {

        String[] cardParts = card.getLabel().split("-", 2);
        String[] topCardParts = topCard.getLabel().split("-", 2);

        String cardColor = cardParts[0];
        String cardValue = cardParts.length > 1 ? cardParts[1] : "";
        String topCardColor = topCardParts[0];
        String topCardValue = topCardParts.length > 1 ? topCardParts[1] : "";

        return cardColor.equalsIgnoreCase(topCardColor) || cardValue.equalsIgnoreCase(topCardValue) || cardColor.equalsIgnoreCase("wild");
    }

    @Override
    public void handlePlayerTurn(Player player, ITurnBehaviour turnBehaviour) {
        turnBehaviour.execute(game, player);
        if(player.isUno() && !player.getUnoAnnouncement()) {
            handleForgotUno(player);
        }
        if(player.isHandsEmpty()) {
            game.getPlayerManager().removePlayer(player);
        }
    }

    @Override
    public void handleGameFinished(IFinishBehaviour finishBehaviour) {
        finishBehaviour.execute();
    }

    @Override
    public void isValidPlayerCount(int numberOfPlayers) {
        if(numberOfPlayers < 1)
            throw new IllegalArgumentException("Minimum number of players should be at least 2!!");
        else if((game.getCardManager().getDeckSize() / numberOfPlayers) < 1)
            throw new IllegalArgumentException("Cards will not be enough!!");
    }

    @Override
    public void handleForgotUno(Player player) {
        game.getCardManager().playerDraw(player, 2);
    }

    @Override
    public void firstDiscardCardBehaviour(IFirstCardBehaviour firstCardBehaviour) {
        firstCardBehaviour.execute();
    }

}
