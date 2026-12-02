// E. Polymorphism

// Q1: Circle and Square stored in a Shape[]; draw() called in a loop.
class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a circle");
    }
}

class Square extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a square");
    }
}

// Q2 and Q3: Animal reference to a Dog; fetch() is Dog-only.
class Animal {
    void sound() {
        System.out.println("...");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Woof");
    }

    void fetch() {
        System.out.println("Fetching");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        System.out.println("--- Q1 ---");
        Shape[] shapes = { new Circle(), new Square(), new Circle() };
        for (Shape s : shapes) {
            s.draw();                  // dynamic method dispatch: actual object's draw() runs
        }

        System.out.println("--- Q2 ---");
        Animal a = new Dog();
        a.sound();                     // Woof: overridden method chosen by the object
        // a.fetch();                  // error: cannot find symbol  (method fetch() in Animal)
        System.out.println("a.fetch() fails to compile: the compiler checks the reference type");
        System.out.println("(Animal), and Animal has no fetch(). The object being a Dog only");
        System.out.println("matters at run time, for choosing which overridden method runs.");

        System.out.println("--- Q3 ---");
        if (a instanceof Dog) {        // check first to avoid ClassCastException
            Dog d = (Dog) a;           // downcast
            d.fetch();
        }
    }
}
