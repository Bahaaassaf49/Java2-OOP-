/**
 * TD8 - Domiciled resident: a tax (percentage of the fees) is added.
 */
public class Domiciled extends Resident implements Taxable {

    private static double taxRate = 0.10;   // +10%

    public Domiciled(String name, Major major) {
        super(name, major);
    }

    @Override
    public double calcTax() {
        return getMajor().calcMajorFees() * taxRate;
    }

    @Override
    public double calculateFees() {
        return getMajor().calcMajorFees() + calcTax();
    }
}
