package Collections;

class Buffer{
	private int data;
	private boolean hasData = false;
	
	synchronized void produce(int value) {
		try {
			while(hasData) {
				wait();//wait if buffer full
			}
			data = value;
			System.out.println("Produced: "+ data);
			hasData = true;
			notify();
		}
		catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	synchronized void consumer() {
		try {
			while(!hasData) {
				wait(); //wait if buffer empty
				
			}
			System.out.println("Consumed: "+ data);
			hasData=false;
			notify();
			
		}
		catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
}

class Producer extends Thread{
	Buffer buffer;
	Producer(Buffer buffer){
		this.buffer=buffer;
		
	}
	public void run() {
		for(int i=1;i<=5;i++) {
			buffer.produce(i);
		}
	}
}
class Consumer extends Thread{
	Buffer buffer;
	Consumer(Buffer buffer){
		this.buffer=buffer;
		
	}
	public void run() {
		for(int i=1;i<=5;i++) {
			buffer.consumer();
		}
	}
}



public class ProducerConsumer {
	
	
	
	public static void main(String args[]) {
		Buffer buffer = new Buffer();
		Producer p=new Producer(buffer);
		Consumer c= new Consumer(buffer);
		p.start();
		c.start();
	}

}
