package engine.actions;

import engine.Game;
import engine.entities.Player;
import engine.interfaces.IActionBehaviour;
import engine.interfaces.managers.IPlayerManager;

public class DrawTwoAction implements IActionBehaviour {
    private static final DrawTwoAction INSTANCE = new DrawTwoAction();

    private DrawTwoAction() {}

    public static DrawTwoAction getInstance() {
        return INSTANCE;
    }

    @Override
    public void execute(Game game) {
        Player nextPlayer = game.getPlayerManager().getNextTurn().player;
        Player currentPlayer = game.getPlayerManager().getCurrentTurnPlayer();
        nextPlayer.setCardsToDraw(currentPlayer.getCardsToDraw() + 2);
        currentPlayer.setCardsToDraw(0);
    }
}
