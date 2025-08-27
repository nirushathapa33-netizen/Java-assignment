class InvalidPatientException extends Exception {
    public InvalidPatientException(String message) {
        super(message);
    }
}

abstract class Patient {
    private String name;
    private int age;

    public Patient(String name, int age) throws InvalidPatientException {
        if (name == null || name.isEmpty() || age <= 0) {
            throw new InvalidPatientException("Invalid patient details!");
        }
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    public abstract void treat();
}

class Inpatient extends Patient {
    public Inpatient(String name, int age) throws InvalidPatientException {
        super(name, age);
    }

    public void treat() {
        System.out.println("Treating inpatient: " + getName() + ", Age: " + getAge());
    }
}

class Outpatient extends Patient {
    public Outpatient(String name, int age) throws InvalidPatientException {
        super(name, age);
    }

    public void treat() {
        System.out.println("Treating outpatient: " + getName() + ", Age: " + getAge());
    }
}

public class HospitalManagementSystem {
    public static void main(String[] args) {
        try {
            Patient p1 = new Inpatient("Alice", 30);
            Patient p2 = new Outpatient("Bob", 25);

            p1.treat();
            p2.treat();
        } catch (InvalidPatientException e) {
            System.out.println(e.getMessage());
        }
    }
}

