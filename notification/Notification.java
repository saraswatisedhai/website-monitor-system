package notification;

import java.time.LocalDateTime;

public class Notification {

    private String message;
    private LocalDateTime timestamp;
    public Notification(String message) {

        this.message = message;

        this.timestamp = LocalDateTime.now();
    }

    public void generate() {

        System.out.println(
                "Notification created at "
                        + timestamp
        );
    }

    public void deliver(
            CommunicationChannel channel
    ) {

        channel.deliverMessage(message);
    }
}