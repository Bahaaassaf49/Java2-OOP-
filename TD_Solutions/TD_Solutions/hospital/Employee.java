import java.util.Calendar;
import java.util.Date;

public abstract class Employee {
    public static final int currentYear = 2016;

    protected String name;
    protected Date dob;
    protected char gender;
    protected double baseSalary;

    public Employee(String name, Date dob, char gender, double baseSalary)
            throws IllegalAgeException, InvalidGenderException, IllegalSalaryException {
        Calendar c = Calendar.getInstance();
        c.setTime(dob);
        int age = currentYear - c.get(Calendar.YEAR);
        if (age < 21)
            throw new IllegalAgeException("Illegal age: " + age + " (must be >= 21)");
        if (gender != 'M' && gender != 'F')
            throw new InvalidGenderException("Invalid gender: " + gender + " (must be 'M' or 'F')");
        if (baseSalary < 800 || baseSalary > 4000)
            throw new IllegalSalaryException("Illegal base salary: " + baseSalary + " (must be in [800, 4000])");
        this.name = name;
        this.dob = dob;
        this.gender = gender;
        this.baseSalary = baseSalary;
    }

    public abstract double calcPay();

    @Override
    public String toString() {
        return "Name: " + name + ", DOB: " + dob + ", Gender: " + gender + ", Base salary: " + baseSalary;
    }
}
