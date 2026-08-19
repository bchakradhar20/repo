package Assisgnment1;

import java.util.Comparator;
import java.util.List;

//5.Write a program that uses an interface Sortable to sort a list of objects. 

interface Sortable{
	List<Integer>  sort(List <Integer> l );
}
class myClass1 implements Sortable {
	
@Override
public List<Integer> sort(List <Integer> l ) {
	// TODO Auto-generated method stub
	return l.stream().sorted(Comparator.comparingInt(e->(int)e)).toList();
	//return l.stream().sorted().toList();
	
}
}



public class q5 {
	public static void main(String args[]) {
		List l= List.of(3,54,66,6,53,3,322,4);
		myClass1 c= new myClass1();
		System.out.println( c.sort(l));
		
	}
}
