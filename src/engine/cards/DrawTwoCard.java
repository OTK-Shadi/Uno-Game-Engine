package engine.cards;

import engine.constants.CardColor;
import engine.interfaces.IActionBehaviour;

public class DrawTwoCard extends Card {

    public DrawTwoCard(CardColor color, IActionBehaviour actionBehaviour) {
        super(color, color.name() + "-" + "Draw-2", actionBehaviour);
    }

    @Override
    public int getScore() {
        return 0;
    }

    @Override
    public String toString() {
        return super.getLabel();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
