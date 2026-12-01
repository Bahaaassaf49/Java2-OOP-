import java.util.ArrayList;
import java.util.Date;

public class Doctor extends Employee implements ByOperation {
    private String specialty;
    private ArrayList<Operation> oper = new ArrayList<Operation>();

    public Doctor(String name, Date dob, char gender, double baseSalary, String specialty)
            throws IllegalAgeException, InvalidGenderException, IllegalSalaryException {
        super(name, dob, gender, baseSalary);
        this.specialty = specialty;
    }

    public void addOper(Operation o) {
        oper.add(o);
    }

    @Override
    public double calcFees() {
        double sum = 0;
        for (Operation o : oper)
            sum += o.getOperFees();
        return sum;
    }

    @Override
    public double calcPay() {
        return baseSalary + calcFees();
    }

    @Override
    public String toString() {
        return "Doctor [" + super.toString() + ", Specialty: " + specialty + ", Operations: " + oper + "]";
    }
}
