package interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class main {
	public static void main(String args[]) {
		List<String> l= List.of("hi","hello","asdf","hi","hello");
		l.stream().filter(e->l.indexOf(e) == l.lastIndexOf(e)).distinct().forEach(System.out::println);
		l.stream().map(String :: toUpperCase).forEach(System.out::print);
		System.out.println(l.stream().filter(s->s.length()>2).count());
		System.out.println( l.stream().collect(Collectors.joining("*")));

		Map<String, Long> m = l.stream()
		            .collect(Collectors.toMap(
		                Function.identity(),           // key: the string itself
		                s -> (long) s.length()         // value: length as Long
		            ));
				
		String s="Hyderabad";
		s.toLowerCase().chars().mapToObj(c->(char)c).distinct().forEach(System.out::print); // all distint char in string 
		//removing duplicates
		
		s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
				
		
		System.out.println();
		s.toLowerCase().chars().mapToObj(c->(char)c).filter(c->s.indexOf(c)==s.lastIndexOf(c)).forEach(System.out::print); // char with freq 1 in str
		//first repeating char
		System.out.println();
		s.chars().mapToObj(c->(char)c).filter(ch -> s.indexOf(ch) != s.lastIndexOf(ch)).limit(1).toList().forEach(System.out::println);

		
		System.out.println();
		//freq o each char
		Map<Character, Long> m1= s.toLowerCase().chars().mapToObj(c->(char)c)
		.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(m1);
		System.out.println();
		
		List<List<Integer>> l1=List.of(List.of(1,2,3),List.of(4,5));
		System.out.println(l1);
		l1.stream().forEach(System.out::print);


		l1.stream()
		    .map(i -> i.stream()
		               .map(x -> x + 1).toList())
		    .toList().forEach(System.out::print);
		System.out.println();

		 
		 l1.stream().flatMap(i->i.stream().map(x->x+1)).toList().forEach(System.out::print);
		
		 System.out.println();
		 
		 String sen="sdaf dskjhflusaildf asdjk sda fxc ";
		String Longest= Arrays.stream(sen.split("\\s")).max((a,b)->Integer.compare(a.length(), b.length())).orElse(null);
		 System.out.println(Longest);
		 
		 Arrays.stream(sen.split("\\s")).max(Comparator.comparingInt(String::length)).ifPresent(System.out::println);
		 
		 List<Integer> l2=List.of(2,3,4,45,566,6,7,7,8,8,9,99);
		 int i= l2.stream().max(Comparator.comparing(e->e)).orElse(null);
		// int i= l2.stream().min(Comparator.comparing(e->e)).orElse(null);
		 l2.stream().sorted(Comparator.comparingInt(e->(int)e).reversed()).skip(1).limit(1).forEach(System.out::print);
		 
		 System.out.println();
		 int [] arr= {2,3,4,5,6,67};
		 System.out.println(Arrays.stream(arr).sum());
		  Arrays.stream(arr).sorted().forEach(System.out::print);;
		 System.out.println(arr);
		 
		int sum= l2.stream().reduce((a,b)->a+b).get(); //reduce
		System.out.println(sum);
		System.out.println("reduce, map");
		 l2.stream().map(n->n*2).map(String::valueOf)  
		.collect(Collectors.joining(","));//joining with ,
		 
		 Set<Character> lhs=new  LinkedHashSet<>();
		 HashMap<Character, Long> hm=new HashMap<>();
		 for (char c:s.toCharArray()) {
			 if (c!=' ') {
				 hm.put(c, hm.getOrDefault(c, 0l)+1);
				 lhs.add(c);
			 }
		 }
		 System.out.println(hm);
		 System.out.println(lhs);
		 
		 Map<String,Integer> map= new HashMap<>();
		    map.put("one",1); 
		    map.put("two",2); 
		    map.put("three",3); 
		    
		    map.entrySet().stream().map(e->e.getKey()+"="+e.getValue()).toList().forEach(System.out::println);
		 
		 
			
	}

}
