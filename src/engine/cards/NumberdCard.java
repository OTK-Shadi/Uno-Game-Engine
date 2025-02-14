package engine.cards;

import engine.constants.CardColor;

public class NumberdCard extends Card{
    private final int number;

    public NumberdCard(CardColor color, int number) {
        super(color, color.name() + "-" + number);
        this.number = number;
    }

    @Override
    public void performAction() {

    }

    @Override
    public int setScore() {
        return number;
    }

    @Override
    public int getScore() {
        return number;
    }

    @Override
    public String toString() {
        return super.getLabel();
    }

}
