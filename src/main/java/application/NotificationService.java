package application;

import domain.notifications.NotificationManager;
import domain.notifications.QuestObserver;

public class NotificationService {

    private final NotificationManager notificationManager;

    public NotificationService(
            NotificationManager notificationManager) {

        this.notificationManager = notificationManager;
    }

    public void registerObserver(
            QuestObserver observer) {

        notificationManager.addObserver(observer);
    }

    public void sendNotification(
            String message) {

        notificationManager.notifyObservers(
                message
        );
    }
}