package engine.cards;

import engine.constants.CardColor;
import engine.interfaces.IActionBehaviour;

public class ReverseCard extends Card {

    public ReverseCard(CardColor color, IActionBehaviour actionBehaviour) {
        super(color, color.name() + "-" + "Reverse", actionBehaviour);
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
