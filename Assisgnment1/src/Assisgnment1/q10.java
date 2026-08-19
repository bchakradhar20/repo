package Assisgnment1;
//10.Write a program where an interface is used to implement different types of sorting algorithms (BubbleSort, QuickSort, etc.). 

import java.util.Arrays;

interface sorting{
	 int[]  bubbleSort(int[] l);
	 int[] quickSort(int[] l);
 }
class myClass10 implements  sorting{

	@Override
	public int[] bubbleSort(int[] l) {
		// TODO Auto-generated method stub
		for (int i=0; i<l.length;i++) {
			for (int j=0; j<l.length-1;j++) {
				if (l[j]>l[j+1]) {
					int t=l[j];
					l[j]=l[j+1];
					l[j+1]=t;
					
				}
			}
		}
		
		return l;
	}

	

	@Override
	public int[] quickSort(int[] l) {
		// TODO Auto-generated method stub
		return null;
	}
	
}

public class q10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {45,67,554,33,45,12,221};
		myClass10 obj= new myClass10();
		System.out.println(Arrays.toString(obj.bubbleSort(arr)));
		

	}

}
