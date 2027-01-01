package behavioural.observer;

public class EmailObserver implements TicketObserver {
    @Override
    public void update(String status) {
        System.out.println("Email sent: Ticket status is now " + status);
    }
}
