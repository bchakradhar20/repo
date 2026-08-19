package java1;

public class LocalVariable {
    // Instance variable 
    private String message;

    public LocalVariable(String message) {
        this.message = message;
    }

    public void showLocalVariable() {
        // Local variable declared inside a method
        int localCount = 5;
        System.out.println("Message: " + message + ", Local Count: " + localCount);
    }

    public static void main(String[] args) {
        LocalVariable obj = new LocalVariable("Hello from LocalVariable");
        obj.showLocalVariable();
    }
}
