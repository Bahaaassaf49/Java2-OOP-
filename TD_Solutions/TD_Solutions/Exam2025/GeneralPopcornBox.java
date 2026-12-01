
package Exam2025;

import Exam2025.NegativePriceExceptions.InvalidSizeException;

public abstract class GeneralPopcornBox {
    protected char size;
    protected double price;

    public GeneralPopcornBox(char size, double price) throws NegativePriceExceptions, InvalidSizeException {
        if (price < 0) {
            throw new NegativePriceExceptions("Price cannot be negative: " + price);
        } else {
            this.price = price;
        }

        if (size != 'S' && size != 'M' && size != 'L') {
            throw new InvalidSizeException(size + " Should be S or L or M");
        } else {
            this.size = size;
        }
    }

    public char getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }

    public void setsize(char size) throws InvalidSizeException {
        if (size != 'S' && size != 'M' && size != 'L') {
            throw new InvalidSizeException(size + " Should be S or L or M");
        } else {
            this.size = size;
        }
    }

    public void setPrice(double price) throws NegativePriceExceptions {
        if (price < 0) {
            throw new NegativePriceExceptions("Price cannot be negative: " + price);
        } else {
            this.price = price;
        }
    }

    public String toString() {
        return "popcorn box size: " + size + " price: " + price;
    }

    public abstract double calculatePrice();
}
