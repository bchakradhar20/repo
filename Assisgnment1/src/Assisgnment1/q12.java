package Assisgnment1;
//12.Implement a Cloneable interface in a class and override the clone() method. 
//clonable is the marker class it doesnt contain any methods, it just add extra functionality to the class

class Student1 implements Cloneable{
	int id;
	String name;
	public Student1(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	//clone(from lang package) is protected by default(accessed in class, package) so we override it to make it public/protected
	protected Object clone() throws CloneNotSupportedException{
		return super.clone();
	}
	
}

public class q12 {

	public static void main(String[] args) throws CloneNotSupportedException {
		Student1 s1=new Student1(1, "jack");
		System.out.println(s1.id+" "+s1.name);
		Student1 s2=(Student1) s1.clone();
		System.out.println("Shallow copy");
		System.out.println(s2.id+" "+s2.name);

	}

}
