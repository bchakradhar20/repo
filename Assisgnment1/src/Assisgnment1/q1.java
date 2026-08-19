package Assisgnment1;
//1.Write a method that takes an interface as a parameter and calls its method in the main class. 
interface add{
		   int sum(int a,int b);
	}

class myClass implements add{

	@Override
	public int sum(int a, int b) {
		// TODO Auto-generated method stub
		return a+b;
	}
	
}

public class q1 {
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.println(add.sum(5,6));		without creating obj
		myClass obj = new myClass();
		System.out.println( obj.sum(5, 4));
		
		

	}

}
