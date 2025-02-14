package engine.managers;

import engine.cards.Card;
import engine.entities.Deck;
import engine.entities.DiscardPile;
import engine.entities.Player;
import engine.interfaces.ICardGenerator;
import engine.interfaces.managers.ICardManager;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class CardManager implements ICardManager {
    private Deck deck;
    private DiscardPile discardPile;

    public CardManager() {
        deck = new Deck();
        discardPile = new DiscardPile();
    }

    @Override
    public void shuffle() {
        if(deck == null)
            throw new IllegalStateException("Deck is not initialized.");
        Collections.shuffle(deck.getCards());
    }

    @Override
    public List<Card> draw(Player player, int cardsNumber) {
        List<Card> drawnCards = new ArrayList<>();
        if(deck.getSize() < cardsNumber) {
            reloadDeckFromDiscard();
            shuffle();
        }
        for(int i = 0; i < Math.min(cardsNumber, deck.getSize()); ++i) {
            drawnCards.add(deck.popNextCard());
        }
        return drawnCards;
    }

    @Override
    public void generateDeck(ICardGenerator cardGenerator) {
        deck.setCards(cardGenerator.execute());
        System.out.println(deck.getSize());
        shuffle();
        for (int i = 0; i < deck.getSize(); i++) {
            System.out.println("Index " + i + ": " + deck.getCards().get(i));
        }
    }

    @Override
    public void reloadDeckFromDiscard() {
        Card card = discardPile.popLastCard();
        while(!discardPile.isEmpty()) {
            deck.insertCard(discardPile.popLastCard());
        }
    }

    @Override
    public Card getTopCard() {
        return discardPile.getCards().peek();
    }

}
