// C. Comparator

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }
}

// Q1: sorts students by name (alphabetical).
class NameComparator implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return a.name.compareTo(b.name);
    }
}

// Q2: sorts students by marks, highest first.
class MarksComparator implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return Integer.compare(b.marks, a.marks);   // b before a => descending
    }
}

public class ComparatorDemo {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("Ravi", 78));
        students.add(new Student("Anita", 92));
        students.add(new Student("Kiran", 65));
        students.add(new Student("Bruno", 85));
        System.out.println("Original: " + students);

        System.out.println("--- Q1 ---");
        Collections.sort(students, new NameComparator());
        System.out.println("By name:  " + students);

        System.out.println("--- Q2 ---");
        Collections.sort(students, new MarksComparator());
        System.out.println("By marks: " + students);

        System.out.println("--- Q3 ---");
        System.out.println("Comparable gives a class ONE natural order, written inside the class (compareTo).");
        System.out.println("Choose Comparator when you need:");
        System.out.println(" - more than one sort order for the same class (name, marks, ...)");
        System.out.println(" - to sort a class you cannot modify (library or third-party class)");
        System.out.println(" - an order other than the natural one, without changing the class");
    }
}
