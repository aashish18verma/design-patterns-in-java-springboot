package creational.abstractFactory;

public class AWSFactory implements CloudFactory {
    @Override
    public Storage storage() {
        return () -> System.out.println("Uploading to S3");
    }

    @Override
    public Messaging messaging() {
        return () -> System.out.println("Publishing to SNS");
    }
}
