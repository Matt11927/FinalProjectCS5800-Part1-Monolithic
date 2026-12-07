package AcceptanceTesting;

import domain.model.Quest;
import domain.model.Reward;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AC4RejectCompletionTest {

    @Test
    void cannotCompleteAvailableQuest() {

        Quest quest =
                new Quest(
                        "Dragon Hunt",
                        "Defeat the dragon",
                        new Reward(100, 50)
                );

        assertThrows(
                IllegalStateException.class,
                quest::complete
        );
    }
}