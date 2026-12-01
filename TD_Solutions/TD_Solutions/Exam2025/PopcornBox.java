package Exam2025;

import java.time.LocalDate;

public class PopcornBox extends GeneralPopcornBox implements Comparable<PopcornBox> {
    public LocalDate expDate;
    boolean hasCaramel;

    public PopcornBox(char size, double price, LocalDate expDate, boolean hasCaramel)
            throws NegativePriceExceptions, InvalidSizeException {
        super(size, price);
        this.expDate = expDate;
        this.hasCaramel = hasCaramel;
    }

    public PopcornBox(char size, double price, String expDate, boolean hasCaramel)
            throws NegativePriceExceptions, InvalidSizeException {
        this(size, price, LocalDate.parse(expDate), hasCaramel);
    }

    public boolean hasCaramel() {
        return hasCaramel;
    }

    @Override
    public double calculatePrice() {
        return getFinalPrice();
    }

    public double getFinalPrice() {
        if (hasCaramel) {
            return 1.1 * price;
        } else {
            return price;
        }
    }

    @Override
    public int compareTo(PopcornBox other) {
        return expDate.compareTo(other.expDate);
    }

    @Override
    public String toString() {
        return super.toString() + " expiration date: " + expDate
                + " caramel: " + hasCaramel;
    }
}