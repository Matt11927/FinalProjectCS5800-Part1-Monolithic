package UnitTesting;

import domain.commands.AcceptQuestCommand;
import domain.commands.CompleteQuestCommand;
import domain.model.Quest;
import domain.model.Reward;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CommandTest {

    @Test
    void acceptQuestCommandUpdatesState() {

        Quest quest = new Quest(
                "Goblin Hunt",
                "Defeat 10 goblins",
                new Reward(100, 50)
        );

        AcceptQuestCommand command =
                new AcceptQuestCommand(quest);

        command.execute();

        assertEquals(
                "IN_PROGRESS",
                quest.getState()
        );
    }

    @Test
    void completeQuestCommandUpdatesState() {

        Quest quest = new Quest(
                "Dragon Hunt",
                "Defeat the dragon",
                new Reward(200, 100)
        );

        new AcceptQuestCommand(quest).execute();

        CompleteQuestCommand command =
                new CompleteQuestCommand(quest);

        command.execute();

        assertEquals(
                "COMPLETED",
                quest.getState()
        );
    }
}