package domain.model;

public class Player {

    private String playerName;
    private int playerXp;
    private double playerGold;

    public Player( String playerName ) {
        this.playerName = playerName;
        this.playerXp = 0;
        this.playerGold = 0.0;
    }

    public void addXP( int amount ) {
        this.playerXp += amount;
    }

    public void addGold( double amount ) {
        this.playerGold += amount;
    }

    public String getPlayerName() { return playerName; }

    public int getXP() { return playerXp; }

    public double getGold() { return playerGold; }

}