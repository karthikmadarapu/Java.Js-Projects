public class  SmsNotificationSender extends AbstractNotificationSender {

    public SmsNotificationSender(String senderName) {
        super(senderName);
    }

    @Override
    public void send(String recipient, String message) {
        if (!isValidRecipient(recipient) || recipient.length() < 10) {
            throw new IllegalArgumentException("Invalid email address: " + recipient);
        }

        logAttempt("SMS", recipient);
        System.out.println("[SMS from " + getSender() + "] To: " + recipient + " | Body: " + message);
    }
}