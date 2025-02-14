package engine.interfaces.managers;

import engine.cards.Card;
import engine.entities.Player;
import engine.interfaces.ICardGenerator;

import java.util.List;

public interface ICardManager {
    public void shuffle();
    public List<Card> draw(Player player, int cardsNumber);
    public void generateDeck(ICardGenerator cardGenerator);
    public void reloadDeckFromDiscard();
    public Card getTopCard();
}
