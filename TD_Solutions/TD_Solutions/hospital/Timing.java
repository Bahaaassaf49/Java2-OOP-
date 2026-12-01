import java.util.Date;

public class Timing {
    private Date dt;
    private Intervention itv;
    private int fromHour;
    private int toHour;

    public Timing(Date dt, Intervention itv, int fromHour, int toHour) throws InvalidTimingException {
        if (toHour < fromHour)
            throw new InvalidTimingException("Invalid timing: end hour " + toHour + " < start hour " + fromHour);
        this.dt = dt;
        this.itv = itv;
        this.fromHour = fromHour;
        this.toHour = toHour;
    }

    /** Number of working hours of the intervention. */
    public int getHours() {
        return toHour - fromHour;
    }

    /** Fees of the intervention according to the number of working hours. */
    public double calcAmount() {
        return getHours() * itv.getFeesPerHour();
    }

    @Override
    public String toString() {
        return "Timing: " + dt + ", " + itv + ", from " + fromHour + "h to " + toHour + "h";
    }
}
