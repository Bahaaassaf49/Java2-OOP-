/**
 * TD8 - Citizen resident: a discount (percentage of the fees) is deducted.
 */
public class Citizen extends Resident implements Discountable {

    private static double discRate = 0.15;  // -15%

    public Citizen(String name, Major major) {
        super(name, major);
    }

    @Override
    public double calcDiscount() {
        return getMajor().calcMajorFees() * discRate;
    }

    @Override
    public double calculateFees() {
        return getMajor().calcMajorFees() - calcDiscount();
    }
}
