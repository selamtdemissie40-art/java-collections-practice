import java.util.ArrayList;

public class VectorDemo {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Selam");
        students.add("Eyob");
        students.add("Hana");

        System.out.println("Students: " + students);

        students.add(1, "Dawit");
        System.out.println("After adding: " + students);

        students.remove("Eyob");
        System.out.println("After removing: " + students);

        System.out.println("First student: " + students.get(0));
        System.out.println("Size: " + students.size());
    }
}