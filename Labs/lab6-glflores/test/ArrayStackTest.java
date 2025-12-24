import org.junit.Test;

import static org.junit.Assert.*;

public class ArrayStackTest {
    @Test
    public void oneTest() {
        Stack<Integer> s = new ArrayStack<>(5);
        assertTrue(s.isEmpty());
        assertEquals(0, s.size());
        s.push(6);
        assertFalse(s.isEmpty());
        assertEquals(1, s.size());
        assertEquals(Integer.valueOf(6), s.top());
        assertEquals(Integer.valueOf(6), s.pop());
        assertTrue(s.isEmpty());
        assertEquals(0, s.size());
    }

    @Test
    public void push2ThenPopTest() {
        Stack<Integer> s = new ArrayStack<>(5);
        s.push(6);
        s.push(3);
        assertFalse(s.isEmpty());
        assertEquals(2, s.size());
        assertEquals(Integer.valueOf(3), s.top());
        assertEquals(Integer.valueOf(3), s.pop());
        assertEquals(Integer.valueOf(6), s.pop());
        assertTrue(s.isEmpty());
    }

    @Test
    public void pushPopIntermixedTest() {
        Stack<Integer> s = new ArrayStack<>(5);
        s.push(7);
        s.push(11);
        assertEquals(Integer.valueOf(11), s.pop());
        s.push(12);
        s.push(22);
        s.push(1);
        assertEquals(Integer.valueOf(1), s.pop());
        assertEquals(Integer.valueOf(22), s.pop());
        s.push(0);
        assertEquals(3, s.size());
    }

    @Test
    public void exceedOriginalCapacityTest() {
        Stack<Integer> s = new ArrayStack<>(3);
        s.push(8);
        s.push(0);
        s.push(9);
        s.push(21);
        assertEquals(4, s.size());
        s.push(7);
        assertEquals(5, s.size());
        s.push(88);
        assertEquals(6, s.size());
        s.push(2);
        assertEquals(7, s.size());
        assertEquals(Integer.valueOf(2), s.pop());
        assertEquals(6, s.size());
        assertEquals(Integer.valueOf(88), s.pop());
        assertEquals(5, s.size());
        assertEquals(Integer.valueOf(7), s.pop());
        assertEquals(Integer.valueOf(21), s.pop());
        assertEquals(Integer.valueOf(9), s.pop());
        assertEquals(Integer.valueOf(0), s.pop());
        assertEquals(Integer.valueOf(8), s.pop());
    }

    @Test
    public void exceedOriginalCapacityTest2() {
        Stack<Integer> s = new ArrayStack<>(4);
        s.push(8);
        s.push(0);
        s.push(9);
        s.push(21);
        assertEquals(Integer.valueOf(21), s.pop());
        assertEquals(Integer.valueOf(9), s.pop());
        s.push(7);
        assertEquals(3, s.size());
        s.push(88);
        assertEquals(4, s.size());
        s.push(2);
        assertEquals(5, s.size());
        assertEquals(Integer.valueOf(2), s.pop());
        assertEquals(4, s.size());
        assertEquals(Integer.valueOf(88), s.pop());
        assertEquals(3, s.size());
        assertEquals(Integer.valueOf(7), s.pop());
        assertEquals(Integer.valueOf(0), s.pop());
        assertEquals(Integer.valueOf(8), s.pop());
    }

    @Test
    public void pushPopIntermixedTest2() {
        Stack<Integer> s = new ArrayStack<>(4);  // contents: ()
        s.push(5);                              // contents: (5)
        s.push(3);                              // contents: (5, 3)
        assertEquals(2, s.size());           // contents: (5, 3)     outputs 2
        assertEquals(Integer.valueOf(3), s.pop());            // contents: (5)        outputs 3
        assertFalse(s.isEmpty());        // contents: (5)        outputs false
        assertEquals(Integer.valueOf(5), s.pop());            // contents: ()         outputs 5
        assertTrue(s.isEmpty());        // contents: ()         outputs true
        assertEquals(null, s.pop());            // contents: ()         outputs null
        s.push(7);                              // contents: (7)
        s.push(9);                              // contents: (7, 9)
        assertEquals(Integer.valueOf(9), s.top());            // contents: (7, 9)     outputs 9
        s.push(4);                              // contents: (7, 9, 4)
        assertEquals(3, s.size());           // contents: (7, 9, 4)  outputs 3
        assertEquals(Integer.valueOf(4), s.pop());            // contents: (7, 9)     outputs 4
        s.push(6);                              // contents: (7, 9, 6)
        s.push(8);                              // contents: (7, 9, 6, 8)
        assertEquals(Integer.valueOf(8), s.pop());            // contents: (7, 9, 6)  outputs 8
    }
}