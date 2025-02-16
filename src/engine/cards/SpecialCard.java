package engine.cards;

import engine.constants.CardColor;
import engine.interfaces.IActionBehaviour;

public class SpecialCard extends Card {

    public SpecialCard(CardColor color, IActionBehaviour actionBehaviour) {
        super(color, ("" + color), actionBehaviour);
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
