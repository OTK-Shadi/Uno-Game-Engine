package engine.interfaces.managers;

import engine.cards.Card;
import engine.entities.Player;
import engine.interfaces.IActionBehaviour;

public interface IRuleManager {
    public boolean isValidPlay(Card card, Card topCard);
    public void applyCardEffect(Card card, Player player);
    public boolean isRoundFinished();
    public void handleForgotUno(Player player);
    public void isValidPlayerCount(int numberOfPlayers);
    public void firstDiscardCardBehaviour(Player player);
}
