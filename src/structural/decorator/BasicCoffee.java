package structural.decorator;

public class BasicCoffee implements Coffee {
    @Override
    public double cost() {
        return 2.0;
    }
}
