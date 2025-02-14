package engine.entities;

public class PlayerNode {
    public Player player;
    public PlayerNode next, prev;
    PlayerNode(Player player) {
        this.player = player;
        this.next = null;
        this.prev = null;
    }
}