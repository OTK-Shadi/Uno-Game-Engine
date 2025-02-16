package engine.utils;

import engine.Game;
import engine.cards.Card;
import engine.entities.Player;
import engine.interfaces.IFinishBehaviour;

import java.util.List;

public class BasicFinishBehaviour implements IFinishBehaviour {

    public Game game;

    public BasicFinishBehaviour(Game game) {
        this.game = game;
    }

    @Override
    public boolean isGameFinish() {
        return game.getPlayerManager().getFinishedPlayers().size() == 1;
    }

    @Override
    public void execute() {
        int winnerPoint = 0;
        List<Player> activePlayers = game.getPlayerManager().getPlayers();
        for(Player player : activePlayers) {
            for(Card card : player.getCards())
                winnerPoint += card.getScore();
        }
        Player winner = game.getPlayerManager().getFinishedPlayers().getFirst();
        winner.setScore(winnerPoint);
    }
}
