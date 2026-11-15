public class EmailNotificationSender extends AbstractNotificationSender {

    public EmailNotificationSender(String senderName) {
        super(senderName);
    }

    @Override
    public void send(String recipient, String message) {
        if (!isValidRecipient(recipient) || !recipient.contains("@")) {
            throw new IllegalArgumentException("Invalid email address: " + recipient);
        }

        logAttempt("EMAIL", recipient);
        System.out.println("[EMAIL from " + getSender() + "] To: " + recipient + " | Body: " + message);
    }
}