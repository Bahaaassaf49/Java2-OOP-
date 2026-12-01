import java.util.Scanner;

/**
 * TD1 - Question 2
 * Write a program that checks if a given number is a multiple of 5.
 */
public class Q2_MultipleOf5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        if (number % 5 == 0) {
            System.out.println(number + " is a multiple of 5.");
        } else {
            System.out.println(number + " is NOT a multiple of 5.");
        }
    }
}
