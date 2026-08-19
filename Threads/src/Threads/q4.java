package Threads;
//deadlock
//      Thread.currentThread().join();


public class q4 {
	
	private static final Object lock1 = new Object(); //obj has intrinsic lock inbuilt
	private static final Object lock2 = new Object();
	
  public static void main(String[] args) {
	  //thread req the obj if it is unlocked it use that to access the sync method
	  Thread t1= new Thread(()->{
		  synchronized (lock1) {//block level sync and lock
			System.out.println("T1 acquired lock1");
			
			try {
				Thread.sleep(800);
			}
			catch (InterruptedException e) {
				// TODO: handle exception
				System.out.println(e.getMessage());
			}
			System.out.println("Thread 1 waiting for lock2");
			synchronized (lock2) {
				System.out.println("T1 acquired lock 2");
			}
		}
	  });
	  
   
	  Thread t2= new Thread(()->{
	  synchronized (lock2) {
		  System.out.println("Thread 2 acquired lock2");
		  try {
			Thread.sleep(1000);	
		} catch (InterruptedException e2) {
			// TODO: handle exception
			System.out.println(e2.getMessage());
		}
		  System.out.println("Thread 2 waiting for lock1");
		  synchronized (lock1) {
			  System.out.println("Thread2 acquired lock 1");
		
	}
	  }
	  });
	  t1.start();
	  t2.start();
  }
}
