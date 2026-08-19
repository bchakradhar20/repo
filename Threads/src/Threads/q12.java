package Threads;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//4. Cyclic Barrier for Batch Processing 
//Scenario: A batch of threads must complete a task before the next batch starts. 
//Concepts Tested: CyclicBarrier, coordination. 

class processor implements Runnable{

	private CyclicBarrier cs;
	private int i;

	public processor(CyclicBarrier cs, int i) {
		// TODO Auto-generated constructor stub
		this.cs =cs;
		this.i=i;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
		try {
			System.out.println("Worker "+i+ "processing ");

			Thread.sleep(3000);
			System.out.println("Worker "+ i+ " waiting at barrier");
			cs.await();// all threads wait for eachother at this point
			System.out.println("Yet to start next batch processing");
		} catch (InterruptedException | BrokenBarrierException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	}
}

public class q12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CyclicBarrier cs =new CyclicBarrier(3, ()->{
			System.out.println("All threads finished Batch1");//this will execute when all threads completed execution
			System.out.println("Barrier opened -> starting batch 2");
		});
		
		ExecutorService es = Executors.newFixedThreadPool(3);
		
		for(int i=0;i<3;i++) {
			es.submit(new processor(cs,i));
		}
		es.shutdown();

	}

}
