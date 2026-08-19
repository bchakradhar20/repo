package Assignment2;
 //3.Write a Java program to create a class called Shape with methods called getPerimeter() and getArea(). 
//Create a subclass called Circle that overrides the getPerimeter() and getArea() methods to calculate 
//the area and perimeter of a circle.

abstract class shape{
	 abstract int getPerimeter();
	 abstract int getArea();
}

class circle extends shape{
	int r;
	
	public circle(int r) {
		super();
		this.r = r;
	}

	@Override
	int getPerimeter() {
		// TODO Auto-generated method stub
		return (int) (2*3.14*r);
	}

	@Override
	int getArea() {
		// TODO Auto-generated method stub
		return (int) (3.14*r*r);
	}
	
}

public class Q3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		circle c = new circle(5);
		System.out.println( c.getArea());
		System.out.println(c.getPerimeter());
	}

}
