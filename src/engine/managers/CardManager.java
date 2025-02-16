package engine.managers;

import engine.Game;
import engine.cards.Card;
import engine.cards.SpecialCard;
import engine.constants.ConsoleColor;
import engine.entities.Deck;
import engine.entities.DiscardPile;
import engine.entities.Player;
import engine.interfaces.ICardGenerator;
import engine.interfaces.managers.ICardManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class CardManager implements ICardManager {
    private final Deck deck;
    private final DiscardPile discardPile;
    private final Game game;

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
    public void playerDraw(Player player, int cardsNumber) {
        List<Card> drawnCards = new ArrayList<>();
        if(deck.getSize() < cardsNumber) {
            reloadDeckFromDiscard();
            shuffle();
        }
        int deckSize = getDeckSize();
        for(int i = 0; i < Math.min(cardsNumber, deckSize); ++i) {
            drawnCards.add(deck.popNextCard());
        }
        System.out.println(ConsoleColor.RED.getCode() + player.getName() + " Draw " +
                Math.min(cardsNumber, deckSize) + " cards" + ConsoleColor.RESET.getCode());
        player.addCards(drawnCards);
        player.setCardsToDraw(0);
    }

    @Override
    public Card drawOneCard() {
        return deck.getCards().pop();
    }

    @Override
    public void generateDeck(ICardGenerator cardGenerator) {
        deck.setCards(cardGenerator.execute());
        shuffle();
    }

    @Override
    public void reloadDeckFromDiscard() {
        Card card = discardPile.popLastCard();
        while(!discardPile.isEmpty()) {
            if(discardPile.getCards().peek() instanceof SpecialCard) {
                continue;
            }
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
            playerDraw(player, cardsCount);
        }
    }

    @Override
    public void discardCard(Card card) {
        discardPile.pushCard(card);
    }

    @Override
    public int getDeckSize() {
        return deck.getSize();
    }

    @Override
    public Stack<Card> getDiscardPile() {
        return discardPile.getCards();
    }

    @Override
    public Stack<Card> getDeck() {
        return deck.getCards();
    }

}
