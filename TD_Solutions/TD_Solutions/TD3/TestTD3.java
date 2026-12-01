/**
 * TD3 - Test class for Laptop.
 */
public class TestTD3 {
    public static void main(String[] args) {
        Laptop l1 = new Laptop("Dell XPS 13", 2023, 1200);
        Laptop l2 = new Laptop("HP Pavilion", 2022, 850.5);
        Laptop l3 = new Laptop("Lenovo ThinkPad", 2023, 1200);

        System.out.println("===== display() =====");
        l1.display();
        l2.display();
        l3.display();

        System.out.println("\n===== toString() =====");
        System.out.println(l1.toString());

        System.out.println("\n===== comparePrice() =====");
        compareAndPrint(l1, l2);
        compareAndPrint(l2, l1);
        compareAndPrint(l1, l3);

        System.out.println("\n===== setters / getters =====");
        l2.setP(999.99);
        l2.setY(2024);
        l2.setM("HP Pavilion Plus");
        System.out.println("After modification: " + l2);
        System.out.println("Model : " + l2.getM());
        System.out.println("Year  : " + l2.getY());
        System.out.println("Price : " + l2.getP());
    }

    private static void compareAndPrint(Laptop a, Laptop b) {
        int result = a.comparePrice(b);
        if (result < 0) {
            System.out.println(a.getM() + " is cheaper than " + b.getM());
        } else if (result > 0) {
            System.out.println(a.getM() + " is more expensive than " + b.getM());
        } else {
            System.out.println(a.getM() + " and " + b.getM() + " have the same price");
        }
    }
}
