package engine.cards;

import engine.constants.CardColor;
import engine.interfaces.IActionBehaviour;

public class SkipCard extends Card {

    public SkipCard(CardColor color, IActionBehaviour actionBehaviour) {
        super(color, color.name() + "-" + "Skip", actionBehaviour);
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
