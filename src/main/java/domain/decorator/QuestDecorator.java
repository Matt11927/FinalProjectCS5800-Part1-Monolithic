package domain.decorator;
import domain.model.Quest;

public abstract class QuestDecorator {

    protected Quest quest;

    public QuestDecorator(Quest quest) {
        this.quest = quest;
    }

    public abstract String getDescription();
}