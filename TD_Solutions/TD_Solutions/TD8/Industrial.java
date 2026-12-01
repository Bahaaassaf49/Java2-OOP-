/**
 * TD8 - Industrial major: an additional amount (a percentage of the fees) is added.
 */
public class Industrial extends Major {

    private double extraRate;   // e.g. 0.10 = +10%

    public Industrial(String name, double baseFee, double extraRate) {
        super(name, baseFee);
        this.extraRate = extraRate;
    }

    @Override
    public double calcMajorFees() {
        return getBaseFee() + getBaseFee() * extraRate;
    }
}
