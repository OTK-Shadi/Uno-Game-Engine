package engine.interfaces;

import engine.Game;
import engine.entities.Player;

public interface ITurnBehaviour {
    public void execute(Game game, Player currentPlayer);
}
