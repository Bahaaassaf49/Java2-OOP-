package linkedlistmain;

/**
 * Singly linked list of Node objects.
 * 'first' is a head (dummy) node: first.getNext() is the first real element.
 */
public class Linkedlist {

    Node first = new Node();

    public boolean isEmpty() {
        return first.getNext() == null;
    }

    // Adds a node at the end of the list.
    public void addNode(Node n) {
        Node current = first;
        while (current.getNext() != null) {
            current = current.getNext();
        }
        current.setNext(n);
    }

    public int size() {
        int count = 0;
        Node current = first.getNext();
        while (current != null) {
            count++;
            current = current.getNext();
        }
        return count;
    }

    public boolean isPresent(String name) {
        Node current = first.getNext();
        while (current != null) {
            if (name.equals(current.getName())) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }
}
