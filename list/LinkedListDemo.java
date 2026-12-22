import java.util.LinkedList;
public class LinkedListDemo{
    public static void main (String[] args) {
        LinkedList<String> student = new LinkedList<>();
        student.addFirst("selam");
        student.addLast("eyob");
        student.addLast("hana");
        student.addLast("dawit");
        System.out.println("Name:"+student);
        System.out.println("Name:"+student);
        student.remove("eyob");
        System.out.println("Name:"+student);
    }
}