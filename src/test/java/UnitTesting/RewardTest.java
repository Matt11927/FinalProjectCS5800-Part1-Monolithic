package UnitTesting;
import domain.model.Reward;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RewardTest {

    @Test
    void rewardStoresValuesCorrectly() {
        Reward reward = new Reward( 100 , 25.0 );

        assertEquals( 100 , reward.getXPReward() );
        assertEquals( 25.0 , reward.getGoldReward() );
    }
}