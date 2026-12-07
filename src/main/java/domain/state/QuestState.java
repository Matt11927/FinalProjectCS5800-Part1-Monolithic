package domain.state;

public interface QuestState {

    QuestState acceptQuest();

    QuestState completeQuest();

    String getStateName();
}
