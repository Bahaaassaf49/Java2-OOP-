/** Thrown if the gender is not 'M' nor 'F'. */
public class InvalidGenderException extends Exception {
    public InvalidGenderException(String message) {
        super(message);
    }
}
