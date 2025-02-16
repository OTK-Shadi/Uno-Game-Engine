package variations;

import engine.Game;
import engine.factories.CardFactory;
import engine.interfaces.*;
import engine.interfaces.managers.*;
import engine.managers.*;
import engine.utils.*;

public class ClassicUno extends Game {

    private ICardManager cardManager;
    private IPlayerManager playerManager;
    private IRuleManager ruleManager;
    private IStateManager stateManager;
    private ICardGenerator cardGenerator;
    private ITurnBehaviour turnBehaviour;
    private IFinishBehaviour finishBehaviour;
    private IFirstCardBehaviour firstCardBehaviour;
    private ICardFactory cardFactory;

    @Override
    public int getMinNumberOfPlayer() {
        return 2;
    }

    @Override
    public int getMaxNumberOfPlayer() {
        return 10;
    }

    @Override
    public int getDistributionCount() {
        return 3;
    }

    @Override
    public ICardManager getCardManager() {
        if (cardManager == null) {
            cardManager = new CardManager(this);
        }
        return cardManager;
    }

    @Override
    public IPlayerManager getPlayerManager() {
        if (playerManager == null) {
            playerManager = new PlayerManager(this);
        }
        return playerManager;
    }

    @Override
    public IRuleManager getRuleManager() {
        if (ruleManager == null) {
            ruleManager = new RuleManager(this);
        }
        return ruleManager;
    }

    @Override
    public IStateManager getStateManager() {
        if (stateManager == null) {
            stateManager = new StateManager(this);
        }
        return stateManager;
    }

    @Override
    public ICardGenerator getCardGenerator() {
        if (cardGenerator == null) {
            cardGenerator = new BasicCardGenerator();
        }
        return cardGenerator;
    }

    @Override
    public ITurnBehaviour getTurnBehaviour() {
        if (turnBehaviour == null) {
            turnBehaviour = new BasicTurnBehaviour();
        }
        return turnBehaviour;
    }

    @Override
    public IFinishBehaviour getGameFinishBehaviour() {
        if (finishBehaviour == null) {
            finishBehaviour = new BasicFinishBehaviour(this);
        }
        return finishBehaviour;
    }

    @Override
    public IFirstCardBehaviour getFirstCardBehaviour() {
        if (firstCardBehaviour == null) {
            firstCardBehaviour = new BasicFirstCardBehaviour(this);
        }
        return firstCardBehaviour;
    }

    @Override
    public ICardFactory getCardFactory() {
        if (cardFactory == null) {
            cardFactory = new CardFactory();
        }
        return cardFactory;
    }
}
