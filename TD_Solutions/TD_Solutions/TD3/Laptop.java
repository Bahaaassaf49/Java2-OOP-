/**
 * TD3 - class Laptop
 * Data members: model "m", model year "y", price "p".
 */
public class Laptop {

    private String m;   // laptop model
    private int y;      // model year
    private double p;   // price

    /** Constructor. */
    public Laptop(String m, int y, double p) {
        this.m = m;
        this.y = y;
        this.p = p;
    }

    // ----- Accessors (getters) and mutators (setters) -----
    public String getM() {
        return m;
    }

    public void setM(String m) {
        this.m = m;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public double getP() {
        return p;
    }

    public void setP(double p) {
        this.p = p;
    }

    /** Redefinition of toString: returns a string with the attribute values. */
    @Override
    public String toString() {
        return "Laptop [model = " + m + ", year = " + y + ", price = " + p + "$]";
    }

    /** Display: displays the information about the laptop. */
    public void display() {
        System.out.println(this);
    }

    /**
     * ComparePrice: compares the price of this laptop with the price of another one.
     * @return a negative number if this laptop is cheaper, 0 if both have the same price,
     *         a positive number if this laptop is more expensive.
     */
    public int comparePrice(Laptop other) {
        return Double.compare(this.p, other.p);
    }
}
