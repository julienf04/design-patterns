package observer;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class User implements Observer {

    private final String name;
    private final Set<NotificationType> notificationPreferences;
    private final List<Notification> receivedNotifications;

    public User(String name) {
        this.name = Objects.requireNonNull(name);
        this.notificationPreferences = EnumSet.noneOf(NotificationType.class);
        this.receivedNotifications = new ArrayList<>();
    }

    public void SubscribeTo(NotificationType type) {
        notificationPreferences.add(Objects.requireNonNull(type));
    }

    public void UnsubscribeFrom(NotificationType type) {
        notificationPreferences.remove(Objects.requireNonNull(type));
    }

    @Override
    public void Update(Notification notification) {
        Objects.requireNonNull(notification);

        if (notificationPreferences.contains(notification.GetType())) {
            ReceiveNotification(notification);
        }
    }

    public List<Notification> GetReceivedNotifications() {
        return List.copyOf(receivedNotifications);
    }

    private void ReceiveNotification(Notification notification) {
        receivedNotifications.add(notification);

        // Mock the notification delivery.
        System.out.printf(
            "%s received: %s - %s%n",
            name,
            notification.GetTitle(),
            notification.GetMessage()
        );
    }
}