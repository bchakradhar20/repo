package Assignment2;
//4.Write a Java program to create a vehicle class hierarchy. The base class should be Vehicle, 
//with subclasses Truck, Car and Motorcycle. Each subclass should have properties such as 
//make, model, year, and fuel type. Implement methods for calculating fuel efficiency, distance traveled, and maximum speed.

class vechile {
	String made;
	String model;
	String year;
	String fuel;
	public vechile(String made, String model, String year, String fuel) {
		super();
		this.made = made;
		this.model = model;
		this.year = year;
		this.fuel = fuel;
	}
	
}
class truck extends vechile{
	public truck(String made, String model, String year, String fuel) {
		super(made, model, year, fuel);
		// TODO Auto-generated constructor stub
	}
	
	public int fuelEff(int dist, int speed) {
		return dist/Integer.valueOf(fuel) ;
		
	}
}

public class Q4 {
	public static void main (String args[]) {
		truck t= new truck("benz","2025","2026","18");
		System.out.println( t.fuelEff(150, 18));
	}
}
