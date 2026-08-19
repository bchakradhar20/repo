package creational;
//an interface is created for object creation but it lets the subclass to create obj creation
interface Animal {
    void sound();
}

class Dog implements Animal {
    public void sound() {
        System.out.println("Dog barks");
    }
}

class Cat implements Animal {
    public void sound() {
        System.out.println("Cat meows");
    }
}

class AnimalFactory {
    public static Animal createAnimal(String type) {
        if (type.equalsIgnoreCase("dog")) {
            return new Dog();
        } else if (type.equalsIgnoreCase("cat")) {
            return new Cat();
        }
        return null;
    }
}
public class factorymethod {
    public static void main(String[] args) {
        Animal a1 = AnimalFactory.createAnimal("dog");
        a1.sound();

        Animal a2 = AnimalFactory.createAnimal("cat");
        a2.sound();
    }
}