package queue;

import java.util.LinkedList;
import java.util.Queue;

public class LinkedListQueueDemo {
    public static void main(String[] args) {

        Queue<String> students = new LinkedList<>();

        students.offer("Selam");
        students.offer("Eyob");
        students.offer("Hana");

        System.out.println("Queue: " + students);

        System.out.println("First: " + students.peek());

        students.poll();

        System.out.println("After removal: " + students);
    }
}