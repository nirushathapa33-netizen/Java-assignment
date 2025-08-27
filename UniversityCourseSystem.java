class InvalidCourseException extends Exception {
    public InvalidCourseException(String message) {
        super(message);
    }
}

abstract class Course {
    private String courseCode;
    private int credits;

    public Course(String courseCode, int credits) throws InvalidCourseException {
        if (credits <= 0) throw new InvalidCourseException("Credits must be positive!");
        this.courseCode = courseCode;
        this.credits = credits;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getCredits() {
        return credits;
    }

    public abstract void calculateWorkload();
}

class TheoryCourse extends Course {
    public TheoryCourse(String courseCode, int credits) throws InvalidCourseException {
        super(courseCode, credits);
    }

    public void calculateWorkload() {
        System.out.println(getCourseCode() + " Theory Workload: " + (getCredits() * 15) + " hours");
    }
}

class LabCourse extends Course {
    public LabCourse(String courseCode, int credits) throws InvalidCourseException {
        super(courseCode, credits);
    }

    public void calculateWorkload() {
        System.out.println(getCourseCode() + " Lab Workload: " + (getCredits() * 20) + " hours");
    }
}

public class UniversityCourseSystem {
    public static void main(String[] args) {
        try {
            Course c1 = new TheoryCourse("CS101", 3);
            Course c2 = new LabCourse("CS102", 2);

            c1.calculateWorkload();
            c2.calculateWorkload();
        } catch (InvalidCourseException e) {
            System.out.println(e.getMessage());
        }
    }
}

