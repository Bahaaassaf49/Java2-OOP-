class WaitingList {

    // A cell of the linked list
    private static class Node {
        Patient value;
        Node next;
        Node(Patient value) { this.value = value; }
    }

    private Node head;   // front of the queue (next patient to be treated)
    private Node tail;   // end of the queue (last arrived patient)

    public WaitingList() {
        head = null;
        tail = null;
    }

    public boolean EmptyQueue() {
        return head == null;
    }

    // enqueue: add at the END of the queue
    public void arrive(Patient p) {
        Node n = new Node(p);
        if (EmptyQueue()) {
            head = n;
            tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
    }

    // dequeue: remove from the HEAD of the queue
    public Patient takeChargeOfPatient() {
        if (EmptyQueue()) {
            System.out.println("The waiting list is empty.");
            return null;
        }
        Patient p = head.value;
        head = head.next;
        if (head == null) tail = null;   // the queue became empty
        return p;
    }

    public void displayWaitingList() {
        if (EmptyQueue()) {
            System.out.println("(waiting list is empty)");
            return;
        }
        for (Node cur = head; cur != null; cur = cur.next) {
            cur.value.display();
        }
    }

    // Q4: sort by age, DESCENDING (oldest at the head) - bubble sort on the values
    public void sort() {
        if (head == null || head.next == null) return;
        boolean swapped;
        do {
            swapped = false;
            for (Node cur = head; cur.next != null; cur = cur.next) {
                // if the current patient is younger than the next one -> swap them
                if (cur.value.compareTo(cur.next.value) < 0) {
                    Patient tmp = cur.value;
                    cur.value = cur.next.value;
                    cur.next.value = tmp;
                    swapped = true;
                }
            }
        } while (swapped);
    }
}
