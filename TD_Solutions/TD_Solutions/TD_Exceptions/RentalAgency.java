import java.util.ArrayList;

/**
 * RentalAgency: composition, it contains an ArrayList of cars.
 */
public class RentalAgency {

    private ArrayList<Car> cars = new ArrayList<>();

    public void addCar(Car c) {
        cars.add(c);
    }

    /** Displays all cars with their info. */
    public void showCars() {
        System.out.println("===== All cars =====");
        for (Car c : cars) {
            c.displayInfo();
        }
    }

    /** Displays all rented cars (the ones that are not available) with their info. */
    public void showRentedCars() {
        System.out.println("===== Rented cars =====");
        boolean found = false;
        for (Car c : cars) {
            if (!c.isAvailable()) {
                c.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("(no rented cars)");
        }
    }

    /**
     * Rents a car by brand.
     * If several cars have this brand, an available one is preferred.
     * @throws CarNotFoundException     if no car has this brand.
     * @throws CarNotAvailableException if the cars of this brand are all rented.
     */
    public void rentCar(String brand) throws RentalException {
        Car firstMatch = null;
        for (Car c : cars) {
            if (c.getBrand().equalsIgnoreCase(brand)) {
                if (c.isAvailable()) {
                    c.rent();
                    return;
                }
                if (firstMatch == null) {
                    firstMatch = c;
                }
            }
        }
        if (firstMatch == null) {
            throw new CarNotFoundException("No car of brand \"" + brand + "\" exists in the agency.");
        }
        firstMatch.rent();   // exists but unavailable -> throws CarNotAvailableException
    }

    /**
     * Rents a car by model (the sheet calls it rentCart(int model)).
     * @throws CarNotFoundException     if no car has this model.
     * @throws CarNotAvailableException if the cars of this model are all rented.
     */
    public void rentCar(int model) throws RentalException {
        Car firstMatch = null;
        for (Car c : cars) {
            if (c.getModel() == model) {
                if (c.isAvailable()) {
                    c.rent();
                    return;
                }
                if (firstMatch == null) {
                    firstMatch = c;
                }
            }
        }
        if (firstMatch == null) {
            throw new CarNotFoundException("No car of model " + model + " exists in the agency.");
        }
        firstMatch.rent();
    }
}
