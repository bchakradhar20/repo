package Threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//5. Banking System – Account Transfer 
//Scenario: Multiple threads transferring money between accounts. 
class Account {
    private int id;
    private int balance;

    public Account(int id, int balance) {
        this.id = id;
        this.balance = balance;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}
}

class transfer implements Runnable {
	private Account from;
	private Account to;
	private int amount;
	

	public transfer(Account from, Account to, int amount) {
		super();
		this.from = from;
		this.to = to;
		this.amount = amount;
	}

	//objects has the intrinsic lock. when thread enters the sync block, it uses the obj lock to lock method from others

	@Override
	public void run() {
		// TODO Auto-generated method stub
		synchronized (from) {
			synchronized (to) {
				from.setBalance(from.getBalance()- amount);
		to.setBalance(to.getBalance()+ amount);
		System.out.println(from.getBalance());
		System.out.println(to.getBalance());
			}	
		}
	}
	
}

public class q6 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account a1 = new Account(1, 1000);
		Account a2 = new Account(2, 1500);
		
		ExecutorService es= Executors.newFixedThreadPool(2);
		es.submit(new transfer(a1, a2, 50));
		es.submit(new transfer(a2, a1, 100));
		es.shutdown();
	}

}
