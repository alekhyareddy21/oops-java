package oops;

// Abstract class
abstract class Shape {
    abstract void draw(); // abstract method
}

// Concrete class
class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

public class abs {
    public static void main(String[] args) {
        Shape s = new Circle(); // upcasting
        s.draw();
    }
}
