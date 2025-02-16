package engine.interfaces.managers;

import engine.entities.Player;
import engine.entities.PlayerNode;

import java.util.List;

public interface IPlayerManager {
    public void createPlayers(int numberOfPlayers);
    public void addPlayer(Player player);
    public void removePlayer(Player player);
    public PlayerNode getNextTurn();
    public void goNextTurn();
    public void reverseGameDirection();
    public List<Player> getPlayers();
    int getListPlayerSize();
    public Player getCurrentTurnPlayer();
    public List<Player> getFinishedPlayers();
    public boolean isCurrentPlayerHasValidCard();
}
