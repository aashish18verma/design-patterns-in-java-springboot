package creational.factory;

public class SMSNotification implements Notification{
    @Override
    public void getNotification() {
        System.out.println("sending sms");
    }
}
