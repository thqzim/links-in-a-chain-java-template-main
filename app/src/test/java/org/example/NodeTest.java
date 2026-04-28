package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class NodeTest {
    @Test
    public void testSingleNodeStoresData() {
        Link gold = new Link("Gold");
        Node<Link> node = new Node<>(gold);

        assertEquals("Gold", node.getData().getMaterial());
        assertNull(node.next());
    }

    @Test
    public void testNodeLinksToNext() {
        Link gold = new Link("Gold");
        Node<Link> nodeOne = new Node<>(gold);

        Link silver = new Link("Silver");
        Node<Link> nodeTwo = new Node<>(silver, nodeOne);

        assertEquals(nodeTwo, nodeOne.next());
        assertEquals("Silver", nodeOne.next().getData().getMaterial());
    }
}
