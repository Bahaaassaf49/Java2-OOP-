// ===================== Exercise 2 : The tired flea (recursion) =====================
public class Exercise2 {

    // distance(n) = 10 + 0.75 * distance(n-1)      distance(0) = 0
    // e.g. distance(3) = 10 + 0.75*(10 + 0.75*(10 + 0.75*0))
    public static double distance(int jumps) {
        if (jumps <= 0) {
            return 0;                       // base case: no jump, no distance
        }
        return 10 + 0.75 * distance(jumps - 1);
    }

    public static void main(String[] args) {
        System.out.println("Distance for 3 jumps  : " + distance(3) + " cm");   // 10 + 7.5 + 5.625 = 23.125
        System.out.println("Distance for 10 jumps : " + distance(10) + " cm");
    }
}
