package Assisgnment1;

//3.Create an interface Drawable with a method draw(). Implement it in classes Circle, Square, and Triangle. 
interface drawable {
	void draw();
}
class circle implements drawable{

	@Override
	public void draw() {
		// TODO Auto-generated method stub
		System.out.println("PRinting circle");
	}
	
}
class square implements drawable{

	@Override
	public void draw() {
		// TODO Auto-generated method stub
		System.out.println("PRinting square");
	}
	
}

public class q3 {
	public static void main(String args[]) {
		circle c1= new circle();
		c1.draw();
		square s1 = new square ();
		s1.draw();
	}

}
