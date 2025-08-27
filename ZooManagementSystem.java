class InvalidAnimalException extends Exception {
    public InvalidAnimalException(String message) {
        super(message);
    }
}

abstract class Animal {
    private String name;

    public Animal(String name) throws InvalidAnimalException {
        if (name == null || name.isEmpty()) {
            throw new InvalidAnimalException("Invalid animal name!");
        }
        this.name = name;
    }

    public String getName() { return name; }

    public abstract void makeSound();
}

class Lion extends Animal {
    public Lion(String name) throws InvalidAnimalException {
        super(name);
    }

    public void makeSound() {
        System.out.println(getName() + " roars!");
    }
}

class Elephant extends Animal {
    public Elephant(String name) throws InvalidAnimalException {
        super(name);
    }

    public void makeSound() {
        System.out.println(getName() + " trumpets!");
    }
}

public class ZooManagementSystem {
    public static void main(String[] args) {
        try {
            Animal a1 = new Lion("Simba");
            Animal a2 = new Elephant("Dumbo");

            a1.makeSound();
            a2.makeSound();
        } catch (InvalidAnimalException e) {
            System.out.println(e.getMessage());
        }
    }
}

