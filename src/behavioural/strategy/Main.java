package behavioural.strategy;

public class Main {
    public static void main(String[] args) {
        // Create a discount strategy using a lambda expression
        DiscountStrategy percentageDiscount = price -> price * 0.9; // 10% discount

        // Create another discount strategy using a lambda expression
        DiscountStrategy fixedDiscount = price -> price - 20; // $20 discount

        double originalPrice = 100;

        // Apply the percentage discount
        double discountedPrice1 = percentageDiscount.applyDiscount(originalPrice);
        System.out.println("Original Price: $" + originalPrice);
        System.out.println("Price after 10% discount: $" + discountedPrice1);

        // Apply the fixed discount
        double discountedPrice2 = fixedDiscount.applyDiscount(originalPrice);
        System.out.println("Price after $20 discount: $" + discountedPrice2);
    }
}
