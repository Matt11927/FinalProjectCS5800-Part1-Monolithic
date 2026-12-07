package domain.model;

public class Quest {
    private String questName;
    private String description;
    private Reward reward;
    private String state;

    public Quest( String questName , String description , Reward reward ) {
        this.questName = questName;
        this.description = description;
        this.reward = reward;
        this.state = "AVAILABLE";
    }

    public void accept() {
        state = "IN_PROGRESS";
    }

    public void complete() {
        state = "COMPLETED";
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
        return state;
    }
}