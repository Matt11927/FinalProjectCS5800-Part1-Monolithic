package UnitTesting;

import application.QuestService;
import domain.model.Quest;
import infrastructure.InMemoryQuestRepository;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuestServiceTest {

    @Test
    void createsBasicQuest() {

        QuestService service =
                new QuestService(
                        new InMemoryQuestRepository()
                );

        service.createBasicQuest(
                "Goblin Hunt",
                "Defeat 10 goblins"
        );

        Quest quest =
                service.getQuest(
                        "Goblin Hunt"
                );

        assertNotNull(quest);
    }

    @Test
    void acceptsQuest() {

        QuestService service =
                new QuestService(
                        new InMemoryQuestRepository()
                );

        service.createBasicQuest(
                "Goblin Hunt",
                "Defeat 10 goblins"
        );

        service.acceptQuest(
                "Goblin Hunt"
        );

        Quest quest =
                service.getQuest(
                        "Goblin Hunt"
                );

        assertEquals(
                "IN_PROGRESS",
                quest.getState()
        );
    }

    @Test
    void completesQuest() {

        QuestService service =
                new QuestService(
                        new InMemoryQuestRepository()
                );

        service.createBasicQuest(
                "Goblin Hunt",
                "Defeat 10 goblins"
        );

        service.acceptQuest(
                "Goblin Hunt"
        );

        service.completeQuest(
                "Goblin Hunt"
        );

        Quest quest =
                service.getQuest(
                        "Goblin Hunt"
                );

        assertEquals(
                "COMPLETED",
                quest.getState()
        );
    }
}