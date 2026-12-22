package set;

import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {

        HashSet<String> students = new HashSet<>();

        students.add("Selam");
        students.add("Eyob");
        students.add("Hana");
        students.add("Selam");

        System.out.println("Students: " + students);
        System.out.println("Size: " + students.size());

        System.out.println("Contains Selam: "
                + students.contains("Selam"));

        students.remove("Eyob");

        System.out.println("After removal: " + students);
    }
}