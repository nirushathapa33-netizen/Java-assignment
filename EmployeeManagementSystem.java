// Custom Exception
class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) throws InvalidSalaryException {
        this.name = name;
        setSalary(salary);
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) throws InvalidSalaryException {
        if (salary < 0) {
            throw new InvalidSalaryException("Salary cannot be negative!");
        }
        this.salary = salary;
    }

    public abstract double calculateSalary();
}

// Manager class
class Manager extends Employee {
    public Manager(String name, double salary) throws InvalidSalaryException {
        super(name, salary);
    }

    public double calculateSalary() {
        return getSalary() + 5000; // Bonus
    }
}

// Developer class
class Developer extends Employee {
    public Developer(String name, double salary) throws InvalidSalaryException {
        super(name, salary);
    }

    public double calculateSalary() {
        return getSalary() + 2000; // Allowance
    }
}

// Main class
public class EmployeeManagementSystem {
    public static void main(String[] args) {
        try {
            Employee emp1 = new Manager("John", 30000);
            Employee emp2 = new Developer("Alice", 25000);

            System.out.println(emp1.getName() + " Salary: " + emp1.calculateSalary());
            System.out.println(emp2.getName() + " Salary: " + emp2.calculateSalary());
        } catch (InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

