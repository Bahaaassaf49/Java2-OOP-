/**
 * TD_ref_memory - Exercise 3
 * State of the memory at the end of the execution:
 *
 *   STACK (main)                          HEAP
 *   ------------                          -------------------------------------------------
 *   var ------------------------------->  C1 #V { x = 1 }
 *
 *   t1 --------------------------------> array T1 [ -> #O1 | -> #O2 | -> #O3 ]
 *                                         C1 #O1 { x = 0 }
 *                                         C1 #O2 { x = 1 }
 *                                         C1 #O3 { x = 0 }
 *
 *   t2 ---+----------------------------> array T2 [ -> #V | -> #V | -> #V ]
 *   t3 ---+
 *
 *                                         array T3 [ null | null | null ]
 *                                         (the array first created for t3: nobody points
 *                                          to it any more -> garbage collector)
 *
 * Explanations:
 *  - t1 : 3 different C1 objects (#O1, #O2, #O3); t1[1].x = 1 only changes #O2.
 *  - t2 : the 3 elements are the SAME object as var (#V), so t2[1].x = 1 changes #V:
 *         var.x, t2[0].x, t2[1].x and t2[2].x are all equal to 1.
 *  - t3 = t2 : t3 now refers to array T2 (alias of t2); the array originally created
 *         for t3 is lost.
 */
class Ex33 {
    public static void main(String[] args) {
        C1[] t1, t2, t3;
        C1 var = new C1(0);
        t1 = new C1[3];
        t2 = new C1[3];
        t3 = new C1[3];
        for (int i = 0; i < t1.length; i++) {
            t1[i] = new C1(0);
            t2[i] = var;
        }
        t1[1].x = 1;
        t2[1].x = 1;
        t3 = t2;

        // ----- Verification of the drawing -----
        System.out.println("t1[0].x = " + t1[0].x + ", t1[1].x = " + t1[1].x + ", t1[2].x = " + t1[2].x);
        System.out.println("var.x = " + var.x + "   (changed through t2[1].x = 1)");
        System.out.println("t2[0] == var ? " + (t2[0] == var) + " | t2[1] == var ? " + (t2[1] == var)
                + " | t2[2] == var ? " + (t2[2] == var));
        System.out.println("t3 == t2 ? " + (t3 == t2) + "   (same array)");
    }
}
