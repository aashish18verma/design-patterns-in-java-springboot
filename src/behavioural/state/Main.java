package behavioural.state;

public class Main {
    public static void main(String[] args) {
        TicketContext ticket = new TicketContext(new OpenState());
        ticket.process(); // Output: Ticket is now open.

        ticket.setState(new ClosedState());
        ticket.process(); // Output: Ticket is now closed.
    }
}
