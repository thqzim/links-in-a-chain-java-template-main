package org.example;

public class App {
    public static void main(String[] args) {
        Link gold = new Link("Gold");
        Node<Link> nodeOne = new Node<>(gold);

        Link silver = new Link("Silver");
        Node<Link> nodeTwo = new Node<>(silver, nodeOne);

        Link bronze = new Link("Bronze");
        Node<Link> nodeThree = new Node<>(bronze, nodeTwo);

        Node<Link> retrievedTwo = nodeOne.next();
        Node<Link> retrievedThree = nodeTwo.next();

        System.out.println(retrievedTwo.getData().getMaterial());
        System.out.println(retrievedThree.getData().getMaterial());
    }
}