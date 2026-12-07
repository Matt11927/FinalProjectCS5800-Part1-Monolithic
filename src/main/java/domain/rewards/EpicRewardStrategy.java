package domain.rewards;

import domain.model.Reward;

public class EpicRewardStrategy implements RewardStrategy {

    @Override
    public Reward calculateReward() {
        int rewardXp = 500;
        double rewardGold = 250;

        return new Reward( rewardXp , rewardGold );
    }
}
