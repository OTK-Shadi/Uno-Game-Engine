package engine;

import engine.interfaces.*;
import engine.interfaces.managers.ICardManager;
import engine.interfaces.managers.IPlayerManager;
import engine.interfaces.managers.IRuleManager;
import engine.interfaces.managers.IStateManager;
import engine.utils.Input;

import java.io.IOException;

public abstract class Game {
    private ICardManager cardManager;
    private IPlayerManager playerManager;
    private IRuleManager ruleManager;
    private IStateManager stateManager;
    private Input input;

    public Game() {
        initiateManagers();
        input = new Input(this);
    }

    public void play() throws IOException {
        prepareGame();
        while(!getStateManager().isGameOver()) {
            System.out.println("\n\n\n");
            getStateManager().printPlayerState(getPlayerManager().getCurrentTurnPlayer());
            getRuleManager().handlePlayerTurn(getPlayerManager().getCurrentTurnPlayer(), getTurnBehaviour());
            getPlayerManager().goNextTurn();
        }
        getRuleManager().handleGameFinished(getGameFinishBehaviour());
        System.out.println("\n\n\n");
        getStateManager().showResults();
    }

    public void initiateManagers() {
        cardManager = getCardManager();
        playerManager = getPlayerManager();
        ruleManager = getRuleManager();
        stateManager = getStateManager();
    }

    public void prepareGame() throws IOException {
        getCardManager().generateDeck(getCardGenerator());
        int numberOfPlayers = input.takeNumberOfPlayers();
        getPlayerManager().createPlayers(numberOfPlayers);
        getCardManager().distributeCards();
        getRuleManager().firstDiscardCardBehaviour(getFirstCardBehaviour());
    }

    public boolean isValidPlayers(int numberOfPlayers) {
        return numberOfPlayers >= getMinNumberOfPlayer() && numberOfPlayers <= getMaxNumberOfPlayer();
    }

    public Input getInput() {
        return input;
    }

    public abstract int getMinNumberOfPlayer();

    public abstract int getMaxNumberOfPlayer();

    public abstract ICardManager getCardManager();

    public abstract IPlayerManager getPlayerManager();

    public abstract IRuleManager getRuleManager();

    public abstract ICardGenerator getCardGenerator();

    public abstract IStateManager getStateManager();

    public abstract int getDistributionCount();

    public abstract ITurnBehaviour getTurnBehaviour();

    public abstract IFinishBehaviour getGameFinishBehaviour();

    public abstract IFirstCardBehaviour getFirstCardBehaviour();

    public abstract ICardFactory getCardFactory();

}
