package observer;

import java.util.Objects;

public final class Notification {

    private final NotificationType type;
    private final String title;
    private final String message;

    public Notification(NotificationType type, String title, String message) {
        this.type = Objects.requireNonNull(type);
        this.title = Objects.requireNonNull(title);
        this.message = Objects.requireNonNull(message);
    }

    public NotificationType GetType() {
        return type;
    }

    public String GetTitle() {
        return title;
    }

    public String GetMessage() {
        return message;
    }
}