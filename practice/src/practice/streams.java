package practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class streams {
	public static void main(String args[]) {	
		
		String s="Hyderabad";
		
		s.chars().mapToObj(n->(char)n).distinct().collect(Collectors.toList()).forEach(System.out::print);
		
		//finding unique chars
		List<Character> l=s.chars().mapToObj(n->(char)n).distinct().collect(Collectors.toList());
		System.out.println(l);
		
		
		//finding freq of every char 
		Map<Character, Long> m=s.toLowerCase().chars().mapToObj(e->(char)e)
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(m);
		
		//map and flatmap
		List<List<Integer>> l11=List.of(List.of(1,2,3),List.of(4,5));
		System.out.println(l11);
		l11.stream().forEach(System.out::print);

		 l11.stream()
		    .map(i -> i.stream()
		                       .map(x -> x + 1)
		                       .toList())  
		    .toList().forEach(System.out::print);
		 System.out.println();
		 
		 l11.stream().flatMap(i->i.stream().map(x->x+1)).toList().forEach(System.out::print);
		
		 
		
		//finding duplicates
		String input = "rajeshreddy";
        List<Character> l1  = input.chars()
            .mapToObj(c -> (char) c)
            .filter(c -> input.indexOf(c) == input.lastIndexOf(c))
            .collect(Collectors.toList());
            
        System.out.println("First non-repeated character: " + l1);
        //finding repeated chars
        List<Character> l2=input.chars().mapToObj(e->(char)e).filter(e->input.indexOf(e)!=input.lastIndexOf(e))
        		.collect(Collectors.toList());
        System.out.println("First repeated character: " + l2);
        
        //filtering even numbers from the list
        List<Integer> i=List.of(2,3,4,5,56,6,7,78,8,9,9);
        i.stream().filter(e->e%2==0).forEach(System.out::print);
        
        //longest word in the sentence
        String sen="Java is a powerful programming language";
        String longest= Arrays.stream(sen.split("\\s"))
        		.max((a,b)->Integer.compare(a.length(), b.length())).orElse("");
		System.out.println(longest);
		System.out.println("********");
		
	
		//max number in the list 
		List<Integer> ints=Arrays.asList(2,3,4,5,53,3,22,2,21,1,132,3454,35,56,576);
		int m1=ints.stream().max((a,b)->Integer.compare(a, b)).orElse(0);
		System.out.println(m1);
		m1=ints.stream().max(Comparator.comparingInt(e->e)).orElseThrow();
		System.out.println(m1);
		//sorting
		ints.stream().sorted(Comparator.comparingInt(e->(int)e).reversed()).forEach(System.out::println);
		ints.stream().sorted(Comparator.comparingInt(e->(int)e).reversed()).limit(5).forEach(System.out::println);
		//nth largest number
		int f=ints.stream().sorted(Comparator.comparingInt(e->(int)e).reversed()).skip(2).findFirst().orElseThrow();
		System.out.println(f);
		
		
		
		//finding sum and avg
		int [] n= { 3, 4,2,55,71};
		System.out.println(Arrays.stream(n).sum());
		System.out.println(Arrays.stream(n).average().orElseThrow());
		
		int[] emptyArray = {}; // empty array to trigger orElseThrow

        try {
            double avg = Arrays.stream(emptyArray)
                               .average()
                               .orElseThrow();
            System.out.println("Average: " + avg);
        } catch (Exception e) {
            System.out.println("Exception caught: " + e);
        }
      //5. Write a Java 8 program to count and print the number of elements in a list. 
      		Map<Object, Long> count = l.stream()
      		        .collect(Collectors.groupingBy(x -> x, Collectors.counting()));
      		System.out.println(count);
      		
      		 List<String> words = Arrays.asList("apple", "banana", "pear","apple");
      		 Map<Object, Long> w= words.stream().collect(Collectors.groupingBy(x->x, Collectors.counting()));
      		 System.out.println(w);
        
      		 
      		 //1.Sort a List of strings by their length using a custom comparator.


	}

}
