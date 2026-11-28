// Part D: Method overriding

// Q1: override a method and call it on a superclass and a subclass object.
class Animal {
    void sound() {
        System.out.println("Some sound");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Meow");
    }
}

// Q2: extend an inherited method by calling super.method() inside the override.
class Account {
    void info() {
        System.out.println("Account info");
    }
}

class Savings extends Account {
    @Override
    void info() {
        super.info();
        System.out.println("Savings details");
    }
}

// Q3: overloading vs overriding.
class Printer {
    void print(int x) {
        System.out.println("int " + x);
    }
}

class BetterPrinter extends Printer {
    void print(String s) {             // overload: different parameter list
        System.out.println("String " + s);
    }

    @Override
    void print(int x) {                // override: same signature
        System.out.println("Better int " + x);
    }

    // @Override
    // void print(long x) { }          // error: method does not override or implement a method from a supertype
}

public class PartD {
    public static void main(String[] args) {
        System.out.println("--- Q1 ---");
        new Animal().sound();
        new Cat().sound();

        System.out.println("--- Q2 ---");
        new Savings().info();

        System.out.println("--- Q3 ---");
        BetterPrinter b = new BetterPrinter();
        b.print(5);
        b.print("Hi");
        System.out.println("Overloading: same name, different parameter list, chosen at compile time.");
        System.out.println("Overriding: subclass redefines a method with the same signature, chosen at");
        System.out.println("run time by the actual object. @Override makes the compiler check that the");
        System.out.println("method really overrides a superclass method (catches wrong names/parameters).");
    }
}
