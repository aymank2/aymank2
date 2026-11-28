// Part A: Inheritance

// Q1: Vehicle class and Car subclass; call an inherited method on a Car object.
class Vehicle {
    String brand = "Generic";

    void start() {
        System.out.println(brand + " vehicle is starting");
    }
}

class Car extends Vehicle {
    void honk() {
        System.out.println(brand + " car says Beep");
    }
}

// Q2: Subclass constructor calls super(...); both constructors print to show the order.
class Person {
    String name;

    Person(String name) {
        this.name = name;
        System.out.println("Person constructor");
    }
}

class Student extends Person {
    int roll;

    Student(String name, int roll) {
        super(name);               // must be the first statement
        this.roll = roll;
        System.out.println("Student constructor");
    }
}

// Q3: A subclass cannot directly access a private field of its superclass.
class BankAccount {
    private double balance = 1000;

    double getBalance() {          // public way in
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    void show() {
        // System.out.println(balance);   // compile error: balance has private access in BankAccount
        System.out.println("Balance = " + getBalance());
    }
}

public class PartA {
    public static void main(String[] args) {
        System.out.println("--- Q1 ---");
        Car c = new Car();
        c.brand = "Toyota";
        c.start();                 // inherited from Vehicle
        c.honk();

        System.out.println("--- Q2 ---");
        Student s = new Student("Isha", 101);
        System.out.println(s.name + " " + s.roll);

        System.out.println("--- Q3 ---");
        new SavingsAccount().show();
        System.out.println("A private field exists inside the subclass object, but private access is");
        System.out.println("limited to the declaring class. This keeps encapsulation: the superclass");
        System.out.println("controls its own data, and subclasses use public/protected methods (getters).");
    }
}
