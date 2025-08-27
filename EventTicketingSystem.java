class InvalidTicketException extends Exception {
    public InvalidTicketException(String message) {
        super(message);
    }
}

abstract class Ticket {
    private String eventName;
    private double price;

    public Ticket(String eventName, double price) throws InvalidTicketException {
        if (eventName == null || eventName.isEmpty() || price <= 0) {
            throw new InvalidTicketException("Invalid ticket details!");
        }
        this.eventName = eventName;
        this.price = price;
    }

    public String getEventName() { return eventName; }
    public double getPrice() { return price; }

    public abstract void printTicket();
}

class ConcertTicket extends Ticket {
    public ConcertTicket(String eventName, double price) throws InvalidTicketException {
        super(eventName, price);
    }

    public void printTicket() {
        System.out.println("Concert Ticket: " + getEventName() + " - $" + getPrice());
    }
}

class SportsTicket extends Ticket {
    public SportsTicket(String eventName, double price) throws InvalidTicketException {
        super(eventName, price);
    }

    public void printTicket() {
        System.out.println("Sports Ticket: " + getEventName() + " - $" + getPrice());
    }
}

public class EventTicketingSystem {
    public static void main(String[] args) {
        try {
            Ticket t1 = new ConcertTicket("Coldplay Live", 150);
            Ticket t2 = new SportsTicket("Champions League Final", 200);

            t1.printTicket();
            t2.printTicket();
        } catch (InvalidTicketException e) {
            System.out.println(e.getMessage());
        }
    }
}

