package java1;

// Encapsulation example: private fields, public getters/setters
public class Encapsulation {
    private int age;
    private String name;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static void main(String[] args) {
        Encapsulation person = new Encapsulation();
        person.setAge(25);
        person.setName("Alice");
        System.out.println("Name: " + person.getName() + ", Age: " + person.getAge());
    }
}
