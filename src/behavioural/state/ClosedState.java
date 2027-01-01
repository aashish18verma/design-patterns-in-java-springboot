package behavioural.state;

public class ClosedState implements TicketState {
    @Override
    public void handle() {
        System.out.println("Ticket is now closed.");
    }
}
