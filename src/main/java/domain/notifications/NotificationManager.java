package domain.notifications;

import java.util.ArrayList;
import java.util.List;

public class NotificationManager {

    private final List<QuestObserver> observers =
            new ArrayList<>();

    public void addObserver(
            QuestObserver observer) {

        observers.add(observer);
    }

    public void notifyObservers(
            String message) {

        for (QuestObserver observer : observers) {
            observer.update(message);
        }
    }
}
