package structural.adapter;

// adapter class that implements our interface and adapts the external client
public class PaymentAdapter implements IPayment // adapter class that implements our interface and adapts the external client
{
    // composition: we hold a reference to the external client
    private ExternalClient  externalClient;

    public PaymentAdapter(ExternalClient externalClient) {
        this.externalClient = externalClient;
    }

    @Override
    public void processPayment(double amount) {
        externalClient.executePayment(amount);
    }
}
