/** Thrown when a requested car does not exist. */
public class CarNotFoundException extends RentalException {
    public CarNotFoundException(String message) {
        super(message);
    }
}
