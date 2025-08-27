class InvalidCourseException extends Exception {
    public InvalidCourseException(String message) {
        super(message);
    }
}

abstract class Course {
    private String title;
    private double fee;

    public Course(String title, double fee) throws InvalidCourseException {
        if (title == null || title.isEmpty() || fee <= 0) {
            throw new InvalidCourseException("Invalid course details!");
        }
        this.title = title;
        this.fee = fee;
    }

    public String getTitle() { return title; }
    public double getFee() { return fee; }

    public abstract void enroll();
}

class ProgrammingCourse extends Course {
    public ProgrammingCourse(String title, double fee) throws InvalidCourseException {
        super(title, fee);
    }

    public void enroll() {
        System.out.println("Enrolled in Programming Course: " + getTitle() + " for $" + getFee());
    }
}

class DesignCourse extends Course {
    public DesignCourse(String title, double fee) throws InvalidCourseException {
        super(title, fee);
    }

    public void enroll() {
        System.out.println("Enrolled in Design Course: " + getTitle() + " for $" + getFee());
    }
}

public class ELearningPlatform {
    public static void main(String[] args) {
        try {
            Course c1 = new ProgrammingCourse("Java Masterclass", 99.99);
            Course c2 = new DesignCourse("UI/UX Fundamentals", 49.99);

            c1.enroll();
            c2.enroll();
        } catch (InvalidCourseException e) {
            System.out.println(e.getMessage());
        }
    }
}

