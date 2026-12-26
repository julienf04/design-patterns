package observer;

public class App {

    public static void main(String[] args) {

        // Create the notification center.
        NotificationCenter notificationCenter = new NotificationCenter();

        // Create users.
        User userA = new User("User A");
        User userB = new User("User B");

        // Configure User A's preferences.
        userA.SubscribeTo(NotificationType.NEW_MESSAGE);
        userA.SubscribeTo(NotificationType.PROMOTION);

        // Configure User B's preferences.
        userB.SubscribeTo(NotificationType.PRODUCT_UPDATE);

        // Register both users as observers.
        notificationCenter.Subscribe(userA);
        notificationCenter.Subscribe(userB);

        // Publish a promotion.
        notificationCenter.Publish(new Notification(
            NotificationType.PROMOTION,
            "Summer Sale",
            "Get 30% off selected products!"
        ));

        // Publish a product update.
        notificationCenter.Publish(new Notification(
            NotificationType.PRODUCT_UPDATE,
            "Product Updated",
            "A product you're interested in has been updated."
        ));

        // User B changes their preferences.
        userB.SubscribeTo(NotificationType.NEW_MESSAGE);

        // Publish a new message notification.
        notificationCenter.Publish(new Notification(
            NotificationType.NEW_MESSAGE,
            "New Message",
            "You have received a new message."
        ));

        // User A decides to stop receiving promotions.
        userA.UnsubscribeFrom(NotificationType.PROMOTION);

        // Publish another promotion.
        notificationCenter.Publish(new Notification(
            NotificationType.PROMOTION,
            "Winter Sale",
            "Get 50% off selected products!"
        ));

        // User B decides to stop receiving all notifications.
        notificationCenter.Unsubscribe(userB);

        // This notification will only reach User A.
        notificationCenter.Publish(new Notification(
            NotificationType.NEW_MESSAGE,
            "New Message",
            "You have received another message."
        ));
    }
}