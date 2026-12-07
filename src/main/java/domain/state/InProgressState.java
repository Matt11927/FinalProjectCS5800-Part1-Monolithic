package domain.state;

public class InProgressState implements QuestState {

    @Override
    public QuestState acceptQuest() {
        return this;
    }

    @Override
    public QuestState completeQuest() {
        return new CompletedState();
    }

    @Override
    public String getStateName() {
        return "IN_PROGRESS";
    }
}
