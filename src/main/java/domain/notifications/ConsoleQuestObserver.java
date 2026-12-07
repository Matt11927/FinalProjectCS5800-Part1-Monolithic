package domain.notifications;

public class ConsoleQuestObserver implements QuestObserver {

    private String latestNotification;

    @Override
    public void update( String message ) {
        latestNotification = message;

        System.out.println( "Notification: " + message );
    }

    public String getLatestNotification() { return latestNotification; }
}