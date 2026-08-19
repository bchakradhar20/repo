package Assignment2;
//14. Write a Java program to demonstrate method overloading with different parameter types and generic methods

import java.util.Arrays;

public class Q8 {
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
		int s=0;
		for (int i:nums) {
			s=s+i;
		}
		System.out.println(s);
	}
	
	static <T> void show(T a) {
		System.out.println("Generic type: "+ a);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		add(5);
		add(5, 3);
		show(5);
		show("s");
		show(34.34);

	}

}
