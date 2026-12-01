public class Exercise1 {
    public static void main(String[] args) {
        WaitingList queue = new WaitingList();
        queue.arrive(new Patient("Ali", 30));
        queue.arrive(new Patient("Sara", 72));
        queue.arrive(new Patient("Omar", 8));
        queue.arrive(new Patient("Lina", 55));

        System.out.println("--- Waiting list (arrival order) ---");
        queue.displayWaitingList();

        System.out.println("\n--- Doctor takes charge of: ---");
        queue.takeChargeOfPatient().display();

        System.out.println("\n--- After sorting by age (descending) ---");
        queue.sort();
        queue.displayWaitingList();

        System.out.println("\nIs the queue empty? " + queue.EmptyQueue());
    }
}
