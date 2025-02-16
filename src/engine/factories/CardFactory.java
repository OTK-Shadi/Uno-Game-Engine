package engine.factories;

import engine.actions.*;
import engine.cards.*;
import engine.constants.CardColor;
import engine.interfaces.ICardFactory;

public class CardFactory implements ICardFactory {

    @Override
    public Card createCard(String label) {
        String[] cardParts = label.split("-", 2);
        String colorLabel = cardParts[0].trim().toUpperCase();

        CardColor color;
        try {
            color = CardColor.valueOf(colorLabel);
        } catch (IllegalArgumentException e) {
            return null;
        }

        String cardType = "";
        if(cardParts.length >= 2) {
            cardType = cardParts[1].trim().toUpperCase();
        }

        if("Wild".equalsIgnoreCase(colorLabel) && cardParts.length < 2) {
            return new WildCard(color, WildAction.getInstance());
        } else if("Reverse".equalsIgnoreCase(cardType)) {
            return new ReverseCard(color, ReverseAction.getInstance());
        } else if("Draw-2".equalsIgnoreCase(cardType)) {
            return new DrawTwoCard(color, DrawTwoAction.getInstance());
        } else if("Skip".equalsIgnoreCase(cardType)) {
            return new SkipCard(color, SkipAction.getInstance());
        } else if("draw-four".equalsIgnoreCase(cardType)) {
            return new WildDrawFourCard(color, WildDrawFourAction.getInstance());
        } else {
            try {
                int number = Integer.parseInt(cardType);
                if(number >= 0 && number <= 9)
                    return new NumberdCard(color, number, NoAction.getInstance());
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return  null;
    }
}
