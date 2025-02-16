package engine.interfaces.managers;

import engine.cards.Card;
import engine.entities.Player;
import engine.interfaces.IActionBehaviour;
import engine.interfaces.IFinishBehaviour;
import engine.interfaces.IFirstCardBehaviour;
import engine.interfaces.ITurnBehaviour;

public interface IRuleManager {
    public boolean isValidPlay(Card card, Card topCard);
    public void handlePlayerTurn(Player player, ITurnBehaviour turnBehaviour);
    public void handleGameFinished(IFinishBehaviour finishBehaviour);
    public void handleForgotUno(Player player);
    public void isValidPlayerCount(int numberOfPlayers);
    public void firstDiscardCardBehaviour(IFirstCardBehaviour firstCardBehaviour);
}
