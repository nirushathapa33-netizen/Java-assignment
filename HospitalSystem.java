class InvalidPersonDataException extends Exception {
    public InvalidPersonDataException(String message) {
        super(message);
    }
}

abstract class Person {
    private String name;

    public Person(String name) throws InvalidPersonDataException {
        if (name == null || name.isEmpty())
            throw new InvalidPersonDataException("Name cannot be empty!");
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Doctor extends Person {
    public Doctor(String name) throws InvalidPersonDataException {
        super(name);
    }
}

class Patient extends Person {
    public Patient(String name) throws InvalidPersonDataException {
        super(name);
    }
}

public class HospitalSystem {
    public static void main(String[] args) {
        try {
            Doctor d = new Doctor("Dr. Smith");
            Patient p = new Patient("John Doe");
            System.out.println("Doctor: " + d.getName());
            System.out.println("Patient: " + p.getName());
        } catch (InvalidPersonDataException e) {
            System.out.println(e.getMessage());
        }
    }
}

