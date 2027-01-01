package structural.bridge;

public class Main {
    public static void main(String[] args) {
        MessageSender emailSender = new EmailSender();
        Notification alertNotification = new AlertNotification(emailSender);
        alertNotification.sendNotification("This is an alert notification.");
    }
}
