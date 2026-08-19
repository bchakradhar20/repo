package Assisgnment1;
//9.Create an interface EventListener with methods onClick() and onHover(). Implement it in a Button class. 

interface EventListener{
	void onclick();
	void onHover();
}
class Button implements EventListener{

	@Override
	public void onclick() {
		// TODO Auto-generated method stub
		System.out.println("Clicked");
		
	}

	@Override
	public void onHover() {
		// TODO Auto-generated method stub
		System.out.println("Hover");
		
	}
	
}
public class q9 {
	public static void main(String args[]) {
		Button b= new Button();
		b.onclick();
		b.onHover();
	}
}
