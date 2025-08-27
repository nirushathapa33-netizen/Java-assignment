class InvalidPropertyException extends Exception {
    public InvalidPropertyException(String message) {
        super(message);
    }
}

abstract class Property {
    private String address;
    private double price;

    public Property(String address, double price) throws InvalidPropertyException {
        if (address == null || address.isEmpty() || price <= 0) {
            throw new InvalidPropertyException("Invalid property details!");
        }
        this.address = address;
        this.price = price;
    }

    public String getAddress() { return address; }
    public double getPrice() { return price; }

    public abstract void displayInfo();
}

class Apartment extends Property {
    public Apartment(String address, double price) throws InvalidPropertyException {
        super(address, price);
    }

    public void displayInfo() {
        System.out.println("Apartment at " + getAddress() + " priced at $" + getPrice());
    }
}

class House extends Property {
    public House(String address, double price) throws InvalidPropertyException {
        super(address, price);
    }

    public void displayInfo() {
        System.out.println("House at " + getAddress() + " priced at $" + getPrice());
    }
}

public class RealEstateManagementSystem {
    public static void main(String[] args) {
        try {
            Property p1 = new Apartment("123 Main St", 150000);
            Property p2 = new House("456 Oak Ave", 300000);

            p1.displayInfo();
            p2.displayInfo();
        } catch (InvalidPropertyException e) {
            System.out.println(e.getMessage());
        }
    }
}

