package notification;

public class Mail extends CommunicationChannel {

    private String email;

    public Mail(String email) {

        this.email = email;
    }

    public void sendEmail(String message) {

        System.out.println(
                "Email sent to "
                        + email
                        + ": "
                        + message
        );
    }

    @Override
    public void deliverMessage(String message) {

        sendEmail(message);
    }
}