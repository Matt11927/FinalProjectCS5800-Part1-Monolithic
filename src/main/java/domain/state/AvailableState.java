package domain.state;

public class AvailableState implements QuestState {

    @Override
    public QuestState acceptQuest() {
        return new InProgressState();
    }

    @Override
    public QuestState completeQuest() {
        throw new IllegalStateException(
                "Quest must be accepted before completion."
        );
    }

    @Override
    public String getStateName() {
        return "AVAILABLE";
    }
}
