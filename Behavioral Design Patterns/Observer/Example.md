### Example description:

We're developing an application that can send notifications to its users when certain events happen.

We have the following notification types:

- New Message: Notify users when they receive a new message.

- Product Update: Notify users when there is an update related to a product they're interested in.

- Promotion: Notify users about promotions and special offers.


Users can decide which types of notifications they want to receive. They can subscribe to a notification type or unsubscribe from it whenever they want.

For example:
- User A wants to receive notifications about new messages and promotions, but not product updates.
- User B wants to receive notifications about product updates only.

The application must be able to publish notifications without
knowing which users are interested in them.

If we implement this by making the application communicate directly with every user, we would create unnecessary dependencies. Every time we add a new user or change the notification system, we might need to modify several parts of the application.

A way to solve this is by using the Observer pattern.

We centralize the publication of notifications in a NotificationCenter class. Users implement an Observer interface and subscribe to the NotificationCenter.

Whenever a notification is published, the NotificationCenter notifies all its registered observers.

Each User checks whether they have subscribed to the notification type. If they have, they receive the notification. Otherwise, they simply ignore it.

This way, the NotificationCenter doesn't need to know anything about the users' preferences or how notifications are actually received.