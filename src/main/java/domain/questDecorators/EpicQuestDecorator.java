package domain.questDecorators;

import domain.model.Quest;

public class EpicQuestDecorator extends QuestDecorator {

    public EpicQuestDecorator( Quest quest ) {
        super( quest );
    }

    @Override
    public String getQuestDetails() {
        return quest.getQuestDetails() + " [EPIC QUEST BONUS]";
    }
}