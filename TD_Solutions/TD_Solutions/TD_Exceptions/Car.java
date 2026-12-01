/**
 * Car: a Vehicle that can be rented.
 */
public class Car extends Vehicle {

    private boolean available;

    public Car(String brand, int model, double pricePerDay, boolean available)
            throws PriceNegativeException {
        super(brand, model, pricePerDay);
        this.available = available;
    }

    public boolean isAvailable() {
        return available;
    }

    /**
     * Rents the car.
     * @throws CarNotAvailableException if the car is not available.
     */
    public void rent() throws CarNotAvailableException {
        if (!available) {
            throw new CarNotAvailableException("The car " + getBrand() + " " + getModel()
                    + " is not available.");
        }
        available = false;
        System.out.println("You rented: " + getModel());
    }

    /** Also shows the availability. */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   Available: " + (available ? "Yes" : "No"));
    }
}
