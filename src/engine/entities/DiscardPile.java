package engine.entities;

import engine.cards.Card;

import java.util.Objects;
import java.util.Stack;

public class DiscardPile {
    private Stack<Card> cards;

    public DiscardPile() {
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

    public Card popLastCard() {
        return cards.pop();
    }

    public void pushCard(Card card) {
        cards.push(card);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DiscardPile that = (DiscardPile) o;
        return Objects.equals(cards, that.cards);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cards);
    }
}
