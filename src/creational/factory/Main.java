package creational.factory;

public class Main {
    public static void main(String[] args) {
        Notification sms =  Factory.createNotification("sms");
        sms.getNotification();
    }
}
