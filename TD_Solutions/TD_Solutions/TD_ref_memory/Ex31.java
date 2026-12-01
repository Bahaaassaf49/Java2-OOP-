import java.util.Arrays;

/**
 * TD_ref_memory - Exercise 1
 * State of the memory at the end of the execution:
 *
 *   STACK (main)                          HEAP
 *   -------------                         ----------------------------------
 *   t1 : not initialized (no value, not even null)
 *
 *   t2 ---------------------------------> array #1   [ 0 |  0 |  0 |  0 ]
 *
 *   t3 ---------------------------------> array #2   [10 | 11 | 12 | 13 ]
 *
 *   t4 ---------------------+-----------> array #3   [10 | 11 | 12 | 13 ]
 *   t5 ---------------------+
 *
 * Explanations:
 *  - t2 is a new array that has never been filled: all its elements are 0.
 *  - t3 and t4 are two DIFFERENT arrays that contain the same values (10, 11, 12, 13).
 *  - t5 = t4 copies the REFERENCE, not the array: t4 and t5 point to the same array #3
 *    (an alias), so t4 == t5 is true but t3 == t4 is false.
 *  - The loop variable i no longer exists after the loop.
 */
class Ex31 {
    public static void main(String[] args) {
        int[] t1, t2, t3, t4, t5;
        t2 = new int[4];
        t3 = new int[4];
        t4 = new int[4];
        for (int i = 0; i < t3.length; i++) {
            t3[i] = 10 + i;
            t4[i] = 10 + i;
        }
        t5 = t4;

        // ----- Verification of the drawing -----
        System.out.println("t2 = " + Arrays.toString(t2));
        System.out.println("t3 = " + Arrays.toString(t3));
        System.out.println("t4 = " + Arrays.toString(t4));
        System.out.println("t5 = " + Arrays.toString(t5));
        System.out.println("t3 == t4 ? " + (t3 == t4) + "   (different arrays, same content)");
        System.out.println("t4 == t5 ? " + (t4 == t5) + "    (same array: t5 is an alias of t4)");
    }
}
