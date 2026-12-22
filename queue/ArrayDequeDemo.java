package queue;

import java.util.ArrayDeque;

public class ArrayDequeDemo {
    public static void main(String[] args) {

        ArrayDeque<String> students = new ArrayDeque<>();

        students.addFirst("Selam");
        students.addLast("Eyob");
        students.addLast("Hana");

        System.out.println("Students: " + students);

        students.removeFirst();
        System.out.println("After removing first: " + students);

        students.removeLast();
        System.out.println("After removing last: " + students);

        students.addFirst("Dawit");
        System.out.println("Final: " + students);
    }
}