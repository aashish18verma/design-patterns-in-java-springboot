package structural.bridge;

// This is the abstraction in the Bridge pattern
public abstract class Notification {
    protected MessageSender messageSender;

    public Notification(MessageSender messageSender) {
        this.messageSender = messageSender;
    }

    public abstract void sendNotification(String message);
}
