/**
 * TD_ref_memory - Exercise 2
 * State of the memory at the end of the execution:
 *
 *   STACK (main)                          HEAP
 *   ------------                          -------------------------------------------------
 *   var1 ------------------------------>  C1 #A { x = 0 }
 *   var2 ------------------------------>  C1 #B { x = 1 }
 *   var3   (not initialized)
 *   cou1   (not initialized)
 *
 *   cou2 ------------------------------>  C2 #a { premier = null , second = null }
 *
 *   cou3 ---+-------------------------->  C2 #b { premier -> #A  , second -> #B }
 *   cou5 ---+
 *
 *   cou4 ------------------------------>  C2 #c { premier -> #A  , second -> #A }
 *
 *   cou6 ------------------------------>  C2 #d { premier -> #A  , second -> #C }
 *                                         C1 #C { x = 2 }   (only reachable through cou6.second)
 *
 * In words:
 *   C1 objects (3) : #A (x=0) <- var1 ; #B (x=1) <- var2 ; #C (x=2) <- cou6.second
 *   C2 objects (4) : #a <- cou2 ; #b <- cou3 and cou5 ; #c <- cou4 ; #d <- cou6
 *   - cou2 : premier and second are null (never assigned).
 *   - cou3 : premier -> #A (var1), second -> #B (var2).
 *   - cou4 : premier AND second both -> #A (the same object twice).
 *   - cou5 = cou3 : cou5 and cou3 are two names for the same C2 object #b.
 *   - cou6 : premier -> #A, second -> a new C1(2) that has no other name (#C).
 *   - var3 and cou1 are declared but never given a value.
 */
class Ex32 {
    public static void main(String[] args) {
        C1 var1, var2, var3;
        C2 cou1, cou2, cou3, cou4, cou5, cou6;
        var1 = new C1(0);
        var2 = new C1(1);
        cou2 = new C2();
        cou3 = new C2();
        cou4 = new C2();

        cou6 = new C2();
        cou3.premier = var1;
        cou3.second = var2;
        cou4.premier = var1;
        cou4.second = var1;
        cou5 = cou3;
        cou6.premier = var1;
        cou6.second = new C1(2);

        // ----- Verification of the drawing -----
        System.out.println("cou2.premier = " + cou2.premier + ", cou2.second = " + cou2.second);
        System.out.println("cou3.premier == var1 ? " + (cou3.premier == var1));
        System.out.println("cou3.second  == var2 ? " + (cou3.second == var2));
        System.out.println("cou4.premier == cou4.second ? " + (cou4.premier == cou4.second)
                + "   (both are var1's object)");
        System.out.println("cou5 == cou3 ? " + (cou5 == cou3) + "   (same C2 object)");
        System.out.println("cou6.premier == var1 ? " + (cou6.premier == var1));
        System.out.println("cou6.second.x = " + cou6.second.x + "   (an object only reachable through cou6)");
    }
}
