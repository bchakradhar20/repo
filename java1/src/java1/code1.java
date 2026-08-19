package java1;


import java.util.*;

public class code1 {

    static int add(int a, int b) {
        return a + b;
    }

    static int sub(int a, int b) {
        return a - b;
    }

    static int mult(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first integer:");
        int num1 = sc.nextInt();

        System.out.println("Enter second integer:");
        int num2 = sc.nextInt();

        System.out.println("Choose operation:");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        int result;
        switch (choice) {
            case 1:
                result = add(num1, num2);
                System.out.println("Sum = " + result);
                break;
            case 2:
                result = sub(num1, num2);
                System.out.println("Difference = " + result);
                break;
            case 3:
                result = mult(num1, num2);
                System.out.println("Product = " + result);
                break;
            default:
                System.out.println("Invalid choice. Please enter 1, 2, or 3.");
        }
    }
}
