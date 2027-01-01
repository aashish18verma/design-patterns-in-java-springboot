package behavioural.state;

public class OpenState implements TicketState{
    @Override
    public void handle() {
        System.out.println("Ticket is now open.");
    }
}
