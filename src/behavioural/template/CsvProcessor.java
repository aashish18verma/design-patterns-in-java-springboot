package behavioural.template;

public class CsvProcessor extends DataProcessor{
    @Override
    protected void readData() {
        System.out.println("Reading data from CSV file...");
    }

    @Override
    protected void writeData() {
        System.out.println("Writing data to CSV file...");
    }
}
