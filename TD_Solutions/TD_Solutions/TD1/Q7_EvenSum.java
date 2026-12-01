import java.util.Scanner;

/**
 * TD1 - Question 7
 * Fills an array of N integers and displays the sum of its even numbers.
 */
public class Q7_EvenSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            System.out.print("Enter the size N of the array (N > 0): ");
            n = sc.nextInt();
        } while (n <= 0);

        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("array[" + i + "] = ");
            array[i] = sc.nextInt();
        }

        int sumEven = 0;
        for (int value : array) {
            if (value % 2 == 0) {
                sumEven += value;
            }
        }

        System.out.println("The sum of the even numbers is: " + sumEven);
    }
}
