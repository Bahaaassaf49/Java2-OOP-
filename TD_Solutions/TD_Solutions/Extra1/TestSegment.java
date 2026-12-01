import java.util.Locale;
import java.util.Scanner;

/**
 * Extra 1 - Driver class to test the class Segment.
 */
public class TestSegment {

    private static final double EPSILON = 1e-9;
    private static final Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    /** Reads a double from the keyboard (accepts "3.4" as well as "3,4"). */
    private static double readDouble(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
    }

    private static boolean sameValue(double a, double b) {
        return a == b || Math.abs(a - b) < EPSILON;   // a == b also covers infinity == infinity
    }

    private static boolean isInfinite(double v) {
        return Double.isInfinite(v);
    }

    public static void main(String[] args) {

        // a. Array of 2 Segment objects: names and coordinates given by the user
        Segment[] seg = new Segment[2];
        for (int i = 0; i < seg.length; i++) {
            System.out.println("--- Segment " + (i + 1) + " ---");
            System.out.print("Name (e.g. AB): ");
            String name = sc.nextLine().trim();
            double xA = readDouble("xA = ");
            double yA = readDouble("yA = ");
            double xB = readDouble("xB = ");
            double yB = readDouble("yB = ");
            seg[i] = new Segment(name, xA, yA, xB, yB);
        }

        // b. Is the first entered segment a well-defined segment ?
        System.out.println();
        if (seg[0].isSegment()) {
            System.out.println("The first entered segment is a well-defined segment.");
        } else {
            System.out.println("The first entered segment is NOT a segment (its 2 points are similar).");
        }

        // c. Distances
        double d1 = seg[0].getDistance();
        double d2 = seg[1].getDistance();
        System.out.println("\nDistance 1 = " + d1);
        System.out.println("Distance 2 = " + d2);
        if (sameValue(d1, d2)) {
            System.out.println("The 2 segments have the same distance.");
        } else {
            System.out.println("The 2 segments have different distances.");
        }

        // d. Slopes and disposition of the segments
        if (seg[0].isSegment() && seg[1].isSegment()) {
            double s1 = seg[0].getSlope();
            double s2 = seg[1].getSlope();
            System.out.println("\nSlope 1 = " + s1);
            System.out.println("Slope 2 = " + s2);

            boolean parallel = sameValue(s1, s2);
            // perpendicular: slope1 * slope2 = -1, or one vertical (infinite) and the other horizontal (0)
            boolean perpendicular = (!isInfinite(s1) && !isInfinite(s2) && Math.abs(s1 * s2 + 1) < EPSILON)
                    || (isInfinite(s1) && s2 == 0)
                    || (s1 == 0 && isInfinite(s2));

            if (parallel) {
                System.out.println("The 2 segments are parallel.");
            } else if (perpendicular) {
                System.out.println("The 2 segments are perpendicular.");
            } else {
                System.out.println("The 2 segments are secant.");
            }
        } else {
            System.out.println("\nSlopes cannot be compared: one of the segments is not a well-defined segment.");
        }

        // e. Change the first point of the first segment into (2.5, 5.2)
        seg[0].changePointValue('A', 2.5, 5.2);

        // f. Display the description of the 2 segments
        System.out.println("\n===== Description of the 2 segments =====");
        seg[0].printInfo();
        System.out.println();
        seg[1].printInfo();
    }
}
