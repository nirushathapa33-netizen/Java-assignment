class InvalidApplianceStateException extends Exception {
    public InvalidApplianceStateException(String message) {
        super(message);
    }
}

abstract class Appliance {
    public abstract void turnOn();
    public abstract void turnOff();
}

class Fan extends Appliance {
    public void turnOn() {
        System.out.println("Fan is now ON");
    }

    public void turnOff() {
        System.out.println("Fan is now OFF");
    }
}

class Light extends Appliance {
    public void turnOn() {
        System.out.println("Light is now ON");
    }

    public void turnOff() {
        System.out.println("Light is now OFF");
    }
}

class AC extends Appliance {
    public void turnOn() {
        System.out.println("AC is now ON");
    }

    public void turnOff() {
        System.out.println("AC is now OFF");
    }
}

public class ApplianceControlSystem {
    public static void main(String[] args) {
        Appliance[] appliances = { new Fan(), new Light(), new AC() };
        for (Appliance a : appliances) {
            a.turnOn();
            a.turnOff();
        }
    }
}

