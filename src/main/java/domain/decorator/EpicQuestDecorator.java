package domain.decorator;
import domain.model.Quest;

public class EpicQuestDecorator extends QuestDecorator {

    public EpicQuestDecorator(Quest quest) {
        super(quest);
    }

    @Override
    public String getDescription() {

        return quest.getDescription() +
                " [EPIC QUEST BONUS]";
    }
}