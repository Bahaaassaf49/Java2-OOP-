/**
 * TD2 - Exercise 2 : class Triangle
 * A triangle defined by 3 vertices of type Point.
 */
public class Triangle {

    /** Tolerance used when comparing side lengths (double values). */
    private static final double EPSILON = 1e-9;

    private Point a;
    private Point b;
    private Point c;

    /** Constructor: initializes the vertices (coordinates) of the triangle to zero. */
    public Triangle() {
        this.a = new Point();
        this.b = new Point();
        this.c = new Point();
    }

    /** SetTriangle: sets the coordinates of the 3 vertices, given by the user via keyboard. */
    public void setTriangle() {
        System.out.println("Vertex A:");
        a.setPoint();
        System.out.println("Vertex B:");
        b.setPoint();
        System.out.println("Vertex C:");
        c.setPoint();
    }

    /** SetTriangle (overload): sets the coordinates of the 3 vertices directly. */
    public void setTriangle(double ax, double ay, double bx, double by, double cx, double cy) {
        a.setX(ax);
        a.setY(ay);
        b.setX(bx);
        b.setY(by);
        c.setX(cx);
        c.setY(cy);
    }

    /** Display: displays the coordinates of the vertices on the screen. */
    public void display() {
        System.out.print("A -> ");
        a.display();
        System.out.print("B -> ");
        b.display();
        System.out.print("C -> ");
        c.display();
    }

    /** Translate: moves the 3 points of the triangle by (dx, dy). */
    public void translate(double dx, double dy) {
        a.translate(dx, dy);
        b.translate(dx, dy);
        c.translate(dx, dy);
    }

    // ----- Sides -----
    public double sideAB() {
        return a.distance(b);
    }

    public double sideBC() {
        return b.distance(c);
    }

    public double sideAC() {
        return a.distance(c);
    }

    /** Isosceles: true if at least two sides have the same length. */
    public boolean isosceles() {
        double ab = sideAB();
        double bc = sideBC();
        double ac = sideAC();
        return equal(ab, bc) || equal(ab, ac) || equal(bc, ac);
    }

    /** Equilateral: true if the three sides have the same length. */
    public boolean equilateral() {
        double ab = sideAB();
        return equal(ab, sideBC()) && equal(ab, sideAC());
    }

    /** Perimeter: sum of the three sides. */
    public double perimeter() {
        return sideAB() + sideBC() + sideAC();
    }

    private static boolean equal(double s1, double s2) {
        return Math.abs(s1 - s2) < EPSILON;
    }
}
