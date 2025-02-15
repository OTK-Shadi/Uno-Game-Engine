package engine.managers;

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

    public PlayerManager() {
        this.isClockwise = false;
        this.playerList = new PlayerList();
    }

    @Override
    public void createPlayers(int numberOfPlayers) {
//        game.getRuleManager().isValidNumber((numberOfplayers)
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
    public void removePlayer(Player player) { // validation
        if(player == currentPlayer.player) {
            playerList.remove(currentPlayer);
            return;
        }
        PlayerNode temp = playerList.find(player);
        if(temp == null)
            throw new IllegalArgumentException("Player is not exist in the list.");
        playerList.remove(temp);
    }

    @Override
    public void goNextTurn() {
        currentPlayer = playerList.getNext(currentPlayer);
    }

    @Override
    public PlayerNode getNextTurn() {
        if(isClockwise) {
            return playerList.getNext(currentPlayer);
        }
        return playerList.getPrev(currentPlayer);
    }

    @Override
    public boolean isPlayerWon(Player player) { // I need rule manager
        return false;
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
            System.out.println(temp.player.getName());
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
}
