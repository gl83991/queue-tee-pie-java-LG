
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test
    public void testInitialQueueSize() {
        QueueTees queue = new QueueTees();
        assertEquals(0, queue.size());
    }

    @Test
    public void testEnqueueIncreasesSize() {
        QueueTees queue = new QueueTees();
        queue.enqueue(Kitty());
        queue.enqueue(Puppy());
        assertEquals(2 queue.size());
    }

    @Test
    public void testDequeueReturnsFirstItem() {
        QueueTees queue = new QueueTees();
        Kitty kitty = new Kitty();
        Puppy puppy = new Puppy();
        queue.enqueue(kitty);
        queue.enqueue(puppy);
        Cutie firstCutie = queue.dequeue();
        assertEquals(puppy.description(), removed.description());
        assertEquals(puppy.cutenessRating(), removed.cutenessRating());
    }

    @Test
    public void testDequeueDecreasesSize() {
        QueueTees queue = new QueueTees();
        queue.enqueue(Kitty());
        queue.enqueue(Puppy());
        queue.dequeue();
        assertEquals(1, queue.size());
    }

    @Test
    public void testDequeueFromEmptyQueue() {
        QueueTees queue = new QueueTees();
        Cutie cutie = queue.dequeue();
        assertNull(cutie);
    }

    @Test
    public void testEnqueueToFullQueue() {
        QueueTees queue = new QueueTees();
        for (int i = 0; i < 10; i++) {
            queue.enqueue(new Kitty());
        }
        queue.enqueue(new Puppy()); // This should not be added
        assertEquals(10, queue.size());
    }
}
