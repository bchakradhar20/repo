package Assisgnment1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//15.Implement the Comparable interface to sort a list of Employee objects by salary, name, or age. 

class Employee implements Comparable<Employee>{

	String name;
	int age;
	double salary;
	
	
	public Employee(String name, int age, double salary) {
		super();
		this.name = name;
		this.age = age;
		this.salary = salary;
	}


	@Override
	public int compareTo(Employee o) {
		// TODO Auto-generated method stub
		int salCompare=Double.compare(this.salary, o.salary);
		
		if(salCompare !=0) {
			return salCompare; //if sal is same it compare the age
		}
		return Integer.compare(this.age, o.age);
	}


	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", salary=" + salary + "]";
	}
	
	
}

public class q15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> employees= List.of(

				new Employee("Asha", 28, 45000),
                new Employee("Rahul", 25, 52000),
                new Employee("Meera", 30, 41000),
                new Employee("Zubin", 26, 52000),
                new Employee("Kiran", 27, 47000)
				);

		List<Employee> bySalary = new ArrayList<>(employees);
		Collections.sort(bySalary);
		System.out.println("Sorting by sal");
		System.out.println(bySalary);
	}

}
