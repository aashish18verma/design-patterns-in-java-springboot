package behavioural.observer;

import java.util.ArrayList;
import java.util.List;

// This is the subject in the Observer pattern
public class Ticket {
    private final List<TicketObserver> observers = new ArrayList<>();
    private String status;

    public Ticket(String status) {
        this.status = status;
    }

    public void attach(TicketObserver observer) {
        observers.add(observer);
    }

    public void detach(TicketObserver observer) {
        observers.remove(observer);
    }

    // Notify all observers about the status change
    public void notifyObservers() {
        for (TicketObserver observer : observers) {
            observer.update(status);
        }
    }

    public String getStatus() {
        return status;
    }

    // Change the status of the ticket and notify observers
    public void setStatus(String status) {
        this.status = status;
        notifyObservers();
    }
}
