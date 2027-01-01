package creational.abstractFactory;

public interface CloudFactory {
    Storage storage();
    Messaging messaging();
}
