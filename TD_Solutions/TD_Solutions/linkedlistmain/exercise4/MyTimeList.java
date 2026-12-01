// The linked list (the "LinkedList" class of the course) with its cells
class MyTimeList {

    private static class ElementList {          // the cell (Node)
        MyTime value;
        ElementList next;
        ElementList(MyTime value) { this.value = value; }
    }

    private ElementList head;

    // helper: add at the end of the list
    public void add(MyTime t) {
        ElementList n = new ElementList(t);
        if (head == null) {
            head = n;
        } else {
            ElementList cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = n;
        }
    }

    public void display() {
        for (ElementList cur = head; cur != null; cur = cur.next) {
            System.out.print(cur.value + " -> ");
        }
        System.out.println("null");
    }

    // b) number of nodes whose time is between 8:00:00 and 11:00:00 (both included)
    public int countMorning() {
        MyTime from = new MyTime(8, 0, 0);
        MyTime to   = new MyTime(11, 0, 0);
        int count = 0;
        for (ElementList cur = head; cur != null; cur = cur.next) {
            if (cur.value.compareTo(from) >= 0 && cur.value.compareTo(to) <= 0) {
                count++;
            }
        }
        return count;
    }

    // c) delete ALL the nodes containing 9:45 (i.e. 9:45:00)
    public void deleteNineFortyFive() {
        MyTime target = new MyTime(9, 45, 0);

        // 1) delete the matching nodes at the head
        while (head != null && head.value.compareTo(target) == 0) {
            head = head.next;
        }
        // 2) delete the matching nodes in the rest of the list
        ElementList cur = head;
        while (cur != null && cur.next != null) {
            if (cur.next.value.compareTo(target) == 0) {
                cur.next = cur.next.next;       // skip the node
            } else {
                cur = cur.next;
            }
        }
    }
}
