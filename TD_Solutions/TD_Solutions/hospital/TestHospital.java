import java.util.Calendar;
import java.util.Date;

public class TestHospital {
    private static Date date(int y, int m, int d) {
        Calendar c = Calendar.getInstance();
        c.set(y, m - 1, d);
        return c.getTime();
    }

    public static void main(String[] args) {
        try {
            // Doctor and nurse
            Doctor doc = new Doctor("Dr. Karam", date(1975, 5, 12), 'M', 2500, "Cardiology");
            Nurse nurse = new Nurse("Rima", date(1985, 3, 20), 'F', 1200, "Emergency");

            // Two operations added to the doctor
            Operation o1 = new Operation("Bypass", 3000);
            Operation o2 = new Operation("Angioplasty", 1500);
            doc.addOper(o1);
            doc.addOper(o2);

            // Two interventions
            Intervention i1 = new Intervention("Injection", 20);
            Intervention i2 = new Intervention("Dressing", 15);

            // Two timings added to the nurse
            nurse.addTiming(new Timing(date(2016, 1, 10), i1, 8, 12));
            nurse.addTiming(new Timing(date(2016, 1, 11), i2, 9, 15));

            // Results
            System.out.println(doc);
            System.out.println("Doctor " + doc.name + " - final salary: " + doc.calcPay());
            System.out.println(nurse);
            System.out.println("Nurse " + nurse.name + " - final salary: " + nurse.calcPay());

        } catch (IllegalAgeException | InvalidGenderException | IllegalSalaryException
                | IllegalFeesException | InvalidTimingException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
