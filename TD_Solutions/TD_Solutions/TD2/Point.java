import java.util.Locale;
import java.util.Scanner;

/**
 * TD2 - Exercise 1 : class Point
 * A point defined by 2 private double coordinates.
 */
public class Point {

    /** One shared Scanner for all keyboard input of the project. */
    static final Scanner KEYBOARD = new Scanner(System.in).useLocale(Locale.US);

    private double x;
    private double y;

    /** Constructor: initializes the coordinates of the point at zero. */
    public Point() {
        this.x = 0;
        this.y = 0;
    }

    // ----- Getters and setters -----
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    /** SetPoint: sets the coordinates of the point, given by the user via keyboard. */
    public void setPoint() {
        System.out.print("  x = ");
        this.x = KEYBOARD.nextDouble();
        System.out.print("  y = ");
        this.y = KEYBOARD.nextDouble();
    }

    /** Display: displays the point's coordinates on the screen. */
    public void display() {
        System.out.println("Point(" + x + ", " + y + ")");
    }

    /** Translate: moves the point by the two double parameters (dx, dy). */
    public void translate(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    /** Distance: returns the distance between this point and a second point. */
    public double distance(Point other) {
        double dx = other.x - this.x;
        double dy = other.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
