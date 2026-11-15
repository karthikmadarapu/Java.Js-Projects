public interface NotificationSender {

    void send(String recipient, String message);

    default boolean  isValidRecipient(String recipient){

        return recipient !=null && !recipient.isBlank();

    }
}
