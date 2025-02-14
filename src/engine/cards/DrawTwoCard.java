package engine.cards;

import engine.constants.CardColor;

public class DrawTwoCard extends Card {

    public DrawTwoCard(CardColor color) {
        super(color, color.name() + "-" + "Draw-2");
    }

    @Override
    public void performAction() {

    }

    @Override
    public int setScore() {
        return 0;
    }

    @Override
    public int getScore() {
        return 0;
    }

    @Override
    public String toString() {
        return super.getLabel();
    }
}
