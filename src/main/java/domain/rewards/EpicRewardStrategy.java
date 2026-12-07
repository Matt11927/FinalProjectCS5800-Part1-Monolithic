package domain.rewards;
import domain.model.Reward;

public class EpicRewardStrategy implements RewardStrategy {

    @Override
    public Reward calculateReward() {
        return new Reward(500, 250);
    }
}
