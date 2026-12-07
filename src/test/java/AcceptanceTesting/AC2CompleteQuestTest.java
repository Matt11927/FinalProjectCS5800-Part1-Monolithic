package AcceptanceTesting;

import application.QuestService;
import domain.model.Quest;
import infrastructure.InMemoryQuestRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AC2CompleteQuestTest {

    @Test
    void playerCanCompleteQuest() {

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