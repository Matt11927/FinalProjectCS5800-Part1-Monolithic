package domain.state;

public class CompletedState implements QuestState {

    @Override
    public QuestState acceptQuest() {
        return this;
    }

    @Override
    public QuestState completeQuest() {
        return this;
    }

    @Override
    public String getStateName() {
        return "COMPLETED";
    }
}
