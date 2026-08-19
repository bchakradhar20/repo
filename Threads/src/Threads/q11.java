package Threads;
//3. Parallel Sum Calculator 
//Scenario: Split a large array into chunks and calculate the sum using multiple threads. 
//Concepts Tested: Thread coordination, Callable, Future, ExecutorService. 
//Challenge: Aggregate results from multiple threads. 

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class sum implements Callable<Integer>{

	private int len;
	private int i;
	private int[] arr;

	public sum(int[] arr, int i, int len) {
		// TODO Auto-generated constructor stub
		this. arr =arr;
		this.i=i;
		this.len=len;
	}

	@Override
	public Integer call() throws Exception {
		// TODO Auto-generated method stub
		int sum = 0;
		for (int j=i; j<len;j++) {
			sum+=arr[j];
		}
		return sum;
	}
	
}

public class q11 {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		// TODO Auto-generated method stub
		int [] arr = {3,4,5,4,3,1,2,43,54,56,76,67};//318
		ExecutorService es = Executors.newFixedThreadPool(3);
		 int len = arr.length/3;
		 Future<Integer> s1= es.submit(new sum(arr,0,len));
		 Future<Integer> s2= es.submit(new sum(arr, len, len*2));
		 Future<Integer> s3=es .submit(new sum(arr, len*2, arr.length));
		 es.shutdown();
		 int fin= s1.get()+s2.get()+s3.get();
		 System.out.print("fina sum: "+fin);
	}

}
