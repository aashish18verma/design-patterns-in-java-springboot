package behavioural.template;
//When multiple algorithms follow the same overall workflow but differ in specific steps.
// Use this pattern to define the skeleton of the algorithm in a base class and allow subclasses to implement the specific steps.
public class Main {
    public static void main(String[] args) {
        DataProcessor csvProcessor = new CsvProcessor();
        csvProcessor.processData();
    }
}
