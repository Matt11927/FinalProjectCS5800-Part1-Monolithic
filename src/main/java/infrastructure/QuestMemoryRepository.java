package infrastructure;

import domain.model.Quest;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class QuestMemoryRepository implements QuestRepository {

    private final Map<String, Quest> quests = new HashMap<>();

    @Override
    public Collection<Quest> getAllQuests() {
        return quests.values();
    }

    @Override
    public void saveQuest( Quest quest ) {
        quests.put( quest.getQuestName(), quest );
    }

    @Override
    public Quest findQuest( String questName ) {
        return quests.get( questName );
    }
}
