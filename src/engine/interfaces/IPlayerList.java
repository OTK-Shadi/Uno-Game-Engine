package engine.interfaces;

import engine.entities.Player;
import engine.entities.PlayerNode;

public interface IPlayerList {
    public boolean isEmpty();
    public void add(Player player);
    public void remove(PlayerNode playerNode);
    public PlayerNode getNext(PlayerNode playerNode);
    public PlayerNode getPrev(PlayerNode playerNode);
    public PlayerNode getFirst();
    public PlayerNode getLast();
    public PlayerNode find(Player player);
    public int getSize();
}
