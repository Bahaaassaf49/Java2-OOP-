/** Thrown if the base salary is < 800 or > 4000. */
public class IllegalSalaryException extends Exception {
    public IllegalSalaryException(String message) {
        super(message);
    }
}
