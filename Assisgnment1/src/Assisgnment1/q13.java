package Assisgnment1;
//13.Write a program to demonstrate how to handle exceptions using an interface ErrorHandler with methods handleException().

interface ErrorHandler{
	void handleException(Exception e);
}

class myClass13 implements ErrorHandler{

	@Override
	public void handleException(Exception e) {
		// TODO Auto-generated method stub
		System.out.println(e.getMessage());
		
	}
	
}

public class q13 {
	public static void main(String args[]) {
		myClass13 obj=new myClass13();
		try {
			int a=10/0;
		}
		catch (Exception e) {
			// TODO: handle exception
			obj.handleException(e);
		}
	}

}
