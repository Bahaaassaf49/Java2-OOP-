import java.util.Scanner;

/**
 * TD1 - Question 8 : Palindrome
 * a. A method that checks whether a passed string is a palindrome
 *    (a word, phrase or sequence that reads the same backward as forward,
 *    e.g. "madam" or "nurses run").
 * b. The method is tested in the main method.
 */
public class Q8_Palindrome {

    /**
     * a. Spaces, punctuation and letter case are ignored,
     *    so "nurses run" and "Madam" are both palindromes.
     */
    public static boolean isPalindrome(String s) {
        // keep only letters and digits, in lower case
        String cleaned = s.toLowerCase().replaceAll("[^\\p{L}\\p{Nd}]", "");

        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /** b. Test the method. */
    public static void main(String[] args) {
        // fixed tests
        String[] tests = {"madam", "nurses run", "Java", "A man a plan a canal Panama", "hello"};
        for (String t : tests) {
            System.out.println("\"" + t + "\" -> " + (isPalindrome(t) ? "palindrome" : "NOT a palindrome"));
        }

        // user test
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter a word or phrase to test: ");
        String input = sc.nextLine();
        System.out.println("\"" + input + "\" -> "
                + (isPalindrome(input) ? "palindrome" : "NOT a palindrome"));
    }
}
