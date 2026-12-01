package Exam2025;

public class Node {
    PopcornBox element;
    Node next;
    public Node(){
        this.element = null;
        this.next = null;
    }
    public Node(PopcornBox element){
        this.element = element;
        this.next = null;
    }
    public Node(PopcornBox element, Node next){
        this.element = element;
        this.next = next;
    }
    
}
