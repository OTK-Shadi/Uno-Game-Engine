package engine.cards;

import engine.constants.CardColor;
import engine.interfaces.IActionBehaviour;

public class NumberdCard extends Card{
    private final int number;

    public NumberdCard(CardColor color, int number, IActionBehaviour actionBehaviour) {
        super(color, color.name() + "-" + number, actionBehaviour);
        this.number = number;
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
