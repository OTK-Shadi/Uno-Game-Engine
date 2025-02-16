package engine.managers;

import engine.Game;
import engine.cards.Card;
import engine.entities.Player;
import engine.entities.PlayerList;
import engine.entities.PlayerNode;
import engine.interfaces.IPlayerList;
import engine.interfaces.managers.IPlayerManager;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager implements IPlayerManager {
    private final IPlayerList playerList;
    private PlayerNode currentPlayer;
    private boolean isClockwise;
    private Game game;
    private List<Player> finishedPlayers;

    public PlayerManager(Game game) {
        this.isClockwise = false;
        this.playerList = new PlayerList();
        this.game = game;
        finishedPlayers = new ArrayList<>();
    }

    @Override
    public void createPlayers(int numberOfPlayers) {
        game.getRuleManager().isValidPlayerCount(numberOfPlayers);
        for(int i = 1; i <= numberOfPlayers; ++i) {
            addPlayer(new Player("Player " + i));
        }
        currentPlayer = playerList.getFirst();
    }

    @Override
    public void addPlayer(Player player) {
        playerList.add(player);
    }

    @Override
    public void removePlayer(Player player) {
        if(player == currentPlayer.player) {
            playerList.remove(currentPlayer);
            finishedPlayers.add(player);
            return;
        }
        PlayerNode temp = playerList.find(player);
        if(temp == null)
            throw new IllegalArgumentException("Player is not exist in the list.");
        playerList.remove(temp);
        finishedPlayers.add(temp.player);
    }

    @Override
    public void goNextTurn() {
        currentPlayer = getNextTurn();
    }

    @Override
    public PlayerNode getNextTurn() {
        if(!isClockwise) {
            return playerList.getNext(currentPlayer);
        }
        return playerList.getPrev(currentPlayer);
    }

    @Override
    public void reverseGameDirection() {
        isClockwise = !isClockwise;
    }

    @Override
    public List<Player> getPlayers() {
        PlayerNode temp = playerList.getFirst();
        List<Player> players = new ArrayList<>();
        for(int i = 0; i < playerList.getSize(); ++i) {
//            System.out.println(temp.player.getName());
            players.add(temp.player);
            temp = playerList.getNext(temp);
        }
        return players;
    }

    @Override
    public int getListPlayerSize() {
        return playerList.getSize();
    }

    @Override
    public Player getCurrentTurnPlayer() {
        return currentPlayer.player;
    }

    @Override
    public List<Player> getFinishedPlayers() {
        return finishedPlayers;
    }

    @Override
    public boolean isCurrentPlayerHasValidCard() {
        for(Card card : currentPlayer.player.getCards()) {
            Card topCard = game.getCardManager().getTopCard();
            if(game.getRuleManager().isValidPlay(card, topCard)) {
                return true;
            }
        }
        return false;
    }
}
