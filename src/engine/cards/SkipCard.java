package engine.cards;

import engine.constants.CardColor;

public class SkipCard extends Card {

    public SkipCard(CardColor color) {
        super(color, color.name() + "-" + "Skip");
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
