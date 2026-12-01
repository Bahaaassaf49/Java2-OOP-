/**
 * Car Rental System - Main class.
 */
public class Main {
    public static void main(String[] args) {

        // a. Create a RentalAgency object
        RentalAgency agency = new RentalAgency();

        // b. Add at least three cars (some available, some not)
        try {
            agency.addCar(new Car("Toyota", 2022, 40.0, true));
            agency.addCar(new Car("BMW", 2023, 90.0, false));     // already rented
            agency.addCar(new Car("Kia", 2021, 30.0, true));
            agency.addCar(new Car("Honda", 2020, 35.0, false));   // already rented
        } catch (PriceNegativeException e) {
            System.out.println("Error while creating a car: " + e.getMessage());
        }

        // b.a. A car with a negative price, inside a try-catch
        try {
            agency.addCar(new Car("Fiat", 2019, -25.0, true));
            System.out.println("Fiat added.");       // never reached
        } catch (PriceNegativeException e) {
            System.out.println("Could not create the car -> " + e.getMessage());
        }

        // c. Display all cars
        System.out.println();
        agency.showCars();

        // d. Display all rented cars
        System.out.println();
        agency.showRentedCars();

        // e. Try to rent
        System.out.println("\n===== Renting =====");

        // e.a. an available car
        tryToRent(agency, "Toyota");
        // e.b. an unavailable car
        tryToRent(agency, "BMW");
        // e.c. a car that does not exist
        tryToRent(agency, "Ferrari");
        // by model as well (available / does not exist)
        tryToRent(agency, 2021);
        tryToRent(agency, 1999);

        // the rented cars after the operations
        System.out.println();
        agency.showRentedCars();
    }

    /** f. Catches all the exceptions and displays user-friendly messages. */
    private static void tryToRent(RentalAgency agency, String brand) {
        System.out.println("\nTrying to rent a " + brand + "...");
        try {
            agency.rentCar(brand);
        } catch (CarNotFoundException e) {
            System.out.println("Sorry, this car does not exist: " + e.getMessage());
        } catch (CarNotAvailableException e) {
            System.out.println("Sorry, this car is already rented: " + e.getMessage());
        } catch (RentalException e) {
            System.out.println("Rental problem: " + e.getMessage());
        }
    }

    private static void tryToRent(RentalAgency agency, int model) {
        System.out.println("\nTrying to rent a car of model " + model + "...");
        try {
            agency.rentCar(model);
        } catch (CarNotFoundException e) {
            System.out.println("Sorry, this car does not exist: " + e.getMessage());
        } catch (CarNotAvailableException e) {
            System.out.println("Sorry, this car is already rented: " + e.getMessage());
        } catch (RentalException e) {
            System.out.println("Rental problem: " + e.getMessage());
        }
    }
}
