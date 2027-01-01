package structural.flyweight;

public class Main {
    public static void main(String[] args) {
        TicketCategory vipCategory = CategoryFactory.getCategory("VIP");
        TicketCategory regularCategory = CategoryFactory.getCategory("Regular");
        TicketCategory vipCategory2 = CategoryFactory.getCategory("VIP");

        System.out.println("VIP Category Name: " + vipCategory.getName());
        System.out.println("Regular Category Name: " + regularCategory.getName());
        System.out.println("VIP Category 2 Name: " + vipCategory2.getName());

        System.out.println("Are VIP Category and VIP Category 2 the same instance? " + (vipCategory == vipCategory2));
    }
}
