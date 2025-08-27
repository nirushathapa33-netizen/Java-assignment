class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}

abstract class Payment {
    public abstract void processPayment(double amount) throws InvalidPaymentException;
}

class CreditCard extends Payment {
    public void processPayment(double amount) throws InvalidPaymentException {
        if (amount <= 0) throw new InvalidPaymentException("Invalid payment amount!");
        System.out.println("Credit Card payment of $" + amount + " processed.");
    }
}

class UPI extends Payment {
    public void processPayment(double amount) throws InvalidPaymentException {
        if (amount <= 0) throw new InvalidPaymentException("Invalid payment amount!");
        System.out.println("UPI payment of $" + amount + " processed.");
    }
}

class NetBanking extends Payment {
    public void processPayment(double amount) throws InvalidPaymentException {
        if (amount <= 0) throw new InvalidPaymentException("Invalid payment amount!");
        System.out.println("NetBanking payment of $" + amount + " processed.");
    }
}

public class OnlinePaymentGateway {
    public static void main(String[] args) {
        try {
            Payment p1 = new CreditCard();
            Payment p2 = new UPI();
            Payment p3 = new NetBanking();

            p1.processPayment(250.50);
            p2.processPayment(500);
            p3.processPayment(1200);
        } catch (InvalidPaymentException e) {
            System.out.println(e.getMessage());
        }
    }
}

