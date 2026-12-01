import java.util.Locale;
import java.util.Scanner;

/**
 * TD1 - Question 5 : Calculator
 * 1 : Sum, 2 : Difference, 3 : Product, 4 : Division
 * of two values given by the user.
 */
public class Q5_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("===== Calculator =====");
        System.out.println("1 : Sum");
        System.out.println("2 : Difference");
        System.out.println("3 : Product");
        System.out.println("4 : Division");
        System.out.print("Your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter the first value : ");
        double a = sc.nextDouble();
        System.out.print("Enter the second value: ");
        double b = sc.nextDouble();

        switch (choice) {
            case 1:
                System.out.println(a + " + " + b + " = " + (a + b));
                break;
            case 2:
                System.out.println(a + " - " + b + " = " + (a - b));
                break;
            case 3:
                System.out.println(a + " * " + b + " = " + (a * b));
                break;
            case 4:
                if (b == 0) {
                    System.out.println("Error: division by zero is not allowed.");
                } else {
                    System.out.println(a + " / " + b + " = " + (a / b));
                }
                break;
            default:
                System.out.println("Invalid choice. Please choose 1, 2, 3 or 4.");
        }
    }
}
