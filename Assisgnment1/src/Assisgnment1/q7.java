package Assisgnment1;
//7.Write an interface Vehicle with a default method fuelType(). Provide a default implementation, then override it in a class. 

interface vechile{
	abstract void fuelType();
}
class myClass7 implements vechile{

	@Override
	public void fuelType() {
		// TODO Auto-generated method stub
		System.out.println("diesel");
	}
	
}
public class q7 {
	public static void main(String args[]) {
		myClass7 obj = new myClass7();
		obj.fuelType();
	}

}
