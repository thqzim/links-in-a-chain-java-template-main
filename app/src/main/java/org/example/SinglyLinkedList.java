package org.example;

public class SinglyLinkedList<T> {
    
    private Node<T> head;

    public SinglyLinkedList() {
        this.head = null;
    }

    public Node<T> getHead() {
        return head;
    }

    public void append(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            return;
        }

        Node<T> current = head;
        while (current.next() != null) {
            current = current.next();
        }

        current.setNext(newNode);
    }

    public int size() {
        int count = 0;
        Node<T> current = head;
        while (current != null) {
            count++;
            current = current.next();
        }
        return count;

    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<T> current = head;

        while (current != null) {
            sb.append(current.getData());
            if (current.next() != null) sb.append(" -> ");
            current = current.next();
        }
        return sb.toString();

    }
}
