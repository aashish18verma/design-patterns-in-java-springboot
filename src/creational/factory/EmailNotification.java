package creational.factory;

public class EmailNotification implements Notification{
    @Override
    public void getNotification() {
        System.out.println("sending email");
    }
}
