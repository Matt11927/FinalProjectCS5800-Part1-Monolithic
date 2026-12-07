package domain.commands;

import domain.model.Quest;

public class AcceptQuestCommand implements Command {

    private final Quest quest;

    public AcceptQuestCommand(Quest quest) {
        this.quest = quest;
    }

    @Override
    public void execute() {
        quest.accept();
    }
}