package Threads;

class Buffer{
	private int data;
	private boolean hasData = false;
	
	public  synchronized void produce(int value) {
		//ensures only one thread access the method at a time, prevents race condition 
		while (hasData) {
			try {
				wait();// thread goes into waiting state
			}
			catch(InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		
		data= value;
		hasData=true;
		System.out.println("Produced: "+data);
		notify(); //wakes the other waiting thread
	}
	
	public synchronized void consume() {
		while(!hasData) {
			try {
				wait();
			}
			catch (InterruptedException e) {
				// TODO: handle exception
				System.out.println(e.getMessage());
				Thread.currentThread().interrupt();
			}
		}
		
		System.out.println("consumed: "+data);
		hasData=false;
		notify();
	}
	
}


class Producer implements Runnable{

	private Buffer buffer;
	
	
	public Producer(Buffer buffer) {
		super();
		this.buffer = buffer;
	}


	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i =1; i<=5; i++) {
			buffer.produce(i);
			try {
				Thread.sleep(500);
			}
			catch (InterruptedException e){
				Thread.currentThread().interrupt();
			}
		}
		
	}
	
}

class Consume implements Runnable{
	private Buffer buffer;

	public Consume(Buffer buffer) {
		super();
		this.buffer = buffer;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=1; i<=5; i++) {
			buffer.consume();
			try {
				Thread.sleep(800);
			}
			catch (InterruptedException e) {
				// TODO: handle exception
				Thread.currentThread().interrupt();
			}
		}	
	}
}

public class producer_consumer {
	
	public static void main(String args[]) {
		Buffer b = new Buffer();
		Thread producer = new Thread(new Producer(b));
		Thread consumer = new Thread(new Consume(b));
		
		producer.start();
		consumer.start();
	}

}
