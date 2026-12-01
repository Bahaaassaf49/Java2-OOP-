/**
 * TD2 - Test class for Point (Exercise 1) and Triangle (Exercise 2).
 */
public class TestTD2 {
    public static void main(String[] args) {

        // ================= Exercise 1 : Point =================
        System.out.println("===== Exercise 1 : Point =====");
        Point p1 = new Point();            // (0, 0)
        Point p2 = new Point();
        Point p3 = new Point();

        System.out.println("Enter the coordinates of p2:");
        p2.setPoint();                     // from keyboard
        p3.setX(3);                        // using the setters
        p3.setY(4);

        System.out.print("p1 = ");
        p1.display();
        System.out.print("p2 = ");
        p2.display();
        System.out.print("p3 = ");
        p3.display();

        System.out.println("Distance p1 -> p3 = " + p1.distance(p3));   // 5.0
        System.out.println("Distance p2 -> p3 = " + p2.distance(p3));

        p3.translate(2, -1);
        System.out.print("p3 after translate(2, -1) = ");
        p3.display();

        // ================= Exercise 2 : Triangle =================
        System.out.println("\n===== Exercise 2 : Triangle =====");
        Triangle t1 = new Triangle();
        Triangle t2 = new Triangle();
        Triangle t3 = new Triangle();

        t1.setTriangle(0, 0, 4, 0, 2, 3);                  // isosceles
        t2.setTriangle(0, 0, 2, 0, 1, Math.sqrt(3));       // equilateral
        t3.setTriangle(0, 0, 3, 0, 0, 4);                  // right triangle 3-4-5 (scalene)

        Triangle[] triangles = {t1, t2, t3};
        for (int i = 0; i < triangles.length; i++) {
            Triangle t = triangles[i];
            System.out.println("\n--- Triangle t" + (i + 1) + " ---");
            t.display();
            System.out.println("AB = " + t.sideAB() + " | BC = " + t.sideBC() + " | AC = " + t.sideAC());
            System.out.println("Isosceles   : " + t.isosceles());
            System.out.println("Equilateral : " + t.equilateral());
            System.out.println("Perimeter   : " + t.perimeter());
        }

        // Which ones are isosceles / equilateral ?
        System.out.println("\n--- Summary ---");
        for (int i = 0; i < triangles.length; i++) {
            if (triangles[i].equilateral()) {
                System.out.println("t" + (i + 1) + " is equilateral.");
            } else if (triangles[i].isosceles()) {
                System.out.println("t" + (i + 1) + " is isosceles (but not equilateral).");
            } else {
                System.out.println("t" + (i + 1) + " is neither isosceles nor equilateral.");
            }
        }

        // Translate
        t1.translate(1, 1);
        System.out.println("\nt1 after translate(1, 1):");
        t1.display();

        // Optional: set a triangle from the keyboard
        System.out.println("\nNow enter the 3 vertices of a new triangle:");
        Triangle t4 = new Triangle();
        t4.setTriangle();
        t4.display();
        System.out.println("Perimeter = " + t4.perimeter());
    }
}
