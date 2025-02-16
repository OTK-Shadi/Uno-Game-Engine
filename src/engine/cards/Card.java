package engine.cards;

import engine.Game;
import engine.constants.CardColor;
import engine.interfaces.IActionBehaviour;

import java.util.Objects;

public abstract class Card {
    private CardColor color;
    private String label;
    private int score;
    private IActionBehaviour actionBehaviour;

    protected Card(CardColor color, String label, IActionBehaviour actionBehaviour) {
        this.color = color;
        this.label = label;
        this.actionBehaviour = actionBehaviour;
    }

    public String getLabel() {
        return label;
    }

    public CardColor getColor() {
        return color;
    }

    public void setColor(CardColor color) {
        this.color = color;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public IActionBehaviour getActionBehaviour() {
        return actionBehaviour;
    }

    public void setActionBehaviour(IActionBehaviour actionBehaviour) {
        this.actionBehaviour = actionBehaviour;
    }

    public void performAction(Game game) {
        actionBehaviour.execute(game);
    }

    public abstract int getScore();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Card card = (Card) obj;
        return Objects.equals(this.label, card.label);
    }

    @Override
    public int hashCode() {
        return Objects.hash(label);
    }

}
