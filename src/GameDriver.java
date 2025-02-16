import engine.Game;
import engine.cards.ReverseCard;
import engine.cards.SkipCard;
import engine.cards.WildCard;
import engine.constants.CardColor;
import engine.entities.Player;
import engine.factories.CardFactory;
import engine.interfaces.managers.ICardManager;
import engine.managers.CardManager;
import engine.managers.PlayerManager;
import engine.managers.RuleManager;
import engine.utils.BasicCardGenerator;
import engine.utils.Input;
import variations.ClassicUno;

import java.io.IOException;

public class GameDriver {

    public static void main(String[] args) throws IOException {

        ClassicUno game = new ClassicUno();
        game.play();

    }
}