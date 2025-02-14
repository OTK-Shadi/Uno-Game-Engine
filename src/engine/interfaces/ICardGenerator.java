package engine.interfaces;

import engine.cards.Card;

import java.util.Stack;

public interface ICardGenerator {
    public Stack<Card> execute();
}
