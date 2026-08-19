package Threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Real-Time Stock Price Updater 
//
//Scenario: One thread updates stock prices, another displays them. 
//
//Challenge: Ensure data consistency using volatile or AtomicReference.

class stock{
	private int id;
	private int price;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public stock(int id, int price) {
		super();
		this.id = id;
		this.price = price;
	}
	public synchronized void  updating( int p){
		//s.setPrice(s.getPrice()+price);
		price+=p;
	}
	public synchronized	 void displaying(stock s) {
		System.out.println(Thread.currentThread().getName());
		System.out.println("Stock id: "+s.getId()+" Current Price: "+s.getPrice());
	}
}

class update implements Runnable{
	public stock s;
	private int price ;
	public update(stock s, int i) {
		// TODO Auto-generated constructor stub
		this. s =s;
		this .price =i;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		s.updating( price);
		s.displaying(s);
		
	}
	
}

public class q8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExecutorService es = Executors.newFixedThreadPool(2);
		stock s= new stock(1, 100);
		for (int i=0; i<10; i++) {
			es.submit(new update(s,10));
		}
		es.shutdown();

	}

}
