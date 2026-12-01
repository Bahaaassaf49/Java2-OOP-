/**
 * TD_ref_memory - Exercise 4
 * State of the memory at the end of the execution:
 *
 *   STACK (main)                          HEAP
 *   ------------                          -------------------------------------------------
 *   cl1 ------------------------------->  C1 #K { x = 0 }
 *
 *   pl1 ------------------------------->  C3 #1 { tab = null }
 *
 *   pl2 ------------------------------->  C3 #2 { tab -> array A2 [ null | null | null ] }
 *
 *   pl3 ------------------------------->  C3 #3 { tab -> array A3 [ null | -> #K | -> #K ] }
 *
 * Explanations:
 *  - pl1 : a C3 object whose array was never created: tab = null.
 *  - pl2 : its array exists (3 cells) but all the cells are null.
 *  - pl3 : cells 1 and 2 both refer to the same C1 object as cl1 (#K); cell 0 is null.
 *  - There is only ONE C1 object in the whole program.
 */
class Ex34 {
    public static void main(String[] args) {
        C3 pl1, pl2, pl3;
        C1 cl1;
        cl1 = new C1(0);
        pl1 = new C3();
        pl2 = new C3();
        pl2.tab = new C1[3];
        pl3 = new C3();
        pl3.tab = new C1[3];
        pl3.tab[1] = cl1;
        pl3.tab[2] = cl1;

        // ----- Verification of the drawing -----
        System.out.println("pl1.tab = " + pl1.tab);
        System.out.println("pl2.tab.length = " + pl2.tab.length + ", pl2.tab[0] = " + pl2.tab[0]);
        System.out.println("pl3.tab[0] = " + pl3.tab[0]);
        System.out.println("pl3.tab[1] == cl1 ? " + (pl3.tab[1] == cl1));
        System.out.println("pl3.tab[2] == cl1 ? " + (pl3.tab[2] == cl1));
    }
}
