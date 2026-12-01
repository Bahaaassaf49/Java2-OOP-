/**
 * TD8 - abstract class Student
 * Each student is enrolled in exactly one Major (association "*" -> "1").
 */
public abstract class Student {

    private String name;
    private Major major;

    public Student(String name, Major major) {
        this.name = name;
        this.major = major;
    }

    public String getName() {
        return name;
    }

    public Major getMajor() {
        return major;
    }

    /** Computes the final tuition fees of the student (depends on the type of student). */
    public abstract double calculateFees();
}
