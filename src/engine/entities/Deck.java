package engine.entities;

import engine.cards.Card;

import java.util.Objects;
import java.util.Stack;

public class Deck {
    private Stack<Card> cards;

    public Deck() {
        this.cards = new Stack<>();
    }
    public Deck(Stack<Card> cards) {
        this.cards = cards;
        if(this.cards == null)
            this.cards = new Stack<>();
    }

    public Stack<Card> getCards() {
        return cards;
    }

    public void setCards(Stack<Card> cards) {
        this.cards = cards;
    }

    public int getSize() {
        return cards.size();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public Card popNextCard() {
        return cards.pop();
    }

    public void insertCard(Card card) {
        this.cards.push(card);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Deck deck = (Deck) o;
        return Objects.equals(cards, deck.cards);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cards);
    }
}
