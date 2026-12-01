public class Intervention {
    private String intervName;
    private double feesPerHour;

    public Intervention(String intervName, double feesPerHour) throws IllegalFeesException {
        if (feesPerHour < 0 || feesPerHour > 50)
            throw new IllegalFeesException("Illegal wage per hour: " + feesPerHour + " (must be in [0, 50])");
        this.intervName = intervName;
        this.feesPerHour = feesPerHour;
    }

    public String getIntervName() { return intervName; }
    public double getFeesPerHour() { return feesPerHour; }

    @Override
    public String toString() {
        return "Intervention: " + intervName + ", fees/hour: " + feesPerHour;
    }
}
