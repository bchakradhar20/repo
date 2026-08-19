package Threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//4. Thread Pool Implementation 
public class q5 {
//thread pool executor creates threads internally with thread factory 
	public static void main(String[] args) {
		
		ExecutorService es = Executors.newFixedThreadPool(3);
		for(int i=1; i<=6; i++) {
			int taskId=i;
			es.submit(()->{
				System.out.println("Task no:" +taskId+" executed by "+ Thread.currentThread().getName());
			});
			
			try {
				Thread.sleep(100);
			}
			catch (InterruptedException e) {
				// TODO: handle exception
				System.out.println(e.getMessage());
			}
		}		
		es.shutdown();

		ExecutorService es1 = Executors.newFixedThreadPool(3);
		for(int i=1; i<=6; i++) {
			int taskId=i;
			es1.submit(()->{
				System.out.println("Task no:" +taskId+" executed by "+ Thread.currentThread().getName());
			});
			
			try {
				Thread.sleep(1000);
			}
			catch (InterruptedException e) {
				// TODO: handle exception
				System.out.println(e.getMessage());
			}
		}
		es1.shutdown();
		
	}

}
