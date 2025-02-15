package engine.managers;

import engine.Game;
import engine.cards.Card;
import engine.entities.Deck;
import engine.entities.DiscardPile;
import engine.entities.Player;
import engine.interfaces.ICardGenerator;
import engine.interfaces.managers.ICardManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CardManager implements ICardManager {
    private Deck deck;
    private DiscardPile discardPile;
    private Game game;

    public CardManager(Game game) {
        this.game = game;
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
    public void draw(Player player, int cardsNumber) {
        List<Card> drawnCards = new ArrayList<>();
        if(deck.getSize() < cardsNumber) {
            reloadDeckFromDiscard();
            shuffle();
        }
        for(int i = 0; i < Math.min(cardsNumber, deck.getSize()); ++i) {
            drawnCards.add(deck.popNextCard());
        }
        player.addCards(drawnCards);
        player.setCardsToDraw(0);
    }

    @Override
    public void generateDeck(ICardGenerator cardGenerator) {
        deck.setCards(cardGenerator.execute());
        System.out.println(deck.getSize());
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
        discardCard(card);
    }

    @Override
    public Card getTopCard() {
        return discardPile.getCards().peek();
    }

    @Override
    public void distributeCards() {
        int cardsCount = game.getDistributionCount();
        List<Player> players = game.getPlayerManager().getPlayers();
        for(Player player : players) {
            draw(player, cardsCount);
        }
    }

    @Override
    public void discardCard(Card card) {
        discardPile.pushCard(card);
    }

}
