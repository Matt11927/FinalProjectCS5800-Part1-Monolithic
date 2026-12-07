package domain.factories;

import domain.model.Quest;
import domain.model.Reward;

public class QuestFactory {

    private QuestFactory() {
    }

    public static Quest createBasicQuest(
            String questName,
            String description) {

        Reward reward = new Reward(100, 50);

        return new Quest(
                questName,
                description,
                reward
        );
    }

    public static Quest createEpicQuest(
            String questName,
            String description) {

        Reward reward = new Reward(500, 250);

        return new Quest(
                questName,
                description,
                reward
        );
    }
}
