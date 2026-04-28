package org.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SinglyLinkedListTest {
    @Test
    public void testAppendToEmptyList() {
        SinglyLinkedList<Link> list = new SinglyLinkedList<>();
        list.append(new Link("Gold"));
        
        assertEquals(1, list.size());
        assertEquals("Gold", list.getHead().getData().getMaterial());
    }

    @Test
    public void testAppendMultiple() {
        SinglyLinkedList<Link> list = new SinglyLinkedList<>();
        
        list.append(new Link("Gold"));
        list.append(new Link("Silver"));
        list.append(new Link("Bronze"));

        assertEquals(3, list.size());
        assertEquals("Gold", list.getHead().getData().getMaterial());
        assertEquals("Silver", list.getHead().next().getData().getMaterial());
        assertEquals("Bronze", list.getHead().next().next().getData().getMaterial());
    }

    @Test
    public void testToString() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.append("A");
        list.append("B");
        list.append("C");
        assertEquals("A -> B -> C", list.toString());
    }
}
