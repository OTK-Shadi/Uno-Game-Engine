package engine.utils;

import engine.Game;
import engine.actions.DrawTwoAction;
import engine.cards.Card;
import engine.cards.NumberdCard;
import engine.constants.CardColor;
import engine.entities.Player;
import engine.interfaces.ICardFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Input {
    private BufferedReader br;
    private Game game;

    public Input(Game game) {
        br = new BufferedReader(new InputStreamReader(System.in));
        this.game = game;
    }

    public int takeNumberOfPlayers() throws IOException {
        int numberOfPlayers;
        System.out.println("Enter the number of players: ");
        while (true) {
            String input = br.readLine();
            try {
                numberOfPlayers = Integer.parseInt(input);
                if(game.isValidPlayers(numberOfPlayers)) {
                    System.out.println(numberOfPlayers + " Players created..");
                    break;
                } else {
                    System.out.println("Players number should be between ("
                            + game.getMinNumberOfPlayer() + "-" + game.getMaxNumberOfPlayer() + ")");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
        return numberOfPlayers;
    }

    public Card takePlayerCard(ICardFactory cardFactory) {
        Card card = null;
        System.out.println("Enter the card you want to play (e.g., blue-3, red-Skip): ");
        while (card == null) {
            try {
                String input = br.readLine().trim();
                String[] inputParts = input.split("\\s+", 2); // Split by space, if any

                String cardInput = inputParts[0];
                String extraInput = inputParts.length > 1 ? inputParts[1] : "";

                card = cardFactory.createCard(cardInput);
                if (card == null) {
                    System.out.println("Invalid card. Try again.");
                } else {
                    Player currentPlayer = game.getPlayerManager().getCurrentTurnPlayer();
                    if(extraInput.equalsIgnoreCase("Uno") && currentPlayer.getCardsNumber() == 2) {
                        currentPlayer.setUnoAnnouncement(true);
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading input. Please try again.");
            }
        }
        return card;
    }

    public String takeWildColor() {
        String color;
        System.out.println("Choose a wild color (RED, BLUE, GREEN, YELLOW):");
        while (true) {
            try {
                color = br.readLine().trim().toUpperCase();
                if (color.equals("RED") || color.equals("BLUE") ||
                        color.equals("GREEN") || color.equals("YELLOW")) {
                    return color;
                } else {
                    System.out.println("Invalid color. Please choose RED, BLUE, GREEN, or YELLOW:");
                }
            } catch (IOException e) {
                System.out.println("Error reading input. Please try again.");
            }
        }
    }
}
