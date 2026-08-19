package Assisgnment1;

//6.Create a functional interface Multiplier with a method multiply(int a, int b). Use it to multiply two numbers. 

@FunctionalInterface
interface multiplier{
	abstract int multiply(int a,int b);
	default void show() {
		System.out.println("multiplying two numbers");
	}
}
 
public class q6 {
	public static void main(String args[]) {
		multiplier m=(a,b)->a*b;//implementing with lambda exp
		m.show();
		System.out.println(m.multiply(3,3));
	}
}
