/**
 * TD8 - abstract class Major
 * Each major has its own tuition fee (baseFee), the same for all the years of the major.
 */
public abstract class Major {

    private String name;
    private double baseFee;

    public Major(String name, double baseFee) {
        this.name = name;
        this.baseFee = baseFee;
    }

    public String getName() {
        return name;
    }

    /** By default the fees of a major are its base fee (used as is by Office majors). */
    public double calcMajorFees() {
        return baseFee;
    }

    protected double getBaseFee() {
        return baseFee;
    }
}
