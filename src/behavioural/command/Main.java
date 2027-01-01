package behavioural.command;


public class Main {
    public static void main(String[] args) {
        CommandExecutor executor = new CommandExecutor();

        // Create commands
        Command createTicketCommand = new CreateTicketCommand();

        // Execute commands
        executor.executeCommand(createTicketCommand);
    }
}
