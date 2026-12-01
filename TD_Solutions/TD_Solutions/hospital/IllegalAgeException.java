/** Thrown if age < 21. */
public class IllegalAgeException extends Exception {
    public IllegalAgeException(String message) {
        super(message);
    }
}
