package Assignment2;

import java.util.Arrays;

//11. Create a Java program to demonstrate method overloading with different parameter types and variable arguments
//12. Create a Java program to demonstrate method overloading with multiple methods having the same name but different parameter counts

//13. Write a Java program to demonstrate method overloading with methods having varargs of different types

class overload{
	static void add(int a) {
		System.out.println(a);
	}
	static void add(int a,int b) {
		System.out.println(a+b);
	}
	static void add (String a, String b) {
		System.out.println(Integer.valueOf(a)+Integer.valueOf(b));
	}
	static void add(int ... nums) {
		System.out.println(Arrays.stream(nums).sum());
	}
	static void add(String ...a) {
		int s = 0;
		for (String c:a) {
			s=s+Integer.valueOf(c);
		}
		System.out.println(s);
	}
}
public class Q7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		overload o=new overload();
		o.add(5);
		o.add(5, 3);
		o.add("5", "3");
		o.add(3,4,56,7,89,9);
		o.add("5", "3","5", "3","5", "3");

	}

}
