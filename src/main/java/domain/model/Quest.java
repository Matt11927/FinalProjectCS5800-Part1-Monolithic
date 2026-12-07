package domain.model;
import domain.state.AvailableState;
import domain.state.QuestState;

public class Quest {

    private String questName;
    private String description;
    private Reward reward;
    private QuestState state;

    public Quest(String questName,
                 String description,
                 Reward reward) {

        this.questName = questName;
        this.description = description;
        this.reward = reward;
        this.state = new AvailableState();
    }

    public void accept() {
        state = state.acceptQuest();
    }

    public void complete() {
        state = state.completeQuest();
    }

    public String getQuestName() {
        return questName;
    }

    public String getDescription() {
        return description;
    }

    public Reward getReward() {
        return reward;
    }

    public String getState() {
        return state.getStateName();
    }
}