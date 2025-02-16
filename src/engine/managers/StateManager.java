package engine.managers;

import engine.Game;
import engine.cards.Card;
import engine.constants.ConsoleColor;
import engine.entities.Player;
import engine.interfaces.managers.IStateManager;

import java.util.ArrayList;
import java.util.List;

public class StateManager implements IStateManager {
    private Game game;
    private boolean gameState;

    public StateManager(Game game) {
        this.gameState = false;
        this.game = game;
    }

    @Override
    public void printPlayerState(Player player) {
        // Print last card played with color
        System.out.println(ConsoleColor.CYAN.getCode() + "Last card played: "
                + formatCard(game.getCardManager().getTopCard()) + ConsoleColor.RESET.getCode());

        System.out.println(player.getName() + "'s Cards: ");
        System.out.print("[");

        List<Card> cards = player.getCards();

        for (int i = 0; i < cards.size(); i++) {
            Card card = cards.get(i);
            System.out.print(formatCard(card));
            if (i < cards.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    private String formatCard(Card card) {
        String label = card.getLabel();
        String color = label.split("-")[0].toLowerCase();

        switch (color) {
            case "red":
                return ConsoleColor.RED.getCode() + label + ConsoleColor.RESET.getCode();
            case "green":
                return ConsoleColor.GREEN.getCode() + label + ConsoleColor.RESET.getCode();
            case "yellow":
                return ConsoleColor.YELLOW.getCode() + label + ConsoleColor.RESET.getCode();
            case "blue":
                return ConsoleColor.BLUE.getCode() + label + ConsoleColor.RESET.getCode();
            default:
                return label;
        }
    }

    @Override
    public void showResults() {
        List<Player> results = new ArrayList<>();
        results.addAll(game.getPlayerManager().getFinishedPlayers());
        results.addAll(game.getPlayerManager().getPlayers());

        System.out.println(ConsoleColor.CYAN.getCode() + "Game Results:" + ConsoleColor.RESET.getCode());
        for (Player player : results) {
            System.out.println(ConsoleColor.BLUE.getCode() + player.getName() + ConsoleColor.RESET.getCode() + " - " +
                    ConsoleColor.YELLOW.getCode() + "Score: " + player.getScore() + ConsoleColor.RESET.getCode());
        }

    }

    @Override
    public boolean isGameOver() {
        return game.getGameFinishBehaviour().isGameFinish();
    }

}
