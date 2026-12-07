package domain.model;

public class Player {
    private String playerName;
    private int xp;
    private double gold;

    public Player( String playerName ) {
        this.playerName = playerName;
        this.xp = 0;
        this.gold = 0.0;
    }
    public void addXP( int amount ) {
        this.xp += amount;
    }
    public void addGold( double amount ) {
        this.gold += amount;
    }

    public String getPlayerName() {
        return playerName;
    }
    public int getXP() {
        return xp;
    }
    public double getGold() {
        return gold;
    }
}