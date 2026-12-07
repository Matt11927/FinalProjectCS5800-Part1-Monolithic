package UnitTesting;

import domain.questFactories.QuestFactory;
import domain.model.Quest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class QuestFactoryTest {

    @Test
    void createsBasicQuest() {

        Quest quest = QuestFactory.createBasicQuest( "Goblin Hunt", "Defeat 10 goblins" );

        assertEquals( "Goblin Hunt", quest.getQuestName() );

        assertEquals( 100, quest.getQuestReward().getXPReward() );
    }

    @Test
    void createsEpicQuest() {

        Quest quest = QuestFactory.createEpicQuest( "Dragon King", "Defeat the dragon king" );

        assertEquals( 500, quest.getQuestReward().getXPReward() );
    }

}
