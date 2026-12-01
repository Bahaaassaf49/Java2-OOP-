/**
 * Exercise - 1. class Book
 * Instance variables (private): title, quantity, unitPrice.
 * All books have a constant VAT = 10%.
 */
public class Book {

    /** Constant VAT of all books: 10% */
    public static final double VAT = 0.10;

    private static final double DEFAULT_PRICE = 10;

    private String title;
    private int quantity;
    private double unitPrice;

    /** On instantiation, quantity = 0. An invalid unit price (<= 0) becomes 10. */
    public Book(String title, double unitPrice) {
        this.title = title;
        this.quantity = 0;
        setUnitPrice(unitPrice);
    }

    // ----- Accessors and mutators -----
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    /** The quantity can only be changed through increase() and decrease(). */
    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    /** The unit price cannot be negative or 0: the default value 10 is used if invalid. */
    public void setUnitPrice(double unitPrice) {
        this.unitPrice = (unitPrice > 0) ? unitPrice : DEFAULT_PRICE;
    }

    /** Decreases the quantity by 1 if it is greater than 0, if not throws an exception. */
    public void decrease() {
        if (quantity > 0) {
            quantity--;
        } else {
            throw new IllegalStateException("Cannot decrease: the quantity of \"" + title + "\" is already 0.");
        }
    }

    /** Increases the quantity by a given value. */
    public void increase(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("The value to add must not be negative.");
        }
        quantity += value;
    }

    /** Sale price = unit price + the amount of VAT. */
    public double salePrice() {
        return unitPrice + unitPrice * VAT;
    }

    /** Two books are the same book if they have the same title. */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Book)) {
            return false;
        }
        return title.equals(((Book) o).title);
    }

    @Override
    public int hashCode() {
        return title.hashCode();
    }

    @Override
    public String toString() {
        return "Book [title = " + title
                + ", quantity = " + quantity
                + ", unit price = " + unitPrice + "$"
                + ", sale price = " + String.format(java.util.Locale.US, "%.2f", salePrice()) + "$]";
    }
}
