package engine.interfaces.managers;

import engine.entities.Player;

public interface IStateManager {
    public void printPlayerState(Player player);
    public void showResults();
    public boolean isGameOver();
}
