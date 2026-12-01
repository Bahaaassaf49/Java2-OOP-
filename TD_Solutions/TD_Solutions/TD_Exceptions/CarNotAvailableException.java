/** Thrown when a car exists but is not available. */
public class CarNotAvailableException extends RentalException {
    public CarNotAvailableException(String message) {
        super(message);
    }
}
