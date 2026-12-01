/**
 * TD5 - A) class Cake
 * Characterized by a code (order of creation of the instance), a price and a description.
 */
public class Cake {

    /** Number of cakes created so far: gives the code of each new cake. */
    private static int counter = 0;

    private int code;
    private double price;
    private String description;

    /** Constructor: the code is generated automatically (order of creation). */
    public Cake(double price, String description) {
        counter++;
        this.code = counter;
        this.price = price;
        this.description = description;
    }

    // ----- Accessors and mutators -----
    // The code is generated automatically, so it only has a getter.
    public int getCode() {
        return code;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /** Returns in a string all the information of the cake. */
    @Override
    public String toString() {
        return "Cake [code = " + code
                + ", description = " + description
                + ", price = " + String.format(java.util.Locale.US, "%.2f", getPrice()) + "$]";
    }
}
