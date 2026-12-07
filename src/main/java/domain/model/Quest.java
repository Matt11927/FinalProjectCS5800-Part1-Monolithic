package domain.model;

import domain.state.*;

public class Quest {

    private String questName;
    private String questDetails;
    private Reward questReward;
    private QuestState state;

    public Quest( String questName, String questDetails, Reward questReward ) {
        this.questName = questName;
        this.questDetails = questDetails;
        this.questReward = questReward;
        this.state = new AvailableState();
    }

    public void accept() {
        state = state.acceptQuest();
    }

    public void complete() {
        state = state.completeQuest();
    }

    public String getQuestName() { return questName; }

    public String getQuestDetails() { return questDetails; }

    public Reward getQuestReward() { return questReward; }

    public String getState() { return state.getStateName(); }

}