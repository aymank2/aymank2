// B. Comparable

import java.util.ArrayList;
import java.util.Collections;

// Q2: Employee is Comparable by salary.
class Employee implements Comparable<Employee> {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee other) {
        return Double.compare(this.salary, other.salary);   // ascending by salary
    }

    @Override
    public String toString() {
        return name + " (" + salary + ")";
    }
}

public class ComparableDemo {
    public static void main(String[] args) {
        System.out.println("--- Q1 ---");
        ArrayList<String> names = new ArrayList<>();
        names.add("Ravi");
        names.add("Anita");
        names.add("Kiran");
        names.add("Bruno");
        System.out.println("Before: " + names);
        Collections.sort(names);            // String implements Comparable (alphabetical)
        System.out.println("After:  " + names);

        System.out.println("--- Q2 ---");
        ArrayList<Employee> emps = new ArrayList<>();
        emps.add(new Employee("Isha", 55000));
        emps.add(new Employee("Kiran", 50000));
        emps.add(new Employee("Ravi", 72000));
        System.out.println("Before: " + emps);
        Collections.sort(emps);             // uses Employee.compareTo()
        System.out.println("After:  " + emps);

        System.out.println("--- Q3 ---");
        Employee a = emps.get(0), b = emps.get(1);
        System.out.println(a.name + ".compareTo(" + b.name + ") = " + a.compareTo(b));
        System.out.println(b.name + ".compareTo(" + a.name + ") = " + b.compareTo(a));
        System.out.println(a.name + ".compareTo(" + a.name + ") = " + a.compareTo(a));
        System.out.println("a.compareTo(b) < 0  : a comes before b (a is smaller)");
        System.out.println("a.compareTo(b) == 0 : a and b are equal in sort order");
        System.out.println("a.compareTo(b) > 0  : a comes after b (a is larger)");
    }
}
