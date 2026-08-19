package creational;
//single global instance is created and shared
class Singleton {
    // 1. Create a private static instance
    private static Singleton instance;

    // 2. Private constructor so no one else can create objects
    private Singleton() {}

    // 3. Public method to return the same instance every time
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();  // create only once
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Hello from Singleton!");
    }
}

public class singleton {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        s1.showMessage();

        // Check if both references point to the same object
        System.out.println(s1 == s2);  // true
    }
}
