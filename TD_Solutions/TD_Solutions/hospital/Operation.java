public class Operation {
    private String operName;
    private double operFees;

    public Operation(String operName, double operFees) throws IllegalFeesException {
        if (operFees < 0 || operFees > 5000)
            throw new IllegalFeesException("Illegal operation fees: " + operFees + " (must be in [0, 5000])");
        this.operName = operName;
        this.operFees = operFees;
    }

    public String getOperName() { return operName; }
    public double getOperFees() { return operFees; }

    @Override
    public String toString() {
        return "Operation: " + operName + ", fees: " + operFees;
    }
}
