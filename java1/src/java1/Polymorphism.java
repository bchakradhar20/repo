package java1;

// Polymorphism example: method overriding and dynamic dispatch
class AnimalPoly {
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends AnimalPoly {
    @Override
    void makeSound() {
        System.out.println("Dog barks");
    }
}

class Cat extends AnimalPoly {
    @Override
    void makeSound() {
        System.out.println("Cat meows");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        AnimalPoly a1 = new Dog();
        AnimalPoly a2 = new Cat();
        a1.makeSound();
        a2.makeSound();
    }
}
