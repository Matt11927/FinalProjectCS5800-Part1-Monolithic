package UnitTesting;

import domain.model.Reward;
import domain.rewards.BasicRewardStrategy;
import domain.rewards.EpicRewardStrategy;
import domain.rewards.RewardStrategy;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RewardStrategyTest {

    @Test
    void basicRewardStrategyReturnsExpectedReward() {

        RewardStrategy strategy = new BasicRewardStrategy();

        Reward reward = strategy.calculateReward();

        assertEquals(100, reward.getXPReward());
        assertEquals(50, reward.getGoldReward());
    }

    @Test
    void epicRewardStrategyReturnsExpectedReward() {

        RewardStrategy strategy = new EpicRewardStrategy();

        Reward reward = strategy.calculateReward();

        assertEquals(500, reward.getXPReward());
        assertEquals(250, reward.getGoldReward());
    }

    @Test
    void epicRewardIsGreaterThanBasicReward() {

        Reward basicReward =
                new BasicRewardStrategy().calculateReward();

        Reward epicReward =
                new EpicRewardStrategy().calculateReward();

        assertTrue(
                epicReward.getXPReward() >
                        basicReward.getXPReward()
        );

        assertTrue(
                epicReward.getGoldReward() >
                        basicReward.getGoldReward()
        );
    }
}
