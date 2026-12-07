package UnitTesting;
import domain.model.Quest;
import domain.model.Reward;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuestTest {

    @Test
    void questStartsAvailable() {
        Reward reward = new Reward(100, 50);

        Quest quest = new Quest(
                "Dragon Hunt",
                "Defeat the dragon",
                reward
        );

        assertEquals("AVAILABLE", quest.getState());
    }

    @Test
    void questCanBeAccepted() {
        Quest quest = new Quest(
                "Dragon Hunt",
                "Defeat the dragon",
                new Reward(100, 50)
        );

        quest.accept();

        assertEquals("IN_PROGRESS", quest.getState());
    }

    @Test
    void questCanBeCompleted() {

        Quest quest = new Quest(
                "Dragon Hunt",
                "Defeat the dragon",
                new Reward(100, 50)
        );

        quest.accept();

        quest.complete();

        assertEquals("COMPLETED", quest.getState());
    }

    @Test
    void availableQuestCannotBeCompleted() {

        Quest quest = new Quest(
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