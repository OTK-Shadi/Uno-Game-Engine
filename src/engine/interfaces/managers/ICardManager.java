package engine.interfaces.managers;

import engine.cards.Card;
import engine.entities.Player;
import engine.interfaces.ICardGenerator;

import java.util.List;
import java.util.Stack;

public interface ICardManager {
    public void shuffle();
    public void playerDraw(Player player, int cardsNumber);
    public void generateDeck(ICardGenerator cardGenerator);
    public void reloadDeckFromDiscard();
    public void distributeCards();
    public void discardCard(Card card);
    public Card getTopCard();
    public int getDeckSize();
    public Stack<Card> getDiscardPile();
    public Stack<Card> getDeck();
    public Card drawOneCard();
}
