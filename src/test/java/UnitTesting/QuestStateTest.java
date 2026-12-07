package UnitTesting;
import domain.state.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class QuestStateTest {

    @Test
    void availableQuestCanBeAccepted() {

        QuestState state = new AvailableState();

        QuestState newState = state.acceptQuest();

        assertTrue( newState instanceof InProgressState );
    }

    @Test
    void inProgressQuestCanBeCompleted() {

        QuestState state = new InProgressState();

        QuestState newState = state.completeQuest();

        assertTrue( newState instanceof CompletedState );
    }

    @Test
    void completedQuestRemainsCompleted() {

        QuestState state = new CompletedState();

        QuestState newState = state.completeQuest();

        assertTrue( newState instanceof CompletedState );
    }
}
