public abstract class AbstractNotificationSender implements NotificationSender {

    protected final String sender;  // this is an object property ??? / field


    // Constructor
    public AbstractNotificationSender(String senderName) {
        this.sender = senderName;
    }

    protected void logAttempt(String channel, String recipient){
        System.out.println("Sending notification to " + recipient + " via " + channel);
    }

    public String getSender(){
        return sender;
    }


}
