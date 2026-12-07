package infrastructure;

import domain.model.Quest;
import java.util.Collection;

public interface QuestRepository {

    Collection<Quest> getAllQuests();

    void saveQuest( Quest quest );

    Quest findQuest( String questName );
}