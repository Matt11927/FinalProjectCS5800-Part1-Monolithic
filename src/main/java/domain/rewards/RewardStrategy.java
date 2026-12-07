package domain.rewards;

import domain.model.Reward;

public interface RewardStrategy {

    Reward calculateReward();
}