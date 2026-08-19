package Assignment2;
//9.Write a Java program to create a base class BankAccount with methods deposit() and withdraw(). 
//Create two subclasses SavingsAccount and CheckingAccount. Override the withdraw() method in each subclass 
//to impose different withdrawal limits and fees.

abstract class Bankaccount{
	private int balance;
	
	 
	 abstract void deposit(int amount);
	abstract void withdraw(int amount);
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
}
class savings extends Bankaccount{

	

	@Override
	void deposit(int amount) {
		// TODO Auto-generated method stub
		setBalance(getBalance()+amount);		
		
	}

	@Override
	void withdraw(int amount) {
		// TODO Auto-generated method stub
		if (amount>10000) {
			System.out.println("limit exceeded");
		}
		else {
			setBalance(getBalance()-amount);
		}
		
	}
	
}
class current extends Bankaccount{

	

	@Override
	void deposit(int amount) {
		// TODO Auto-generated method stub
		setBalance(getBalance()+amount);		
		
	}

	@Override
	void withdraw(int amount) {
		// TODO Auto-generated method stub
		if (amount>100000) {
			System.out.println("limit exceeded");
		}
		else {
			setBalance(getBalance()-amount);
		}
		
	}
	
}
public class Q6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		savings s=new savings();
		s.deposit(2344);
		s.withdraw(234342);
		System.out.println( s.getBalance());

	}

}
