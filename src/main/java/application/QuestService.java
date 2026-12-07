package application;

import domain.commands.AcceptQuestCommand;
import domain.commands.CompleteQuestCommand;
import domain.factories.QuestFactory;
import domain.model.Quest;
import infrastructure.QuestRepository;

public class QuestService {

    private final QuestRepository questRepository;

    public QuestService(
            QuestRepository questRepository) {

        this.questRepository = questRepository;
    }

    public void createBasicQuest(
            String questName,
            String description) {

        Quest quest =
                QuestFactory.createBasicQuest(
                        questName,
                        description
                );

        questRepository.saveQuest(quest);
    }

    public void createEpicQuest(
            String questName,
            String description) {

        Quest quest =
                QuestFactory.createEpicQuest(
                        questName,
                        description
                );

        questRepository.saveQuest(quest);
    }

    public Quest getQuest(String questName) {

        return questRepository.findQuest(
                questName
        );
    }

    public void acceptQuest(String questName) {

        Quest quest =
                questRepository.findQuest(
                        questName
                );

        new AcceptQuestCommand(quest)
                .execute();
    }

    public void completeQuest(
            String questName) {

        Quest quest =
                questRepository.findQuest(
                        questName
                );

        new CompleteQuestCommand(quest)
                .execute();
    }
}