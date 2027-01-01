package creational.abstractFactory;

public class AzureFactory implements CloudFactory {
    @Override
    public Storage storage() {
        return () -> System.out.println("Uploading to Azure Blob Storage");
    }

    @Override
    public Messaging messaging() {
        return () -> System.out.println("Publishing to Azure Service Bus");
    }
}
