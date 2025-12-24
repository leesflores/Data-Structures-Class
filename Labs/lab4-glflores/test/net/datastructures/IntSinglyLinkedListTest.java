package net.datastructures;

import org.junit.Test;

import static org.junit.Assert.*;

public class IntSinglyLinkedListTest {

    @Test
    public void addSecond1Test() {
        IntSinglyLinkedList s = new IntSinglyLinkedList();
        s.addFirst(12);
        s.addSecond(7);
        // System.out.println(s);
        assertEquals(2, s.size());
        assertEquals(7, (int)s.last());
        assertEquals(12, (int)s.first());
    }

    @Test
    public void addSecond2Test() {
        IntSinglyLinkedList s = new IntSinglyLinkedList();
        s.addFirst(12);
        s.addFirst(7);
        s.addSecond(6);
        assertEquals(3, s.size());
        assertEquals(12, (int)s.last());
        assertEquals(7, (int)s.first());
    }

    @Test
    public void addSecondMoreTest() {
        IntSinglyLinkedList s = new IntSinglyLinkedList();
        s.addFirst(12);
        s.addSecond(7);
        s.addSecond(6);
        s.addSecond(1);
        assertEquals(4, s.size());
        assertEquals(7, (int)s.last());
        assertEquals(12, (int)s.first());
        assertEquals(12, (int)s.removeFirst());
        assertEquals(1, (int)s.first());
        assertEquals(1, (int)s.removeFirst());
        assertEquals(6, (int)s.first());
    }

    @Test
    public void rotateLeftEmptyTest() {
        IntSinglyLinkedList s = new IntSinglyLinkedList();
        s.rotateLeft();
        assertTrue(s.isEmpty());
        s.rotateLeft();
        assertTrue(s.isEmpty());
    }
    @Test
    public void rotateLeft1Test() {
        IntSinglyLinkedList s = new IntSinglyLinkedList();
        s.rotateLeft();
        s.addFirst(7);
        s.rotateLeft();
        assertEquals(7, (int) s.first());
        assertEquals(7, (int) s.last());
        s.rotateLeft();
        assertEquals(7, (int) s.first());
        assertEquals(7, (int) s.last());
    }
    @Test
    public void rotateLeft2Test() {
        IntSinglyLinkedList s = new IntSinglyLinkedList();
        s.addFirst(7);
        s.addFirst(6);
        s.rotateLeft();
        assertEquals(7, (int) s.first());
        assertEquals(6, (int) s.last());
        s.rotateLeft();
        assertEquals(6, (int) s.first());
        assertEquals(7, (int) s.last());
    }
    @Test
    public void rotateLeftMoreTest() {
        IntSinglyLinkedList s = new IntSinglyLinkedList();
        s.rotateLeft();
        s.addFirst(7);
        s.addFirst(6);
        s.addFirst(5);
        s.addFirst(4);
        s.addFirst(3);
        s.rotateLeft();
        assertEquals(4, (int)s.first());
        assertEquals(3, (int)s.last());
        s.rotateLeft();
        assertEquals(5, (int)s.first());
        assertEquals(4, (int)s.last());
        s.rotateLeft();
        assertEquals(6, (int)s.first());
        assertEquals(5, (int)s.last());
        s.rotateLeft();
        assertEquals(7, (int)s.first());
        assertEquals(6, (int)s.last());
        s.rotateLeft();
        assertEquals(3, (int)s.first());
        assertEquals(7, (int)s.last());
    }
}
