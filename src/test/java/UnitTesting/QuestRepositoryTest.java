package UnitTesting;

import domain.model.Quest;
import domain.model.Reward;
import infrastructure.InMemoryQuestRepository;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuestRepositoryTest {

    @Test
    void saveAndFindQuest() {

        InMemoryQuestRepository repository =
                new InMemoryQuestRepository();

        Quest quest = new Quest(
                "Dragon Hunt",
                "Defeat the dragon",
                new Reward(100, 50)
        );

        repository.saveQuest(quest);

        Quest foundQuest =
                repository.findQuest("Dragon Hunt");

        assertNotNull(foundQuest);

        assertEquals(
                "Dragon Hunt",
                foundQuest.getQuestName()
        );
    }
}
