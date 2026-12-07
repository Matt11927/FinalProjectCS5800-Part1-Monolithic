package domain.questFactories;

import domain.model.*;

public class QuestFactory {

    private QuestFactory() {
    }

    public static Quest createBasicQuest( String questName, String questDetails ) {
        int questXp = 100;
        int questGold = 50;

        Reward questReward = new Reward( questXp , questGold );
        return new Quest( questName, questDetails, questReward );
    }

    public static Quest createEpicQuest( String questName, String questDetails ) {
        int questXp = 500;
        int questGold = 250;

        Reward questReward = new Reward( questXp , questGold );
        return new Quest( questName, questDetails, questReward );
    }
}
