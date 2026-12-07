package domain.commands;

import domain.model.Quest;

public class CompleteQuestCommand implements Command {

    private final Quest quest;

    public CompleteQuestCommand(Quest quest) {
        this.quest = quest;
    }

    @Override
    public void execute() {
        quest.complete();
    }
}
