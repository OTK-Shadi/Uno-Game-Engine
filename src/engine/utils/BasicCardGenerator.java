package engine.utils;

import engine.cards.*;
import engine.constants.CardColor;
import engine.interfaces.ICardGenerator;

import java.util.Stack;

public class BasicCardGenerator implements ICardGenerator {

    @Override
    public Stack<Card> execute() {
        Stack<Card> deck = new Stack<>();

        for (CardColor color : CardColor.values()) {
            if (color == CardColor.WILD) continue;
            addNumberCards(color, deck);
            addActionCards(color, deck);
        }

        addWildCards(deck);

        return deck;
    }

    public void addNumberCards(CardColor color, Stack<Card> deck) {
        deck.add(new NumberdCard(color, 0));
        for (int i = 1; i <= 9; i++) {
            deck.add(new NumberdCard(color, i));
            deck.add(new NumberdCard(color, i));
        }
    }

    public void addActionCards(CardColor color, Stack<Card> deck) {
        for(int i = 0; i < 2; ++i) {
            deck.add(new SkipCard(color));
            deck.add(new ReverseCard(color));
            deck.add(new DrawTwoCard(color));
        }
    }

    public void addWildCards(Stack<Card> deck) {
        for (int i = 0; i < 4; i++) {
            deck.add(new WildCard(CardColor.WILD));
            deck.add(new WildDrawFourCard(CardColor.WILD));
        }
    }
}