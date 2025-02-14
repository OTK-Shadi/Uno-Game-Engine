import engine.entities.Player;
import engine.interfaces.managers.ICardManager;
import engine.managers.CardManager;
import engine.managers.PlayerManager;
import engine.utils.BasicCardGenerator;

public class GameDriver {

    public static void main(String[] args) {
//        PlayerManager m = new PlayerManager();
//        m.createPlayers(5);
//        m.addPlayer(new Player("shadi"));
//        m.goNext();
//        m.removePlayer(m.getCurrentTurn());
//        m.goNext();
//        m.removePlayer(m.getCurrentTurn());
//        m.goNext();
//        m.removePlayer(m.getCurrentTurn());
////        m.goNext();
////        m.goNext();
////        m.goNext();
//        m.removePlayer(m.getCurrentTurn());
//        m.getPlayers();
        ICardManager a = new CardManager();
        a.generateDeck(new BasicCardGenerator());
    }
}