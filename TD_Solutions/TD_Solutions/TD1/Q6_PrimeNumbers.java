/**
 * TD1 - Question 6 : Prime numbers
 * a. A method that checks whether a number is prime.
 * b. A program that displays all prime numbers between 1 and 200.
 */
public class Q6_PrimeNumbers {

    /** a. A prime is a natural number > 1 whose only positive divisors are 1 and itself. */
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /** b. Display all prime numbers between 1 and 200. */
    public static void main(String[] args) {
        System.out.println("Prime numbers between 1 and 200:");
        int count = 0;
        for (int n = 1; n <= 200; n++) {
            if (isPrime(n)) {
                System.out.print(n + " ");
                count++;
            }
        }
        System.out.println();
        System.out.println("Total: " + count + " prime numbers.");
    }
}
