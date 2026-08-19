package Threads;

//1. Producer-Consumer Problem

class Buffer1{
	private int message;
	private boolean hasData;
	
	public synchronized void produce(int a) throws InterruptedException {
		
		while (hasData) {
			try {
				wait();

			}
			catch (InterruptedException e) {
				// TODO: handle exception
				Thread.currentThread().interrupt();
				System.out.println(e.getMessage());
			}
		}
		message= a;
		hasData=true;
		System.out.println("Produced data "+ message);
		notify();
	}
	
	public synchronized void consume(){
		while (!hasData) {
			try {
				wait();
			}
			catch (InterruptedException e) {
				// TODO: handle exception
				Thread.currentThread().interrupt();
				
			}
			
		}
		hasData= false;
		System.out.println("Consumed data: "+ message);
		notify();
			
		
	}
}

class producer implements Runnable{

	private Buffer1 b;
	public producer(Buffer1 b) {
		// TODO Auto-generated constructor stub
		this.b=b;
	}
	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=0; i<5; i++) {
			try {
				b.produce(i);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	
}

class consumer implements Runnable {

	private Buffer1 b;
	
	public consumer(Buffer1 b) {
		// TODO Auto-generated constructor stub
		this.b = b;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=0; i<5;i++) {
			b.consume();
		}
	}
	
}

public class q1 {
	public static void main(String args[]) throws InterruptedException {
		Buffer1 b = new Buffer1();
		Thread producer= new Thread(new producer(b));
		Thread consumer = new Thread(new consumer(b));
		
		producer.start();
		consumer.start();
		
	}

}
