package java1;

// Abstraction example
abstract class Animal {
    abstract void makeSound();
    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

public class Abstraction extends Animal {
    @Override
    void makeSound() {
        System.out.println("Dog barks");
    }

    public static void main(String[] args) {
        Abstraction dog = new Abstraction();
        dog.makeSound();
        dog.sleep();
    }
}
