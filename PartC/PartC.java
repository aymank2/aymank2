// Part C: Instance variable hiding

class Parent {
    int x = 10;
    String name = "Parent";

    String who() {
        return "Parent-method";
    }
}

class Child extends Parent {
    int x = 20;                 // hides Parent.x
    String name = "Child";      // hides Parent.name

    // Q2: use super.field to print the hidden value
    void show() {
        System.out.println(name);        // Child
        System.out.println(this.name);   // Child
        System.out.println(super.name);  // Parent (hidden field)
    }

    @Override
    String who() {              // overrides Parent.who()
        return "Child-method";
    }
}

public class PartC {
    public static void main(String[] args) {
        System.out.println("--- Q1 ---");
        Child c = new Child();
        Parent p = c;               // same object, different reference type
        System.out.println(c.x);    // 20
        System.out.println(p.x);    // 10

        System.out.println("--- Q2 ---");
        c.show();

        System.out.println("--- Q3 ---");
        System.out.println(p.x + " / " + p.who());   // 10 / Child-method
        System.out.println("Fields are bound at compile time by the reference type, so p.x gives");
        System.out.println("Parent's x. Methods are bound at run time by the actual object, so p.who()");
        System.out.println("runs Child's version. Fields are state (no dynamic dispatch); methods are");
        System.out.println("behaviour, which Java lets subclasses replace for polymorphism.");
    }
}
