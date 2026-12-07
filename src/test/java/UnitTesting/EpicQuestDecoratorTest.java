package UnitTesting;

import domain.decorator.EpicQuestDecorator;
import domain.model.Quest;
import domain.model.Reward;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EpicQuestDecoratorTest {

    @Test
    void addsEpicDescriptionToQuest() {

        Quest quest = new Quest(
                "Dragon Hunt",
                "Defeat the dragon",
                new Reward(100, 50)
        );

        EpicQuestDecorator decoratedQuest =
                new EpicQuestDecorator(quest);

        assertTrue(
                decoratedQuest.getDescription()
                        .contains("EPIC QUEST BONUS")
        );
    }
}
