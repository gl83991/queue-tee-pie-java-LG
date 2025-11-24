import java.util.ArrayList;

public class QueueTees{
    private ArrayList<Cutie> queue;
    private int maxSize;

    public QueueTees() {
        queue = new ArrayList<Cutie>();
        maxSize = 10;
    }

    public void enqueue(Cutie cutie) {
        if (queue.size() == maxSize) {
            System.out.println("Queue is full. Cannot add more cuties.");
        } else {
            queue.add(cutie);
        }
    }
    public Cutie dequeue() {
        if (queue.size() == 0) {
            System.out.println("Queue is empty. Cannot dequeue.");
            return null;
        } else {
            return queue.remove(0);
        }
    }

    public int size() {
        return queue.size();
    }
}