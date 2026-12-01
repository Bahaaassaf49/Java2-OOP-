/**
 * TD4 - B) Test of Point and PointColor.
 */
public class TestTD4 {
    public static void main(String[] args) {

        // Several variables of type Point
        Point p1 = new Point();
        Point p2 = new Point();
        p2.setX(3);
        p2.setY(4);

        // Several variables of type PointColor
        PointColor pc1 = new PointColor();
        PointColor pc2 = new PointColor(1.5, 2.5, "red");
        PointColor pc3 = new PointColor(-2, 7, "blue");

        System.out.println("===== Point =====");
        p1.display();
        p2.display();

        System.out.println("\n===== PointColor =====");
        pc1.display();
        pc2.display();
        pc3.display();

        System.out.println("\n===== setColor / getClr / setClr =====");
        pc1.setColor("green");
        pc2.setClr("yellow");
        pc1.display();
        pc2.display();
        System.out.println("Color of pc3 = " + pc3.getClr());

        System.out.println("\n===== Inherited methods =====");
        pc2.translate(1, 1);
        System.out.print("pc2 after translate(1, 1): ");
        pc2.display();
        System.out.println("Distance pc1 -> pc3 = " + pc1.distance(pc3));

        System.out.println("\n===== Polymorphism: a Point variable referring to a PointColor =====");
        Point p = new PointColor(10, 20, "black");
        p.display();     // calls the redefined display() of PointColor
    }
}
