import java.util.Locale;
import java.util.Scanner;

/**
 * TD1 - Question 4
 * Calculates the perimeter and the area of a square.
 * The side length is given by the user. Negative values are not permitted.
 */
public class Q4_Square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        double side;
        do {
            System.out.print("Enter the side length of the square (must not be negative): ");
            side = sc.nextDouble();
            if (side < 0) {
                System.out.println("Negative values are not permitted. Try again.");
            }
        } while (side < 0);

        double perimeter = 4 * side;
        double area = side * side;

        System.out.println("Perimeter = " + perimeter);
        System.out.println("Area      = " + area);
    }
}
