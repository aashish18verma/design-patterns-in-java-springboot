package structural.facade;
// This is the Facade class that provides a simplified interface to the complex subsystem of services.
public class OrderFacade {
    private InventoryService inventoryService;
    private PaymentService paymentService;
    private NotificationService notificationService;

    public OrderFacade() {
        this.inventoryService = new InventoryService();
        this.paymentService = new PaymentService();
        this.notificationService = new NotificationService();
    }

    // This method encapsulates the complex interactions between the services to place an order.
    public void placeOrder() {
        inventoryService.reserve();
        paymentService.charge();
        notificationService.sendNotification();
    }
}
