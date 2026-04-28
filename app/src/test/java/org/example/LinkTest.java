package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LinkTest {

    @Test
    public void testMaterialStoredCorrectly() {
        Link l = new Link("Gold");
        assertEquals("Gold", l.getMaterial());
    }
}
