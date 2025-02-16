package engine.entities;

import engine.cards.Card;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Player {
    private String name;
    private int score;
    private int cardsToDraw;
    private boolean unoAnnouncement;
    private List<Card> cards;

    public Player(String name) {
        this.name = name;
        score = 0;
        cards = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public List<Card> getCards() {
        return cards;
    }

    public void setCards(List<Card> cards) {
        this.cards = cards;
    }

    public int getCardsToDraw() {
        return cardsToDraw;
    }

    public void setCardsToDraw(int cardsToDraw) {
        this.cardsToDraw = cardsToDraw;
    }

    public boolean isHandsEmpty() {
        return cards.isEmpty();
    }

    public boolean isUno() {
        return cards.size() == 1;
    }

    public void addCards(List<Card> newCards) {
        cards.addAll(newCards);
    }

    public void removeFromHand(Card playerCard) {
        cards.remove(playerCard);
    }

    public boolean haveCard(Card card) {
        for(Card singleCard : cards) {
            if(singleCard.getLabel().equalsIgnoreCase(card.getLabel()))
                return true;
        }
        return false;
    }

    public boolean getUnoAnnouncement() {
        return unoAnnouncement;
    }

    public void setUnoAnnouncement(boolean unoAnnouncement) {
        this.unoAnnouncement = unoAnnouncement;
    }

    public int getCardsNumber() {
        return cards.size();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return score == player.score && Objects.equals(name, player.name) && Objects.equals(cards, player.cards);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, score, cards);
    }

}
