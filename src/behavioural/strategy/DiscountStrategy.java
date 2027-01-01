package behavioural.strategy;

// This is the Strategy interface that defines the contract for different discount strategies
@FunctionalInterface
public interface DiscountStrategy {
    double applyDiscount(double price);
}
