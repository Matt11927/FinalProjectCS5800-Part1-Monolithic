package domain.model;

public class Reward {

    private int xpReward;
    private double goldReward;

    public Reward( int xpReward , double goldReward ) {
        this.xpReward = xpReward;
        this.goldReward = goldReward;
    }

    public int getXPReward() { return xpReward; }

    public double getGoldReward() { return goldReward; }
}