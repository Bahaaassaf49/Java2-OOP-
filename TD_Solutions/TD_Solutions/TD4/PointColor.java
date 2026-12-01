/**
 * TD4 - A) class PointColor, derived from Point.
 * Additional data member: String clr (the color of the point).
 */
public class PointColor extends Point {

    private String clr;

    /** Default constructor: point (0, 0) with no color yet. */
    public PointColor() {
        super();
        this.clr = "none";
    }

    /** Constructor that sets the details: coordinates and color. */
    public PointColor(double x, double y, String clr) {
        super();              // coordinates start at zero (Point's constructor)
        setX(x);
        setY(y);
        this.clr = clr;
    }

    /** Accessor for the additional attribute clr. */
    public String getClr() {
        return clr;
    }

    /** Mutator for the additional attribute clr. */
    public void setClr(String clr) {
        this.clr = clr;
    }

    /** setColor(String col): sets the color of a PointColor object. */
    public void setColor(String col) {
        setClr(col);
    }

    /** Display (redefined): displays the coordinates AND the color. */
    @Override
    public void display() {
        System.out.println("PointColor(" + getX() + ", " + getY() + ") color = " + clr);
    }
}
