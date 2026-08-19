package Assignment2;
//1.Write a Java program to create a class called Animal with a method named move().
//Create a subclass called Cheetah that overrides the move() method to run

abstract class Animal{
	abstract void move();
}

class cheetah extends Animal{

	@Override
	void move() {
		// TODO Auto-generated method stub
		System.out.println("run");
	}
	
}

public class Q1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		cheetah c= new cheetah();
		c.move();

	}

}
