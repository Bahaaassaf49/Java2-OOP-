/** Thrown if operation fees are negative or > 5000, or hourly wage is negative or > 50. */
public class IllegalFeesException extends Exception {
    public IllegalFeesException(String message) {
        super(message);
    }
}
