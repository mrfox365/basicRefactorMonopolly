package edu.sumdu.monopoly;

public class OwnedCell extends Cell {
    private boolean available = true;
    private Player owner; // Перейменовано з player

    public Player getOwner() {
        return owner;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public void playAction() {
        // Базова реалізація або абстрактна, залежить від логіки
    }
}