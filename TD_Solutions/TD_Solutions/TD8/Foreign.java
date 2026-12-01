/**
 * TD8 - Foreign student: a tax (percentage of the fees) is added.
 */
public class Foreign extends Student implements Taxable {

    private static double taxRate = 0.20;   // +20%

    public Foreign(String name, Major major) {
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
