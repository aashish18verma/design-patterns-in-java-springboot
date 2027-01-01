package structural.adapter;

// external client class that we want to adapt
public class ExternalClient {
    public void executePayment(double amount) {
        System.out.println("Executing payment of amount: " + amount);
    }
}
