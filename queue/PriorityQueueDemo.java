package queue;

import java.util.PriorityQueue;

public class PriorityQueueDemo {
    public static void main(String[] args) {

        PriorityQueue<Integer> numbers = new PriorityQueue<>();

        numbers.add(30);
        numbers.add(10);
        numbers.add(20);

        System.out.println("Queue: " + numbers);

        System.out.println("First: " + numbers.peek());

        numbers.poll();

        System.out.println("After removal: " + numbers);
    }
}