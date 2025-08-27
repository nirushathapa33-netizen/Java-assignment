class InvalidRentalException extends Exception {
    public InvalidRentalException(String message) {
        super(message);
    }
}

abstract class RentalVehicle {
    private String model;
    private double dailyRate;

    public RentalVehicle(String model, double dailyRate) throws InvalidRentalException {
        if (model == null || model.isEmpty() || dailyRate <= 0) {
            throw new InvalidRentalException("Invalid rental vehicle details!");
        }
        this.model = model;
        this.dailyRate = dailyRate;
    }

    public String getModel() { return model; }
    public double getDailyRate() { return dailyRate; }

    public abstract void rent();
}

class Car extends RentalVehicle {
    public Car(String model, double dailyRate) throws InvalidRentalException {
        super(model, dailyRate);
    }

    public void rent() {
        System.out.println("Car rented: " + getModel() + " at $" + getDailyRate() + "/day");
    }
}

class Bike extends RentalVehicle {
    public Bike(String model, double dailyRate) throws InvalidRentalException {
        super(model, dailyRate);
    }

    public void rent() {
        System.out.println("Bike rented: " + getModel() + " at $" + getDailyRate() + "/day");
    }
}

public class VehicleRentalService {
    public static void main(String[] args) {
        try {
            RentalVehicle v1 = new Car("Toyota Corolla", 45);
            RentalVehicle v2 = new Bike("Yamaha MT-15", 20);

            v1.rent();
            v2.rent();
        } catch (InvalidRentalException e) {
            System.out.println(e.getMessage());
        }
    }
}

