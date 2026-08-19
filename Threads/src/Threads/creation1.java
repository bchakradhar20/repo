package Threads;

public class creation1 implements Runnable {
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Thread executed "+ Thread.currentThread().getName());
		try {
			Thread.sleep(600);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
		System.out.println("Execution of "+Thread.currentThread().getName()+" is completed");
		
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Thread t1 = new Thread(new creation1(), "thread1");//giving thread a  name
		Thread t2 = new Thread(new creation1(), "thread2");
		t1.start();
		t2.start();
		
		t1.join();//one thread wait for another thread to finish.
		t2.join();
		

	}

	
}
