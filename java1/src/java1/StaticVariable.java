package java1;

public class StaticVariable {
    // Static variable
    private static int count = 0;
    private String name;

    // Constructor
    public StaticVariable(String name) {
        this.name = name;
        count++;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Static method to get count
    public static int getCount() {
        return count;
    }

    // Method to display instance and static variable
    public void display() {
        System.out.println("Name: " + name + ", Count: " + count);
    }

    public static void main(String[] args) {
        StaticVariable obj1 = new StaticVariable("Alice");
        obj1.display();
        StaticVariable obj2 = new StaticVariable("Bob");
        obj2.display();
        System.out.println("Total objects created: " + StaticVariable.getCount());
    }
}
