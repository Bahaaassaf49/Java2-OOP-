/** Thrown if the end hour is < start hour. */
public class InvalidTimingException extends Exception {
    public InvalidTimingException(String message) {
        super(message);
    }
}
