package domain.rewards;
import domain.model.Reward;

public class BasicRewardStrategy implements RewardStrategy {

    @Override
    public Reward calculateReward() {
        return new Reward(100, 50);
    }
}
