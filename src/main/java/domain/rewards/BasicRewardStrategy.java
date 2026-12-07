package domain.rewards;

import domain.model.Reward;

public class BasicRewardStrategy implements RewardStrategy {

    @Override
    public Reward calculateReward() {
        int rewardXp = 100;
        double rewardGold = 50;

        return new Reward( rewardXp , rewardGold );
    }
}
