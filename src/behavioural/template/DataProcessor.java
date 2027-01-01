package behavioural.template;

public abstract class DataProcessor {
    public final void process() {
        readData();
        processData();
        writeData();
    }

    protected abstract void readData();
    protected void processData() {
        // Default implementation (can be overridden by subclasses)
        System.out.println("Processing data...");
    }
    protected abstract void writeData();
}
