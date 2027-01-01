package behavioural.command;

public class CreateTicketCommand implements Command {

    @Override
    public void execute() {
        System.out.println("Executing Create Ticket Command...");
    }
}
