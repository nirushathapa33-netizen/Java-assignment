abstract class SmartDevice {
    public abstract void powerOn();
    public abstract void powerOff();
}

class SmartLight extends SmartDevice {
    public void powerOn() {
        System.out.println("Smart Light is ON");
    }
    public void powerOff() {
        System.out.println("Smart Light is OFF");
    }
}

class SmartThermostat extends SmartDevice {
    public void powerOn() {
        System.out.println("Smart Thermostat is ON");
    }
    public void powerOff() {
        System.out.println("Smart Thermostat is OFF");
    }
}

class SmartSpeaker extends SmartDevice {
    public void powerOn() {
        System.out.println("Smart Speaker is ON");
    }
    public void powerOff() {
        System.out.println("Smart Speaker is OFF");
    }
}

public class SmartHomeController {
    public static void main(String[] args) {
        SmartDevice[] devices = {
                new SmartLight(),
                new SmartThermostat(),
                new SmartSpeaker()
        };

        for (SmartDevice d : devices) {
            d.powerOn();
            d.powerOff();
        }
    }
}

