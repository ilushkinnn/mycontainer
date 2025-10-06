package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContainerTest {

    @Test
    void testAddAndGet() {
        Container<String> container = new Container<>();
        container.add("Hello");
        container.add("World");
        assertEquals("Hello", container.get(0));
        assertEquals("World", container.get(1));
    }

    @Test
    void testRemove() {
        Container<Integer> container = new Container<>();
        container.add(1);
        container.add(2);
        container.add(3);
        container.remove(1);
        assertEquals(2, container.size());
        assertEquals(3, container.get(1));
    }

    @Test
    void testOutOfBounds() {
        Container<Integer> container = new Container<>();
        assertThrows(IndexOutOfBoundsException.class, () -> container.get(0));
    }
}
