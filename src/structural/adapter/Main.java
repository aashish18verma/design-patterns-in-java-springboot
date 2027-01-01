package structural.adapter;

public class Main {
    public static void main(String[] args) {
        IPayment payment = new PaymentAdapter(new ExternalClient());
        payment.processPayment(100.0);
    }
}
