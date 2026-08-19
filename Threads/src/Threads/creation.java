package Threads;

// by extending the thread class
public class creation extends Thread {
	
	public void run() {
		System.out.println("Thread executed");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		creation c1= new creation();
		c1.start();

	}

}
