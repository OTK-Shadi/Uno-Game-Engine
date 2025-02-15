package engine.managers;

import engine.cards.Card;
import engine.entities.Player;
import engine.interfaces.IActionBehaviour;
import engine.interfaces.managers.IRuleManager;

public class RuleManager implements IRuleManager {


    @Override
    public boolean isValidPlay(Card card, Card topCard) {

        String[] cardParts = card.getLabel().split("-", 2);
        String[] topCardParts = topCard.getLabel().split("-", 2);

        String cardColor = cardParts[0];
        String cardValue = cardParts.length > 1 ? cardParts[1] : "";
        String topCardColor = topCardParts[0];
        String topCardValue = topCardParts.length > 1 ? topCardParts[1] : "";

        System.out.println(cardColor + " " + cardValue);
        System.out.println(topCardColor + " " + topCardValue);

        return cardColor.equals(topCardColor) || cardValue.equals(topCardValue);
    }

    @Override
    public void applyCardEffect(Card card, Player player) {

    }

    @Override
    public void isValidPlayerCount(int numberOfPlayers) {
//        if(numberOfPlayers < 1)
//            throw new IllegalArgumentException("Minimum number of players should be at least 2!!");
//        else if((cardsNumber / numberOfPlayers) < 1)
//            throw new IllegalArgumentException("Cards will not be enough!!");
    }

    @Override
    public boolean isRoundFinished() {
        return false;
    }

    @Override
    public void handleForgotUno(Player player) {

    }

    @Override
    public void firstDiscardCardBehaviour(Player player) {

    }

}
