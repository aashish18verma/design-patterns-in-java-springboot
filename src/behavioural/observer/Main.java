package behavioural.observer;

public class Main {
    public static void main(String[] args) {
        Ticket ticket = new Ticket("Open");

        // Create observers
        TicketObserver emailObserver = new EmailObserver();

        // Attach observers to the ticket
        ticket.attach(emailObserver);

        // Change the status of the ticket
        System.out.println("Changing ticket status to 'In Progress'");
        ticket.setStatus("In Progress");

        System.out.println("Changing ticket status to 'Closed'");
        ticket.setStatus("Closed");
    }
}
