package Threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;

//5. Read-Write Lock for Shared Resource 
//Scenario: Multiple threads read from a shared resource, but only one can write at a time. 
//Concepts Tested: ReentrantReadWriteLock. 
//Challenge: Maximize concurrency while ensuring data consistency. 

class SharedResource {
	private int data=0;
	private ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
	
	//read
	public void read(int id){
		lock.readLock().lock();
		try {
			System.out.println("Reading "+id+" "+data);
			Thread.sleep(20);
		}
		catch (InterruptedException e) {
			// TODO: handle exception
			e.setStackTrace(null);
		}
		finally {
			lock.readLock().unlock();
		}
		
	}
	


public void write(int value) {
	lock.writeLock().lock();
	try {
		System.out.println("Writing value: "+ value);
		Thread.sleep(2000);
		data=value;
	}
	catch (InterruptedException e) {
		// TODO: handle exception
		e.setStackTrace(null);
	}
	finally {
		lock.writeLock().unlock();
	}
}
}

public class q13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExecutorService es = Executors.newFixedThreadPool(5);
		SharedResource sr= new SharedResource();
		
		//reader
		for(int i=1; i<=3; i++) {
			int id=i;
			es.submit(()->sr.read(id));
		}
		
		//writer
		es.submit(()->sr.write(100));
		
		for(int i=4; i<=6; i++) {
			int id=i;
			es.submit(()->sr.read(id));
		}
		es.shutdown();
		

	}

}
