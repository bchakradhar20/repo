package Assignment2;
 //5.Write a Java program that creates a class hierarchy for employees of a company. 
//The base class should be Employee, with subclasses Manager, Developer, and Programmer. 
//Each subclass should have properties such as name, address, salary, and job title. 
//Implement methods for calculating bonuses, generating performance reports, and managing projects.

abstract class Employee2 {
	String name, address, salary,  jobtitle;

	public Employee2(String name, String address, String salary, String jobtitle) {
		super();
		this.name = name;
		this.address = address;
		this.salary = salary;
		this.jobtitle = jobtitle;
	}
	public abstract int bonus();
	public abstract void reports();
	public abstract void projects();
	
}
class Manager extends Employee2{

	public Manager(String name, String address, String salary, String jobtitle) {
		super(name, address, salary, jobtitle);
		// TODO Auto-generated constructor stub
	}

	@Override
	public int bonus() {
		// TODO Auto-generated method stub
		return 10000;
	}

	@Override
	public void reports() {
		// TODO Auto-generated method stub
		System.out.println("Manager reports");
	}

	@Override
	public void projects() {
		// TODO Auto-generated method stub
		System.out.println("Manager projects");
	}
	
}
class Developer extends Employee2{

	public Developer(String name, String address, String salary, String jobtitle) {
		super(name, address, salary, jobtitle);
		// TODO Auto-generated constructor stub
	}

	@Override
	public int bonus() {
		// TODO Auto-generated method stub
		return 15000;
	}

	@Override
	public void reports() {
		// TODO Auto-generated method stub
		System.out.println("dev reports");
	}

	@Override
	public void projects() {
		// TODO Auto-generated method stub
		System.out.println("dev projects");
	}
	
}
public class Q5 {
	public static void main(String args[]) {
		Manager m=new Manager("jack", "hyd", "50000", "manager");
		System.out.println(m.bonus());
		m.reports();
		m.projects();
	}

}
