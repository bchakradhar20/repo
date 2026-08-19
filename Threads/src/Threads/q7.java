package Threads;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//6. File Downloader Simulation 
//
//Scenario: Simulate downloading parts of a file using multiple threads. 
//
//Challenge: Merge parts correctly and handle thread completion. 

class file{
	private int id;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public file(int id) {
		super();
		this.id = id;
	}
	public synchronized void downloading (file f ,int part) {
		System.out.println(Thread.currentThread().getName());
		System.out.println("Stated Downloading: "+part);
		try {
			Thread.sleep(1000);
		}
		catch (InterruptedException e) {
			// TODO: handle exception
			Thread.currentThread().interrupt();
		}
		System.out.println("Completed Downloading: "+part);
	}
	
	

	public void writers( int i, BlockingQueue<file> bq) {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName()+" "+ "writing content"+" "+ i);
		try {
			Thread.sleep(1000);
		}
		catch (InterruptedException e) {
			// TODO: handle exception
			Thread.currentThread().interrupt();
	}
	}
}

class download implements Runnable{
	private file file;
	private int part;

	public download(file f1, int i) {
		// TODO Auto-generated constructor stub
		this .file=f1;
		this.part=i;
	}

	@Override
	public void run() {		// TODO Auto-generated method stub
		file.downloading(file, part);	
	}
}

public class q7 {
	public static void main(String args[]) throws InterruptedException {
		ExecutorService es = Executors.newFixedThreadPool(5);
		file f1= new file(1);

		for (int i=1; i<11;i++) {
			es.submit(new download(f1,i));
		}
		es.shutdown();
	}
}

