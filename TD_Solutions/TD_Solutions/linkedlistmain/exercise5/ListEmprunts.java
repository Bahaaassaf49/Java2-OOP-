// The linked list of borrowing transactions
class ListEmprunts {
    private ElementListe head;

    // helper: add at the end
    public void add(EmpruntNB e) {
        ElementListe n = new ElementListe(e);
        if (head == null) {
            head = n;
        } else {
            ElementListe cur = head;
            while (cur.getNext() != null) cur = cur.getNext();
            cur.setNext(n);
        }
    }

    public void display() {
        for (ElementListe cur = head; cur != null; cur = cur.getNext()) {
            System.out.println(cur.getValue());
        }
    }

    // 2.b iterative: total number of borrowings
    public int totalIterative() {
        int total = 0;
        for (ElementListe cur = head; cur != null; cur = cur.getNext()) {
            total += cur.getValue().getNumberOfBorrows();
        }
        return total;
    }

    // 2.b recursive: total number of borrowings
    public int totalRecursive() {
        return totalRecursive(head);
    }

    private int totalRecursive(ElementListe cell) {
        if (cell == null) {
            return 0;                                                    // base case: end of list
        }
        return cell.getValue().getNumberOfBorrows() + totalRecursive(cell.getNext());
    }

    // 2.c title of the book with the maximum number of borrowings
    public String titleOfMostBorrowed() {
        if (head == null) return null;
        ElementListe best = head;
        for (ElementListe cur = head.getNext(); cur != null; cur = cur.getNext()) {
            if (cur.getValue().getNumberOfBorrows() > best.getValue().getNumberOfBorrows()) {
                best = cur;
            }
        }
        return best.getValue().getBookTitle();
    }

    // 2.d search a book by title -> returns the reference (cell), or null if not found
    public ElementListe search(String title) {
        for (ElementListe cur = head; cur != null; cur = cur.getNext()) {
            if (cur.getValue().getBookTitle().equals(title)) {
                return cur;
            }
        }
        return null;
    }

    // 2.e increment the number of borrowings of a given book (uses search)
    public boolean incrementBorrows(String title) {
        ElementListe cell = search(title);
        if (cell == null) {
            return false;                                                // book not found
        }
        EmpruntNB e = cell.getValue();
        e.setNumberOfBorrows(e.getNumberOfBorrows() + 1);
        return true;
    }
}
