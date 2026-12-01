// ===================== Exercise 3 : String and recursion =====================
public class Exercise3 {

    // Counts the occurrences of character c in String s (recursively)
    public static int count(char c, String s) {
        if (s.isEmpty()) {
            return 0;                                   // base case
        }
        int first = (s.charAt(0) == c) ? 1 : 0;         // does the first char match?
        return first + count(c, s.substring(1));        // + the count in the rest
    }

    // true if the number of '{' equals the number of '}'
    public static boolean balanced(String s) {
        return count('{', s) == count('}', s);
    }

    public static void main(String[] args) {
        System.out.println(count('a', "banana"));              // 3
        System.out.println(balanced("{ a { b } c }"));         // true
        System.out.println(balanced("{ { }"));                 // false
        System.out.println(balanced("no braces"));             // true (0 == 0)
    }
}
