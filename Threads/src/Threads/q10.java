package Threads;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//2. Logging System with Multiple Writers 
//Scenario: Multiple threads write logs to a single file. 
//Concepts Tested: File I/O with thread safety, synchronized blocks or ReentrantLock. 
//Challenge: Ensure logs are not interleaved or lost. 

class writers implements Runnable{
	private BlockingQueue<file> bq;
	private file f;
	private int i;
	public writers(BlockingQueue<file> bs, int i) {
		// TODO Auto-generated constructor stub
		this.i=i;
		this. bq=bs;
	}
	@Override
	public void run() {
		file f = bq.peek();//we are performing multiple write operations on a single file 
		f.writers(i, bq);	
	}
}
public class q10 {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ExecutorService es = Executors.newFixedThreadPool(5);
		BlockingQueue<file> bs =  new ArrayBlockingQueue<file>(3);
		file f2= new file(2);
		bs.put(f2);

		for (int i=0; i<11; i++) {
			es.submit(new writers( bs,i));
}
		 es.shutdown();
	}

}
