package UnitTesting;

import application.NotificationService;
import domain.notifications.ConsoleQuestObserver;
import domain.notifications.NotificationManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NotificationServiceTest {

    @Test
    void sendsNotificationToObserver() {

        NotificationManager manager =
                new NotificationManager();

        NotificationService service =
                new NotificationService(manager);

        ConsoleQuestObserver observer =
                new ConsoleQuestObserver();

        service.registerObserver(observer);

        service.sendNotification(
                "Quest Accepted"
        );

        assertEquals(
                "Quest Accepted",
                observer.getLastMessage()
        );
    }

}
