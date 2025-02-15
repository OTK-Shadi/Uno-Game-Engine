package engine.cards;

import engine.constants.CardColor;
import engine.interfaces.IActionBehaviour;

public class WildDrawFourCard extends Card {

    public WildDrawFourCard(CardColor color, IActionBehaviour actionBehaviour) {
        super(color, "Wild-Draw-Four", actionBehaviour);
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
