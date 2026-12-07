package application;

import domain.questCommands.*;
import domain.questFactories.QuestFactory;
import domain.model.Quest;
import infrastructure.QuestRepository;

public class QuestService {

    private final QuestRepository questRepository;

    public QuestService( QuestRepository questRepository ) {
        this.questRepository = questRepository;
    }

    public void createBasicQuest( String questName, String questDetails ) {
        saveQuest( QuestFactory.createBasicQuest( questName, questDetails ) );
    }

    public void createEpicQuest( String questName, String questDetails) {
        saveQuest( QuestFactory.createEpicQuest( questName, questDetails ) );
    }

    private void saveQuest( Quest quest ) {
        questRepository.saveQuest( quest );
    }

    private Quest findQuest( String questName ) {
        Quest quest = questRepository.findQuest( questName );

        if( quest == null ){
            throw new IllegalArgumentException( "Quest not Found" );
        }else
            return quest;
    }

    public Quest getQuest( String questName ) { return findQuest( questName ); }

    public void acceptQuest( String questName ) {
        new AcceptQuestCommand( findQuest( questName ) ).execute();
    }

    public void completeQuest( String questName ) {
        new CompleteQuestCommand( findQuest( questName ) ).execute();
    }

}