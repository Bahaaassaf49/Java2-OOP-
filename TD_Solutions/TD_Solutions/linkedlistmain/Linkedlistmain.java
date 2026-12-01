/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package linkedlistmain;

/**
 *
 * @author Admin
 */


public class Linkedlistmain {
    public static void main(String[] args) {

        Linkedlist l = new Linkedlist();

        System.out.println("Is the linked list is empty ?? " + l.isEmpty());

        Node n1 = new Node("Fadi");
        l.addNode(n1);

        System.out.println(l.first.getNext().getName());

        Node n2 = new Node("layla");
        l.addNode(n2);

        System.out.println(l.first.getNext().getNext().getName());

        System.out.println("the size of linked list is :" + l.size());

        System.out.println("Samira is present " + l.isPresent("Samira"));

        System.out.println("raso is present " + l.isPresent("raso"));
    }
}

