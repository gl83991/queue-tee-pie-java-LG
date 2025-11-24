
package org.example;

public class App {
    public static void main(String[] args) {
        Puppy puppy = new Puppy();
        Kitty kitty = new Kitty();
        PygmyMarmoset marmoset = new PygmyMarmoset();

        QueueTees queue = new QueueTees();

        System.out.println(queue.size());
        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);
        System.out.println(queue.size());

        Cutie firstCutie = queue.dequeue();
        System.out.println("Dequeued cutie: " + firstCutie.description());

        Cutie secondCutie = queue.dequeue();
        System.out.println("Dequeued cutie: " + secondCutie.description());

        Cutie thirdCutie = queue.dequeue();
        System.out.println("Dequeued cutie: " + thirdCutie.description());
    }
}
