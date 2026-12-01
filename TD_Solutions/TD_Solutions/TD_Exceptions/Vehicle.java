/**
 * Vehicle: identified by its order of creation (static counter).
 */
public class Vehicle {

    /** Static attribute: number of vehicles successfully created so far. */
    private static int counter = 0;

    private int id;               // order of creation (getter only)
    private String brand;
    private int model;
    private double pricePerDay;

    /**
     * Initializes all attributes.
     * @throws PriceNegativeException if pricePerDay is negative.
     */
    public Vehicle(String brand, int model, double pricePerDay) throws PriceNegativeException {
        // the check comes first: a refused vehicle does not consume an id
        if (pricePerDay < 0) {
            throw new PriceNegativeException("The price per day cannot be negative: " + pricePerDay + "$ ("
                    + brand + " " + model + ")");
        }
        counter++;
        this.id = counter;
        this.brand = brand;
        this.model = model;
        this.pricePerDay = pricePerDay;
    }

    // ----- Accessors and mutators (getter only for id) -----
    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        this.model = model;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(double pricePerDay) throws PriceNegativeException {
        if (pricePerDay < 0) {
            throw new PriceNegativeException("The price per day cannot be negative: " + pricePerDay + "$");
        }
        this.pricePerDay = pricePerDay;
    }

    /** Displays the vehicle's id, brand, model and price. */
    public void displayInfo() {
        System.out.println("ID: " + id + " | Brand: " + brand + " | Model: " + model
                + " | Price/day: " + pricePerDay + "$");
    }
}
