package Assignment2;

//2.Write a Java program to create a class known as Person with methods called getFirstName() and getLastName().
//Create a subclass called Employee that adds a new method named getEmployeeId() and overrides
//the getLastName() method to include the employee's job title.

class Person{
	String firstName;
	String lastName;
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
}
class Employee extends Person{
	String empID;
	String jobTitle;
	
	public Employee(String empID, String jobTitle) {
		super();
		this.empID = empID;
		this.jobTitle = jobTitle;
	}

	public String getLastName() {
		return lastName+" "+ jobTitle;
	}
}

public class Q2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e=new Employee("empId","jobtitle");
		e.setFirstName("firstname");
		e.setLastName("lastname");
		
		System.out.println( e.getLastName());

	}

}
