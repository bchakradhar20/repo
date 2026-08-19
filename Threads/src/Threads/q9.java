package Threads;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

//1. Order Processing System 
//
//Scenario: Multiple threads process orders from a shared queue. Each order must be processed exactly once. 
//
//Concepts Tested: Thread-safe queue, synchronization, BlockingQueue. 

class Order{
	private int id;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Order(int id) {
		super();
		this.id = id;
	}
	
}

class Producer1 implements Runnable{
	private BlockingQueue<Order> q;

	public Producer1(BlockingQueue<Order> q) {
		// TODO Auto-generated constructor stub
		this.q=q;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
		for(int i=1; i<=10; i++) {
			Order o = new Order(i);
			try {
				q.put(o);// waits if queue is full
				System.out.println("Produced Order "+ o.getId());
							Thread.sleep(500);

			}
			catch (InterruptedException e) {
				// TODO: handle exception
				Thread.currentThread().interrupt();
			}
		}
		
	}
	
}

class consumer1 implements Runnable{
	private BlockingQueue<Order> q;
	public consumer1(BlockingQueue<Order> q) {
		// TODO Auto-generated constructor stub
		this.q = q;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		while (true) {
			try {
				Order o =q.take();//Retrieve head from queue
				System.out.println(Thread.currentThread().getName()+" consumed order id "+ o.getId());
				Thread.sleep(500);
			}
			catch (InterruptedException e) {
				// TODO: handle exception
				Thread.currentThread().interrupt();
				break;
			}
		}
		
	}
	
}
public class q9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BlockingQueue<Order> q=new LinkedBlockingQueue<Order>(5);
		ExecutorService es = Executors.newFixedThreadPool(3);
		System.out.println("OUTPUT ORDER MAY CHANGE");
		es.submit(new Producer1(q));	
		es.submit(new consumer1(q));
		es.submit(new consumer1(q));
		es.shutdown();
	}
}
