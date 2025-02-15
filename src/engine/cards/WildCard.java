package engine.cards;

import engine.constants.CardColor;
import engine.interfaces.IActionBehaviour;

public class WildCard extends Card {

    public WildCard(CardColor color, IActionBehaviour actionBehaviour) {
        super(color, "Wild", actionBehaviour);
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
