/**
 * TD5 - C) class Test
 * Creates two cakes c1, c2 and a birthday cake bc1 and displays them with their prices.
 */
public class Test {
    public static void main(String[] args) {
        Cake c1 = new Cake(10.0, "Chocolate cake");
        Cake c2 = new Cake(12.5, "Strawberry cake");
        BirthdayCake bc1 = new BirthdayCake(20.0, "Vanilla cake", 10, "Bahaa");

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(bc1);

        System.out.println();
        System.out.println("Price of c1  = " + c1.getPrice() + "$");
        System.out.println("Price of c2  = " + c2.getPrice() + "$");
        // 1.10 * 20 + 10 * 0.05 = 22.5
        System.out.println("Price of bc1 = " + bc1.getPrice() + "$");
    }
}
