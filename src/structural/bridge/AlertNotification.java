package structural.bridge;

public class AlertNotification extends Notification{
    public AlertNotification(MessageSender messageSender) {
        super(messageSender);
    }
    // This is the refined abstraction in the Bridge pattern
    @Override
    public void sendNotification(String message) {
        messageSender.sendMessage("Alert: " + message);
    }

}
