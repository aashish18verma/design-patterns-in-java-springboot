package behavioural.state;

public class TicketContext {
    private TicketState state;

    //constructor
    public TicketContext(TicketState state) {
        this.state = state;
    }

    public void setState(TicketState state) {
        this.state = state;
    }

    //method to process the ticket based on its current state
    public void process() {
        state.handle();
    }
}
