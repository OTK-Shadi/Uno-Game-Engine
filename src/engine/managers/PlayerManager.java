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
//        if(game.getRuleManager().minNumberOfPlayer > numberOfPlayers)
//            throw new IllegalArgumentException("Enter a valid number of players.");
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
            PlayerNode temp = nextTurn();
            playerList.remove(currentPlayer);
            currentPlayer = temp;
            return;
        }
        PlayerNode temp = playerList.find(player);
        if(temp == null)
            throw new IllegalArgumentException("Player is not exist in the list.");
        playerList.remove(temp);
    }

    public void goNext() {
        currentPlayer = playerList.getNext(currentPlayer);
    }

    @Override
    public PlayerNode nextTurn() {
        return playerList.getNext(currentPlayer);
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
    public Player getCurrentTurn() {
        return currentPlayer.player;
    }
}
