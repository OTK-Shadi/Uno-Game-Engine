package engine;

import engine.interfaces.ICardGenerator;
import engine.interfaces.managers.ICardManager;
import engine.interfaces.managers.IPlayerManager;
import engine.interfaces.managers.IRuleManager;

public abstract class Game {
    private ICardManager cardManager;
    private IPlayerManager playerManager;
    private IRuleManager ruleManager;

    public Game() {
        initiateManagers();
    }

    public void play() {
        prepareGame();
        while(isGameFinished()) {
            // printCurrentState
            // gameManager.handleTurn
        }
        // show the winner
    }

    public void initiateManagers() {
        cardManager = getCardManager();
        playerManager = getPlayerManager();
        ruleManager = getRuleManager();
    }

    public void prepareGame() {
        // ask for players
        // create players
        // generate cards [get card generator]
        // distribute cards
        // set finish type
        // put the first card on the discard pile
    }

    public boolean isGameFinished() {
        return getRuleManager().isRoundFinished();
    }

    public boolean isValidPlayers(int numberOfPlayers) {
        return numberOfPlayers >= getMinNumberOfPlayer() && numberOfPlayers <= getMaxNumberOfPlayer();
    }

    public abstract int getMinNumberOfPlayer();

    public abstract int getMaxNumberOfPlayer();

    public abstract ICardManager getCardManager();

    public abstract IPlayerManager getPlayerManager();

    public abstract IRuleManager getRuleManager();

    public abstract ICardGenerator getCardGenerator();

    public abstract int getDistributionCount();

//    public abstract getGameFinishType();
    // public abstract getFirstCardBehaviour();
}
