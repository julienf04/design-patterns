package observer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NotificationCenter {

    private final List<Observer> observers;

    public NotificationCenter() {
        this.observers = new ArrayList<>();
    }

    public void Subscribe(Observer observer) {
        Objects.requireNonNull(observer);

        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void Unsubscribe(Observer observer) {
        observers.remove(Objects.requireNonNull(observer));
    }

    public void Publish(Notification notification) {
        Objects.requireNonNull(notification);

        NotifyObservers(notification);
    }

    private void NotifyObservers(Notification notification) {
        // Iterate over a snapshot in case an observer changes
        // the subscription list while being notified.
        for (Observer observer : List.copyOf(observers)) {
            observer.Update(notification);
        }
    }
}