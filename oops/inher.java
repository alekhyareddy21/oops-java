package oops;

// Parent class
class Animal {
    void eat() {
        System.out.println("I can eat");
    }
}

// Child class inherits Animal
class Dog extends Animal {
    void bark() {
        System.out.println("I can bark");
    }
}

public class inher{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();   // Inherited method
        d.bark();  // Child method
    }
}
