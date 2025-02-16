package engine.interfaces;

import engine.cards.Card;

public interface ICardFactory {
    public Card createCard(String label);
}
