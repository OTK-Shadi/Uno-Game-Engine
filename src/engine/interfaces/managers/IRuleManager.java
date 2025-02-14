package engine.interfaces.managers;

import engine.cards.Card;
import engine.entities.Player;

public interface IRuleManager {
    public boolean isValidPlay(Card card, Card topCard);
    public void applyCardEffect(Card card, Player player);
    public int getMinPlayers();
    public int getMaxPlayers();
    public int setMinPlayers();
    public int setMaxPlayers();
    public void isRoundFinished();
    public void ForgotToUno(Player player);
}
