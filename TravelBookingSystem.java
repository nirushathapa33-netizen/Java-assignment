class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

abstract class Booking {
    private String destination;
    private double price;

    public Booking(String destination, double price) throws InvalidBookingException {
        if (destination == null || destination.isEmpty() || price <= 0) {
            throw new InvalidBookingException("Invalid booking details!");
        }
        this.destination = destination;
        this.price = price;
    }

    public String getDestination() {
        return destination;
    }

    public double getPrice() {
        return price;
    }

    public abstract void confirmBooking();
}

class FlightBooking extends Booking {
    public FlightBooking(String destination, double price) throws InvalidBookingException {
        super(destination, price);
    }

    public void confirmBooking() {
        System.out.println("Flight booked to " + getDestination() + " for $" + getPrice());
    }
}

class TrainBooking extends Booking {
    public TrainBooking(String destination, double price) throws InvalidBookingException {
        super(destination, price);
    }

    public void confirmBooking() {
        System.out.println("Train booked to " + getDestination() + " for $" + getPrice());
    }
}

class BusBooking extends Booking {
    public BusBooking(String destination, double price) throws InvalidBookingException {
        super(destination, price);
    }

    public void confirmBooking() {
        System.out.println("Bus booked to " + getDestination() + " for $" + getPrice());
    }
}

public class TravelBookingSystem {
    public static void main(String[] args) {
        try {
            Booking b1 = new FlightBooking("Paris", 1200);
            Booking b2 = new TrainBooking("Berlin", 200);
            Booking b3 = new BusBooking("Rome", 50);

            b1.confirmBooking();
            b2.confirmBooking();
            b3.confirmBooking();
        } catch (InvalidBookingException e) {
            System.out.println(e.getMessage());
        }
    }
}

