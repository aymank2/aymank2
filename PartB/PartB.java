// Part B: Abstract classes

// Q1: Abstract class Shape with an abstract area() method and two subclasses.
abstract class Shape {
    abstract double area();

    void describe() {
        System.out.println(getClass().getSimpleName() + " area = " + area());
    }
}

class Rectangle extends Shape {
    double w, h;

    Rectangle(double w, double h) {
        this.w = w;
        this.h = h;
    }

    @Override
    double area() {
        return w * h;
    }
}

class Circle extends Shape {
    double r;

    Circle(double r) {
        this.r = r;
    }

    @Override
    double area() {
        return 3.14 * r * r;
    }
}

// Q3: A subclass that implements only some abstract methods must itself be abstract.
abstract class Base {
    abstract void a();
    abstract void b();
}

abstract class Middle extends Base {   // implements only a(), so it must stay abstract
    @Override
    void a() {
        System.out.println("a done");
    }
}

class Concrete extends Middle {        // implements the remaining b(), so it can be instantiated
    @Override
    void b() {
        System.out.println("b done");
    }
}

public class PartB {
    public static void main(String[] args) {
        System.out.println("--- Q1 ---");
        new Rectangle(4, 5).describe();
        new Circle(2).describe();

        System.out.println("--- Q2 ---");
        // Shape bad = new Shape();
        // Compiler message: error: Shape is abstract; cannot be instantiated
        System.out.println("new Shape() gives: error: Shape is abstract; cannot be instantiated");

        System.out.println("--- Q3 ---");
        Concrete c = new Concrete();
        c.a();
        c.b();
        System.out.println("If a subclass implements only some abstract methods, it must be declared");
        System.out.println("abstract, otherwise: error: Middle is not abstract and does not override");
        System.out.println("abstract method b() in Base. Only a class implementing all of them can be created.");
    }
}
