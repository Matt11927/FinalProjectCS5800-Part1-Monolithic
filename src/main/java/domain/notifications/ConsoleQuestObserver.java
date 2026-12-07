package domain.notifications;

public class ConsoleQuestObserver
        implements QuestObserver {

    private String lastMessage;

    @Override
    public void update(String message) {
        lastMessage = message;

        System.out.println(
                "Notification: " + message
        );
    }

    public String getLastMessage() {
        return lastMessage;
    }
}