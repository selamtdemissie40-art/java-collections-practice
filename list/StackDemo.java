import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Stack<String> students = new Stack<>();

        students.push("Selam");
        students.push("Eyob");
        students.push("Hana");

        System.out.println(students);
        System.out.println(students.peek());

        students.pop();

        System.out.println(students);
    }
}