package set;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
    public static void main(String[] args) {

        LinkedHashSet<String> students = new LinkedHashSet<>();

        students.add("Selam");
        students.add("Eyob");
        students.add("Hana");
        students.add("Selam");

        System.out.println("Students: " + students);

        students.remove("Eyob");

        System.out.println("After removal: " + students);
    }
}