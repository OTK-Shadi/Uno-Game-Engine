package engine.entities;

import engine.interfaces.IPlayerList;

public class PlayerList implements IPlayerList {
    private PlayerNode firstPlayer;
    private PlayerNode lastPlayer;
    private int size;

    public PlayerList() {
        this.firstPlayer = null;
        this.lastPlayer = null;
        this.size = 0;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void add(Player player) {
        PlayerNode playerNode = new PlayerNode(player);
        if(isEmpty()) {
            lastPlayer = firstPlayer = playerNode;
            firstPlayer.next = firstPlayer;
            firstPlayer.prev = lastPlayer;
        } else {
            lastPlayer.next = playerNode;
            playerNode.prev = lastPlayer;
            lastPlayer = playerNode;
            lastPlayer.next = firstPlayer;
            firstPlayer.prev = lastPlayer;
        }
        ++size;
    }

    @Override
    public void remove(PlayerNode playerNode) {
        if(playerNode == lastPlayer) {
            lastPlayer = lastPlayer.prev;
        } else if(playerNode == firstPlayer) {
            firstPlayer = firstPlayer.next;
        }
        playerNode.prev.next = playerNode.next;
        playerNode.next.prev = playerNode.prev;
        --size;
    }

    @Override
    public PlayerNode find(Player player) {
        PlayerNode temp = firstPlayer;
        for(int i = 0; i < size; ++i) {
            if(temp.player == player)
                return temp;
        }
        return null;
    }

    @Override
    public PlayerNode getNext(PlayerNode playerNode) {
        return playerNode.next;
    }

    @Override
    public PlayerNode getPrev(PlayerNode playerNode) {
        return playerNode.prev;
    }

    @Override
    public PlayerNode getFirst() {
        return firstPlayer;
    }

    @Override
    public PlayerNode getLast() {
        return lastPlayer;
    }

    @Override
    public int getSize() {
        return size;
    }

}
