// A. Interfaces

// Q1: interface Shape with area(), implemented in two classes.
// Q3: a constant and a default method added to the interface.
interface Shape {
    double PI = 3.14;              // constant: implicitly public static final

    double area();                 // implicitly public abstract

    default void describe() {      // default method: has a body, inherited by implementers
        System.out.println(getClass().getSimpleName() + " area = " + area());
    }
}

class Circle implements Shape {
    double r;

    Circle(double r) {
        this.r = r;
    }

    @Override
    public double area() {         // Q4: must be public
        return PI * r * r;
    }
}

class Rectangle implements Shape {
    double w, h;

    Rectangle(double w, double h) {
        this.w = w;
        this.h = h;
    }

    @Override
    public double area() {
        return w * h;
    }
}

// Q2: one class implements two interfaces.
interface Printable {
    void print();
}

interface Playable {
    void play();
}

class Media implements Printable, Playable {
    @Override
    public void print() {
        System.out.println("Printing media details");
    }

    @Override
    public void play() {
        System.out.println("Playing media");
    }
}

public class Interfaces {
    public static void main(String[] args) {
        System.out.println("--- Q1 ---");
        Shape c = new Circle(2);
        Shape r = new Rectangle(4, 5);
        System.out.println("Circle area = " + c.area());
        System.out.println("Rectangle area = " + r.area());

        System.out.println("--- Q2 ---");
        Media m = new Media();
        m.print();                 // from Printable
        m.play();                  // from Playable

        System.out.println("--- Q3 ---");
        System.out.println("Constant Shape.PI = " + Shape.PI);
        c.describe();              // default method
        r.describe();

        System.out.println("--- Q4 ---");
        // In Rectangle, writing:  double area() { ... }   (no public) gives:
        // error: area() in Rectangle cannot implement area() in Shape
        //        attempting to assign weaker access privileges; was public
        System.out.println("Interface methods are implicitly public. An overriding method cannot have");
        System.out.println("weaker access, so the implementing method must be declared public; leaving");
        System.out.println("it as default (package) access is a compile error.");
    }
}
