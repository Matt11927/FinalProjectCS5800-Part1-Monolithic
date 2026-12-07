package infrastructure;

import domain.model.Quest;

public interface QuestRepository {

    void saveQuest( Quest quest );

    Quest findQuest( String questName );
}