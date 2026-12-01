public class Exercise5 {
    public static void main(String[] args) {
        ListEmprunts list = new ListEmprunts();
        list.add(new EmpruntNB("Java Basics", 12));
        list.add(new EmpruntNB("Data Structures", 25));
        list.add(new EmpruntNB("Networks", 7));

        list.display();
        System.out.println("Total (iterative): " + list.totalIterative());   // 44
        System.out.println("Total (recursive): " + list.totalRecursive());   // 44
        System.out.println("Most borrowed    : " + list.titleOfMostBorrowed());

        System.out.println("Search 'Networks': " + (list.search("Networks") != null ? "found" : "not found"));

        list.incrementBorrows("Networks");
        System.out.println("After incrementing 'Networks':");
        list.display();
    }
}
