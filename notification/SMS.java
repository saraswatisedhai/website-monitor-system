package notification;

public class SMS extends CommunicationChannel {

    private String phone;

    public SMS(String phone) {

        this.phone = phone;
    }

    public void sendSMS(String message) {

        System.out.println(
                "SMS sent to "
                        + phone
                        + ": "
                        + message
        );
    }

    @Override
    public void deliverMessage(String message) {

        sendSMS(message);
    }
}