package creational.abstractFactory;

public class AbstractMain {
    public static void main(String[] args) {
        CloudFactory cloud = new AWSFactory();
        Storage store = cloud.storage();
        Messaging msg = cloud.messaging();
        System.out.println("Using AWS Factory:");
        store.upload();
        msg.publish();
    }


}
