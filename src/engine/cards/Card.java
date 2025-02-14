package engine.cards;

import engine.constants.CardColor;

public abstract class Card {
    private CardColor color;
    private String label;
    private int score;

    protected Card(CardColor color, String label) {
        this.color = color;
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public CardColor getColor() {
        return color;
    }

    public abstract void performAction();

    public abstract int setScore();

    public abstract int getScore();
}
