package AcceptanceTesting;

import domain.model.Reward;
import domain.rewards.BasicRewardStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AC3RewardAwardTest {

    @Test
    void rewardContainsXpAndGold() {

        Reward reward =
                new BasicRewardStrategy()
                        .calculateReward();

        assertTrue(
                reward.getXPReward() > 0
        );

        assertTrue(
                reward.getGoldReward() > 0
        );
    }
}