/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package linkedlistmain;

/**
 *
 * @author Admin
 */




public class Node {

    private String name;
    private Node next;

    public Node(String name, Node next) {
        this.name = name;
        this.next = next;
    }

    public Node(String name) {
        this.name = name;
        this.next = null;
    }

    public Node() {
        this.name = null;
        this.next = null;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    public String getName() {
        return name;
    }

    public Node getNext() {
        return next;
    }

    // Keeping your original method names
    public void SetNext(Node next) {
        this.next = next;
    }

    public String getname() {
        return name;
    }
}
