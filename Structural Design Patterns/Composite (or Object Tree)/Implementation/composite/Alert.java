package composite;

import java.time.LocalDateTime;

public class Alert {
    String message;
    LocalDateTime time;

    public Alert(String message) {
        this.message = message;
    }

    public String GetMessage() {
        return message;
    }

    public LocalDateTime GetTime() {
        return time;
    }

    public void SetMessage(String message) {
        this.message = message;
    }
}
