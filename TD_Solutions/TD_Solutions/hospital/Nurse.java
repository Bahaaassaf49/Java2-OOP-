import java.util.ArrayList;
import java.util.Date;

public class Nurse extends Employee implements ByHour {
    private String service;
    private ArrayList<Timing> timings = new ArrayList<Timing>();

    public Nurse(String name, Date dob, char gender, double baseSalary, String service)
            throws IllegalAgeException, InvalidGenderException, IllegalSalaryException {
        super(name, dob, gender, baseSalary);
        this.service = service;
    }

    public void addTiming(Timing t) {
        timings.add(t);
    }

    @Override
    public double calcWages() {
        double sum = 0;
        for (Timing t : timings)
            sum += t.calcAmount();
        return sum;
    }

    @Override
    public double calcPay() {
        return baseSalary + calcWages();
    }

    @Override
    public String toString() {
        return "Nurse [" + super.toString() + ", Service: " + service + ", Timings: " + timings + "]";
    }
}
