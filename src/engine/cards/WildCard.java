package engine.cards;

import engine.constants.CardColor;

public class WildCard extends Card {

    public WildCard(CardColor color) {
        super(color, "Wild");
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
