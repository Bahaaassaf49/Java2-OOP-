/** Thrown when the price of a vehicle is negative. */
public class PriceNegativeException extends RentalException {
    public PriceNegativeException(String message) {
        super(message);
    }
}
