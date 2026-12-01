/**
 * TD5 - B) class BirthdayCake : a Cake with additional attributes
 * nbCandles (number of candles) and nameOnCake (name written on the cake).
 */
public class BirthdayCake extends Cake {

    /** Price of one candle: 0.05$ */
    private static final double CANDLE_PRICE = 0.05;

    private int nbCandles;
    private String nameOnCake;

    /** Constructor. */
    public BirthdayCake(double price, String description, int nbCandles, String nameOnCake) {
        super(price, description);
        this.nbCandles = nbCandles;
        this.nameOnCake = nameOnCake;
    }

    // ----- Accessors and mutators of the additional attributes -----
    public int getNbCandles() {
        return nbCandles;
    }

    public void setNbCandles(int nbCandles) {
        this.nbCandles = nbCandles;
    }

    public String getNameOnCake() {
        return nameOnCake;
    }

    public void setNameOnCake(String nameOnCake) {
        this.nameOnCake = nameOnCake;
    }

    /**
     * Redefinition of getPrice(): the price of a birthday cake equals
     * 110% of the cake price + the price of the candles (0.05$ per candle).
     */
    @Override
    public double getPrice() {
        return 1.10 * super.getPrice() + CANDLE_PRICE * nbCandles;
    }

    /** Returns in a string all the information of the birthday cake. */
    @Override
    public String toString() {
        // super.toString() already uses getPrice(), which is the redefined one
        return "Birthday" + super.toString()
                + " + [candles = " + nbCandles + ", name on cake = " + nameOnCake + "]";
    }
}
