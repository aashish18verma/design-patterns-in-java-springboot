package structural.decorator;

public class Main {
    public static void main(String[] args) {
        Coffee coffee = new MilkDecorator(new BasicCoffee());
        System.out.println("Cost of milk coffee: $" + coffee.cost());
    }
}
