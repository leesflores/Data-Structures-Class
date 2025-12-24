import org.junit.Test;

import static org.junit.Assert.*;

public class ArrayQueueTest {
    @Test
    public void oneTest() {
        Queue<Integer> q = new ArrayQueue<>(5);
        assertTrue(q.isEmpty());
        assertEquals(0, q.size());
        q.enqueue(6);
        assertFalse(q.isEmpty());
        assertEquals(1, q.size());
        assertEquals(Integer.valueOf(6), q.first());
        assertEquals(Integer.valueOf(6), q.dequeue());
        assertTrue(q.isEmpty());
        assertEquals(0, q.size());
    }

    @Test
    public void enqueue2ThenDequeueTest() {
        Queue<Integer> q = new ArrayQueue<>(5);
        q.enqueue(6);
        q.enqueue(3);
        assertFalse(q.isEmpty());
        assertEquals(2, q.size());
        assertEquals(Integer.valueOf(6), q.first());
        assertEquals(Integer.valueOf(6), q.dequeue());
        assertEquals(Integer.valueOf(3), q.dequeue());
        assertTrue(q.isEmpty());
    }

    @Test
    public void enqueueDequeueIntermixedTest() {
        Queue<Integer> q = new ArrayQueue<>(5);
        q.enqueue(7);
        q.enqueue(11);
        assertEquals(Integer.valueOf(7), q.dequeue());
        q.enqueue(12);
        q.enqueue(22);
        q.enqueue(1);
        assertEquals(Integer.valueOf(11), q.dequeue());
        assertEquals(Integer.valueOf(12), q.dequeue());
        q.enqueue(0);
        assertEquals(3, q.size());
    }

    @Test
    public void exceedOriginalCapacityTest() {
        Queue<Integer> q = new ArrayQueue<>(3);
        q.enqueue(8);
        q.enqueue(0);
        q.enqueue(9);
        q.enqueue(21);
        assertEquals(4, q.size());
        q.enqueue(7);
        assertEquals(5, q.size());
        q.enqueue(88);
        assertEquals(6, q.size());
        q.enqueue(2);
        assertEquals(7, q.size());
        assertEquals(Integer.valueOf(8), q.dequeue());
        assertEquals(6, q.size());
        assertEquals(Integer.valueOf(0), q.dequeue());
        assertEquals(5, q.size());
        assertEquals(Integer.valueOf(9), q.dequeue());
        assertEquals(Integer.valueOf(21), q.dequeue());
        assertEquals(Integer.valueOf(7), q.dequeue());
        assertEquals(Integer.valueOf(88), q.dequeue());
        assertEquals(Integer.valueOf(2), q.dequeue());
    }

    @Test
    public void exceedOriginalCapacityTest2() {
        Queue<Integer> q = new ArrayQueue<>(4);
        q.enqueue(8);
        q.enqueue(0);
        q.enqueue(9);
        q.enqueue(21);
        assertEquals(Integer.valueOf(8), q.dequeue());
        assertEquals(Integer.valueOf(0), q.dequeue());
        q.enqueue(7);
        assertEquals(3, q.size());
        q.enqueue(88);
        assertEquals(4, q.size());
        q.enqueue(2);
        assertEquals(5, q.size());
        assertEquals(Integer.valueOf(9), q.dequeue());
        assertEquals(4, q.size());
        assertEquals(Integer.valueOf(21), q.dequeue());
        assertEquals(3, q.size());
        assertEquals(Integer.valueOf(7), q.dequeue());
        assertEquals(Integer.valueOf(88), q.dequeue());
        assertEquals(Integer.valueOf(2), q.dequeue());
    }

    @Test
    public void enqueueDequeueIntermixedTest2() {
        Queue<Integer> q = new ArrayQueue<>(4);  // contents: ()
        q.enqueue(5);                              // contents: (5)
        q.enqueue(3);                              // contents: (5, 3)
        assertEquals(2, q.size());           // contents: (5, 3)     outputs 2
        assertEquals(Integer.valueOf(5), q.dequeue());            // contents: (3)        outputs 5
        assertFalse(q.isEmpty());        // contents: (5)        outputs false
        assertEquals(Integer.valueOf(3), q.dequeue());            // contents: ()         outputs 3
        assertTrue(q.isEmpty());        // contents: ()         outputs true
        assertEquals(null, q.dequeue());            // contents: ()         outputs null
        q.enqueue(7);                              // contents: (7)
        q.enqueue(9);                              // contents: (7, 9)
        assertEquals(Integer.valueOf(7), q.first());            // contents: (7, 9)     outputs 7
        q.enqueue(4);                              // contents: (7, 9, 4)
        assertEquals(3, q.size());           // contents: (7, 9, 4)  outputs 3
        assertEquals(Integer.valueOf(7), q.dequeue());            // contents: (9, 4)     outputs 7
        q.enqueue(6);                              // contents: (9, 4, 6)
        q.enqueue(8);                              // contents: (9, 4, 6, 8)
        assertEquals(Integer.valueOf(9), q.dequeue());            // contents: (4, 6, 7)  outputs 9
    }
}