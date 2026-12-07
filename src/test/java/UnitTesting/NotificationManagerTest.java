package UnitTesting;

import domain.notifications.ConsoleQuestObserver;
import domain.notifications.NotificationManager;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NotificationManagerTest {

    @Test
    void observerReceivesNotification() {

        NotificationManager manager =
                new NotificationManager();

        ConsoleQuestObserver observer =
                new ConsoleQuestObserver();

        manager.addObserver(observer);

        manager.notifyObservers(
                "Quest Accepted"
        );

        assertEquals(
                "Quest Accepted",
                observer.getLastMessage()
        );
    }
}