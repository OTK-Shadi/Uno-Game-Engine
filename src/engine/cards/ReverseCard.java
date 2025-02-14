package engine.cards;

import engine.constants.CardColor;

public class ReverseCard extends Card {

    public ReverseCard(CardColor color) {
        super(color, color.name() + "-" + "Reverse");
    }

    @Override
    public void performAction() {

    }

    @Override
    public int setScore() {
        return 20;
    }

    @Override
    public int getScore() {
        return 20;
    }

    @Override
    public String toString() {
        return super.getLabel();
    }
}
