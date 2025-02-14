package engine.cards;

import engine.constants.CardColor;

public class WildDrawFourCard extends Card {

    public WildDrawFourCard(CardColor color) {
        super(color, "Wild-Draw-Four");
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
