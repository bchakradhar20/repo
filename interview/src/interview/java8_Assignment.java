package interview;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;


@FunctionalInterface
interface NewFunctionalInterface {
	 int multi(int a, int b);

	
}

class Student{
	int id;
	String name;
	public Student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
	
	
	
}

public class java8_Assignment {
	static boolean is_Prime(int a) {
	    if (a < 2) return false;

	    for (int i = 2; i <= a / 2; i++) {
	        if (a % i == 0) return false;
	    }
	    return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str= "ADFQERQnMTQGRGAGAAFS";
		//1. Write a Java 8 program using a lambda expression to add two integers. 
		
		BiFunction<Integer, Integer, Integer> add = (a,b)->a+b;
		int sum= add.apply(5, 4);
		System.out.println(sum);
		
		//2. Write a Java 8 program to filter and print even numbers from a list. 
		List<Integer > l= List.of(4,6,7,8,99,6,6,43,22,0,0,0,00,0);
		List<Integer > l1= List.of(4,6,34,66,55,45,23,53,22);
		l.stream().filter(n->n%2==0).forEach(System.out::print);
		
		//3. Write a Java 8 program to map integers to their squares and print results. 
		l.stream().mapToInt(n->n*n).forEach(System.out::println);
		
		//4. Write a Java 8 program to find and print the maximum value from a list. 
		System.out.println( l.stream().max((a,b)->Integer.compare(a,b)).orElse(null));
		
		//5. Write a Java 8 program to count and print the number of elements in a list. 
		Map<Integer, Long> count = l.stream()
		        .collect(Collectors.groupingBy(x -> x, Collectors.counting()));
		System.out.println(count);
		
		 List<String> words = Arrays.asList("applena", "banana", "pear", "aasd","awesd");
		 Map<Object, Long> w= words.stream().collect(Collectors.groupingBy(x->x, Collectors.counting()));
		 System.out.println(w);
		 
		 //6. Write a Java 8 program to reduce a list of integers to their sum. 
		 System.out.println( l.stream().reduce(0,(a,b)->a+b));

		 //7. Write a Java 8 program to print the lengths of strings in a list. 
		 words.stream().mapToInt(x->x.length()).forEach(System.out::print);
		 Map<String, Integer> lengths= words.stream().collect(Collectors.toMap(x -> x, String::length));
		 System.out.println(lengths);
		 
		 //8. Write a Java 8 program to print distinct elements from a list of integers. 
		 l.stream().distinct().forEach(System.out::println);
		 
		 //9. Write a Java 8 program to print names sorted in alphabetical order from a list. 
		 words.stream().sorted().forEach(System.out::println);
		 
		 //10. Write a Java 8 program using Optional to check if a value is present. 
		Optional<Integer> i =l.stream().filter(x->x>100).findFirst();
		System.out.println(i);
		System.out.println(l.stream().filter(x->x>10000));
		
		//11. Write a Java 8 program to group strings by their lengths and print the groups. 
		Map<Integer, List<String>> samelen= words.stream().collect(Collectors.groupingBy(String :: length));
		System.out.println(samelen);
		
		//14. Write a Java 8 program to find and print the first element in sorted order. 
		int t=l.stream().sorted(Comparator.comparingInt(e->(int)e).reversed()).limit(1).findFirst().orElse(null);
		System.out.println(t);
		
		//15. Write a Java 8 program to create a custom functional interface for addition. 
		NewFunctionalInterface i1= (a,b)->a*b;
		System.out.println(i1.multi(10,2));
		
		//16. Write a Java 8 program using flatMap to print characters from lists of strings. 
		List<List<Integer>> fl=List.of(List.of(5,6,34,2,4,5,0),List.of(76,4,23,2,4,67,79));
		fl.stream().flatMap(j->j.stream()).toList().forEach(System.out::println);
		
		//17. Write a Java 8 program using peek to print processed elements during a stream operation. 
		l.stream().peek(j->System.out.println("Consumed: "+j)).map(n->n+1).forEach(System.out::print);
		
		//20. Write a Java 8 program to check if any number in a list is even. 
		boolean b= l.stream().anyMatch(n->n%2==0);
		System.out.println(b);
		
		//2. Given a list of integers, find out all the numbers starting with 1 using Stream functions? 
		l.stream().map(String:: valueOf).filter(c->c.startsWith("1",0)).toList().forEach(System.out::print);
		//converting Integer to String
		l.stream().map(Long::valueOf).forEach(System.out::print);
		
		//3. How to find duplicate elements in a given integers list in java using Stream functions? 
		l.stream().filter(q->l.indexOf(q)==l.indexOf(q)).distinct().toList().forEach(System.out::println);
		
		//4. Given the list of integers, find the first element of the list using Stream functions? 
		System.out.println( l.stream().findFirst().orElse(null));
		
		//5. Given a list of integers, find the total number of elements present in the list using Stream functions? 
		System.out.println(l.stream().count());
		
		//6. Given a list of integers, find the maximum value element present in it using Stream functions?
		System.out.println( l.stream().max((x,y)->Integer.compare(x,y)).orElse(null));
		
		//7. Given a String, find the first non-repeated character in it using Stream functions? 
		System.out.println( words.stream().filter(a->words.indexOf(a)==words.lastIndexOf(a)).findFirst().orElse(null));
		
		//8. Given a String, find the first repeated character in it using Stream functions? 
		String s="asfdsdffsfghdgh";
		System.out.println(s.chars().mapToObj(c->(char)c) .filter(ch->s.indexOf(ch)==s.lastIndexOf(ch)));
				
		//9. Given a list of integers, sort all the values present in it using Stream functions? 
		l.stream().sorted().forEach(System.out::print);
		
		//10. Given a list of integers, sort all the values present in it in descending order using Stream functions? 
		l.stream().sorted(Comparator.comparingInt(e->(int)e).reversed()).toList().forEach(System.out::print);
		
		//11. Given an integer array nums, return true if any value appears at least twice in the array,
		//and return false if every element is distinct. 
		Map<Object, Long> counts=l.stream().collect(Collectors.groupingBy(e->(int)e, Collectors.counting()));
		l.stream().filter(e->count.getOrDefault(e, 0L)>2).forEach(System.out::print);
		
		//12. How will you get the current date and time using Java 8 Date and Time API? 
		System.out.println("************");
		LocalDate currentDate = LocalDate.now();
		System.out.println(currentDate);
		LocalTime currentTime = LocalTime.now();
		System.out.println(currentTime);
		LocalDateTime currentDateTime = LocalDateTime.now();
		System.out.println(currentDateTime);
		
		//13. Write a Java 8 program to concatenate two Streams? 
		Stream<Integer> s1= l.stream();
		Stream<String> s2= words.stream();
		Stream.concat(s1, s2).forEach(System.out::println);
		
		//14. Java 8 program to perform cube on list elements and filter numbers greater than 50. 
		l.stream().map(e->e*e*e).filter(e->e>50).forEach(System.out::println);
		
		//15. Write a Java 8 program to sort an array and then convert the sorted array into Stream? 
		Stream<Integer> intstream = l.stream().sorted();
		
		//16. How to use map to convert object into Uppercase in Java 8? 
		words.stream().map(e->e.toUpperCase()).forEach(System.out::print);
		
		//17. How to convert a List of objects into a Map by considering
		//duplicated keys and store them in sorted order? 
		List<Student> stu= List.of(
				new Student(1, "ram"),
				new Student(2, "Rajesh"),
				new Student(0, "raj"),
				new Student(2, "police")
				);
		Map<Integer, Long> students = stu.stream()
				.collect(Collectors.groupingBy(Student::getId, Collectors.counting()));
		System.out.println(students);
		students.clear();
		//sorted works only on streams not on collections like map
		students=stu.stream()
				.collect(Collectors.groupingBy(Student::getId,  TreeMap:: new,Collectors.counting()));//sort by id
		
		
		//18. How to count each element/word from the String ArrayList in Java8? 
		String s3="asd asd asd asd ewr erw tr rrt tr";
		Map<String, Long> stringCount= Arrays.stream(s3.split("\\s"))
				.collect(Collectors.groupingBy(s4->s4, Collectors.counting()));
		System.out.println(stringCount);
		
		
		//19. How to find only duplicate elements with its count from the String ArrayList in Java8? 
		//words.add("apple"); 
		words.stream().filter(e->words.indexOf(e)!=words.lastIndexOf(e)).distinct().forEach(System.out::println);
		
		//20. How to check if list is empty in Java 8 using Optional, if not null iterate through the list and print the object? 
		Optional<String> rep= words.stream().filter(e->words.indexOf(e)!=words.lastIndexOf(e)).distinct().findFirst();
		if (rep.isPresent())
			System.out.println(rep.get());
		else
			System.out.println("is empty: "+rep.isEmpty());
		
		//21. Write a Program to find the Maximum element in an array? 
		l.stream().max(Comparator.comparingInt(e->(int)e)).orElse(null);		
		//22. Write a program to print the count of each character in a String? 
		
				
			//1.Sort a List of strings by their length using a custom comparator.
			
					words.stream().sorted(Comparator.comparing(String:: length)).toList().forEach(System.out::print);		
			
			Comparator<String> byLengthDesc = Comparator.comparingInt(String::length).reversed();
			
			List<String> sortedDesc = words.stream()
			                               .sorted(byLengthDesc)
			                               .collect(Collectors.toList());
			System.out.println(sortedDesc);
			
			//2.Sort a HashMap by keys.
			
			Map<Integer, String> hm=new HashMap<Integer, String>();
			hm.put(1, "a");
			hm.put(3, "c");
			hm.put(2, "b");
			
			hm.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(e-> System.out.println(e.getKey()+" : "+e.getValue()));
			//3.Sort a HashMap by values.

			hm.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(e->System.out.println(e.getKey()+" : "+e.getValue()));

			//4.Create a TreeSet and store custom objects sorted by a field.
			Set<Integer> ts = new TreeSet<Integer>();
			ts.addAll(l);
			ts.stream().sorted().forEach(System.out::print);
			System.out.println(ts);
			//creating custom comparator object and passing in sorted
			Comparator<Object> custom = Comparator.comparingInt(e->(int)e).reversed();
			ts.stream().sorted(custom).forEach(System.out::print);
			
			//5.Find the second largest element in a List.
			System.out.println( l.stream().sorted().skip(l.size()-2).limit(1).findFirst().orElse(null));

			//6.Create list of Employee with id,name and salary,dept and sort them on basis of name.
			stu.stream().sorted(Comparator.comparing(Student::getName)).forEach(System.out::print);
			stu.stream().sorted(Comparator.comparing(Student::getId)).forEach(System.out::println);
			
			//10.Find min and max from given list.
			System.out.println(l.stream().max(Comparator.comparingInt(e->(int)e)).orElse(null));
			
			//12.square of numbers and print square value greater than 50
			l.stream().filter(e->e*e>50).toList().forEach(System.out::println);
			
			//13.print 10 random numbers using java 8.
			new Random().ints(10,51,100).forEach(System.out::println);
			
			//15. Convert list of employee into map with key id and value as name and then sort on basis of key
			List<Employee> emplist = new ArrayList<>();
			emplist.add(new Employee(1, "Navin", "development"));
			emplist.add(new Employee(3, "Pranav", "development"));
			emplist.add(new Employee(5, "Alex", "development")); 
			emplist.add(new Employee(2, "Elon", "development")); 
			emplist.add(new Employee(4, "Ron", "development"));
			
			Map<Integer, String> emps= emplist.stream().collect(Collectors.toMap(Employee::getId, Employee::getName));
			System.out.println(emps);
			Map<Integer, String> emps2= emplist.stream().collect(Collectors.toMap(Employee::getId, Employee::getName));
			System.out.println();
			
			
			//MBRDI
			//1.Filter a list of strings to find all elements that contain a specific 
			//substring and then sort them in reverse order?
			System.out.println("*********MBRDI**********");
			words.stream().filter(q->q.contains("na")).sorted().forEach(System.out::println);
			
			//2.Convert a list of integers into a map where the key is the integer and the value is its square.
			Map<Integer, Integer> sq= new HashMap<Integer, Integer>();
			sq= l.stream().distinct().collect(Collectors.toMap(Function.identity(),r->r*r));
			//.groupingBy(Function.identity(), x -> x * x) this wont work because second parameter must be something like Collectors.toList()
			System.out.println(sq);
			
			//3.group a list of strings by their length and collect the result into a map.
			Map<String, Long> strlen = new HashMap<String, Long>();
			strlen= words.stream().distinct().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
			System.out.println(strlen);
			
			//4.merge two lists of integers, remove duplicates, and find the average of the remaining numbers.
			System.out.println(Stream.concat(l.stream(), l1.stream()).distinct().mapToInt(e->e).average().orElse(0));
			
			//5.find the second highest value in a list of integers using streams.
			Optional<Integer> sech=l1.stream().distinct().sorted(Comparator.reverseOrder())
			        .skip(1)
			        .findFirst();
			System.out.println(sech);

			//6.partition a list of numbers into two groups: even and odd numbers using streams.
			Map<Boolean,List<Integer>> part = new HashMap<Boolean, List<Integer>>();
			part= l.stream().collect(Collectors.partitioningBy(n->n%2==0));
			System.out.println(part);
			
			//7.find the longest string in a list of strings using streams.
			System.out.println(words.stream().max((a,b1)->Integer.compare(a.length(), b1.length())));
			
			//10.Given a String, find the first repeated character in it using Stream functions.
			System.out.println(str.chars().mapToObj(c->(char)c).filter(c1->str.indexOf(c1)!=str.lastIndexOf(c1)).findFirst());
			
			//12.find the sum of all prime numbers in a list of integers using streams.
			l.stream().distinct().filter(i11->is_Prime(i11)).toList().forEach(System.out::print);
			
			//14.find the maximum and minimum values in a list of integers in a single pass using streams.
			IntSummaryStatistics stats= l.stream().mapToInt(i11->(int)i11).summaryStatistics();
			System.out.println(stats.getAverage()+" "+stats.getMax()+" "+stats.getMin());
			
			//16.filter a list of strings to find only those that start with a specific prefix and then concatenate them into a single string.
			System.out.println( words.stream().filter(s11->s11.startsWith("a")).collect(Collectors.joining()));
			System.out.println(words.stream().collect(Collectors.joining(",")));
			
			//18.filter a list of strings to find those with even lengths and then convert them to uppercase.
			words.stream().filter(s11->s11.length()%2==0).map(String::toUpperCase).forEach(System.out::print);
			
			//19.calculate the total length of all strings in a list using streams.(the sum of length's of all the strings in the list).
			System.out.println(words.stream().mapToInt(String::length).sum());
			
			//20.generate a list of the first 20 Fibonacci numbers using streams. 
			List<Integer> fib= Stream.iterate(new int[] {0,1},//starting pair 
					f->new int[] {f[1],f[0]+f[1]}//Generating next pair
					).limit(20).map(f->f[0])//[0,1],[1,1],[1,2],[2,3]....   get first element in each pain
					.toList();
			System.out.println(fib);
			
			// write a code to reverse the string; today is wednesday -> wednesday is today
			String s4= "today is wednesday";
			String s41= Arrays.stream(s4.split("\\s")).toList().reversed().stream().collect(Collectors.joining(" "));
			System.out.println(s41);
			System.out.println(s4.chars().mapToObj(c->(char)c).toList().reversed().toString());

			
			
					
	}
	
}



