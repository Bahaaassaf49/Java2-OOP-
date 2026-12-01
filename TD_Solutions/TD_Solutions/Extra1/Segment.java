/**
 * Extra 1 - class Segment (implemented from the UML diagram).
 * A segment is defined by a name and two points A(abscissaA, ordinateA) and B(abscissaB, ordinateB).
 */
public class Segment {

    private String name;
    private double abscissaA;   // default is 0
    private double abscissaB;   // default is 0
    private double ordinateA;   // default is 0
    private double ordinateB;   // default is 0

    /** Default constructor: both points at (0, 0). */
    public Segment() {
        this.name = "";
        this.abscissaA = 0;
        this.abscissaB = 0;
        this.ordinateA = 0;
        this.ordinateB = 0;
    }

    /** Constructor with the name of the segment and the coordinates of its 2 points. */
    public Segment(String SegName, double xA, double yA, double xB, double yB) {
        this.name = SegName;
        this.abscissaA = xA;
        this.ordinateA = yA;
        this.abscissaB = xB;
        this.ordinateB = yB;
    }

    /** Distance = sqrt((xB - xA)^2 + (yB - yA)^2) */
    public double getDistance() {
        double dx = abscissaB - abscissaA;
        double dy = ordinateB - ordinateA;
        return Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Slope = (yB - yA) / (xB - xA).
     * For a vertical segment (xA == xB) the slope is infinite: Double.POSITIVE_INFINITY is returned.
     */
    public double getSlope() {
        if (abscissaB == abscissaA) {
            return Double.POSITIVE_INFINITY;
        }
        return (ordinateB - ordinateA) / (abscissaB - abscissaA);
    }

    /**
     * Prints the information of the segment:
     *   AB
     *   Point 1 of coordinate (3.4,2.8)
     *   Point 2 of coordinate (2.4,5.7)
     */
    public void printInfo() {
        System.out.println(name);
        System.out.println("Point 1 of coordinate (" + abscissaA + "," + ordinateA + ")");
        System.out.println("Point 2 of coordinate (" + abscissaB + "," + ordinateB + ")");
    }

    /**
     * Changes the values of the first point if point = 'A',
     * and the values of the second point if point = 'B'.
     */
    public void changePointValue(char point, double x, double y) {
        char p = Character.toUpperCase(point);
        if (p == 'A') {
            abscissaA = x;
            ordinateA = y;
        } else if (p == 'B') {
            abscissaB = x;
            ordinateB = y;
        } else {
            System.out.println("Invalid point '" + point + "': use 'A' or 'B'.");
        }
    }

    /** Returns false when the 2 points of the segment are similar (same coordinates). */
    public boolean isSegment() {
        return !(abscissaA == abscissaB && ordinateA == ordinateB);
    }
}
