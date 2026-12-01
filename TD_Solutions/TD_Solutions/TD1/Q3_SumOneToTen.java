/**
 * TD1 - Question 3
 * Write a program that displays the sum of all integers between 1 and 10.
 */
public class Q3_SumOneToTen {
    public static void main(String[] args) {
        int sum = 0;

        for (int i = 1; i <= 10; i++) {
            sum += i;
        }

        System.out.println("The sum of all integers between 1 and 10 is: " + sum);
    }
}
