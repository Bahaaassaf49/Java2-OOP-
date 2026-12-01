package Exam2025;

public class popcornMain {
    public static void main(String[] args) {
        PopcornBox p1 = null;
        try {
            p1 = new PopcornBox('S', 120, "2020-08-10", true);
        } catch (NegativePriceExceptions ex) {
            System.out.println("Warning price is negative" + ex.getMessage());
        } catch (InvalidSizeException es) {
            System.out.println("Warning size is invalid" + es.getMessage());
        }
        try {
            PopcornBox p2 = new PopcornBox('L', 120, "2020-08-10", false);
            PopcornBox p3 = new PopcornBox('V', 110, "2020-08-10", true);
            PopcornBox p4 = new PopcornBox('M', 50, "2020-08-10", false);
            if (p1 != null) {
                System.out.println(p1.toString());
            }
            System.out.println(p4.getFinalPrice());
        } catch (NegativePriceExceptions ex) {
            System.out.println("Warning price is negative" + ex.getMessage());
        } catch (InvalidSizeException es) {
            System.out.println("Warning size is invalid" + es.getMessage());
        }
    }
}