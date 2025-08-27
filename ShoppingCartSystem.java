class InvalidProductException extends Exception {
    public InvalidProductException(String message) {
        super(message);
    }
}

abstract class Product {
    private String name;
    private double price;

    public Product(String name, double price) throws InvalidProductException {
        if (name == null || name.isEmpty() || price <= 0) {
            throw new InvalidProductException("Invalid product details!");
        }
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }

    public abstract void displayDetails();
}

class Electronics extends Product {
    public Electronics(String name, double price) throws InvalidProductException {
        super(name, price);
    }

    public void displayDetails() {
        System.out.println("Electronics: " + getName() + " - $" + getPrice());
    }
}

class Clothing extends Product {
    public Clothing(String name, double price) throws InvalidProductException {
        super(name, price);
    }

    public void displayDetails() {
        System.out.println("Clothing: " + getName() + " - $" + getPrice());
    }
}

class Grocery extends Product {
    public Grocery(String name, double price) throws InvalidProductException {
        super(name, price);
    }

    public void displayDetails() {
        System.out.println("Grocery: " + getName() + " - $" + getPrice());
    }
}

public class ShoppingCartSystem {
    public static void main(String[] args) {
        try {
            Product p1 = new Electronics("Laptop", 1200);
            Product p2 = new Clothing("Shirt", 25);
            Product p3 = new Grocery("Milk", 2);

            p1.displayDetails();
            p2.displayDetails();
            p3.displayDetails();
        } catch (InvalidProductException e) {
            System.out.println(e.getMessage());
        }
    }
}

